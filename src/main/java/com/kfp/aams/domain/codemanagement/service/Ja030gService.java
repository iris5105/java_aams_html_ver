package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.codemanagement.dto.Ja030gDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja030gMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja030gSaveRequestDto;
import com.kfp.aams.domain.codemanagement.mapper.Ja030gMapper;
import com.kfp.aams.domain.dailyadvisory.dto.Shj0igDetailDto;
import com.kfp.aams.domain.dailyadvisory.entity.Shj0ig;
import com.kfp.aams.domain.dailyadvisory.entity.Shj0igId;
import com.kfp.aams.domain.dailyadvisory.entity.Shm0hj;
import com.kfp.aams.domain.dailyadvisory.entity.Shm0hjId;
import com.kfp.aams.domain.dailyadvisory.mapper.querydsl.Shj0igQueryDslRepository;
import com.kfp.aams.domain.dailyadvisory.mapper.querydsl.Shm0hjQueryDslRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * W_JA030G (유동자산 종목정보 관리) 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class Ja030gService {

    private final Ja030gMapper ja030gMapper;
    private final Shj0igQueryDslRepository shj0igQueryDslRepository;
    private final Shm0hjQueryDslRepository shm0hjQueryDslRepository;
    private final WorkDateService workDateService;
    private final EntityManager em;

    /**
     * 초기 영업일자 조회 (SZX0AA.HYUN_YMD)
     */
    @Transactional(readOnly = true)
    public String getWorkDate(String corpGr) {
        return workDateService.getWorkDateOrDefault(corpGr);
    }

    /**
     * 마스터 목록 조회 (d_ja030g1.srd)
     */
    @Transactional(readOnly = true)
    public List<Ja030gMasterDto> getMasterList(String corpGr, String cashCd, LocalDate ymd) {
        if (corpGr == null || corpGr.isBlank() || ymd == null) {
            return Collections.emptyList();
        }
        String searchCashCd = (cashCd == null || cashCd.isBlank() || "%".equals(cashCd.trim())) ? "%" : cashCd.trim();
        return ja030gMapper.selectMasterList(corpGr.trim(), searchCashCd, ymd);
    }

    /**
     * 상세 이자구간 조회 (d_shj0ig.srd)
     */
    @Transactional(readOnly = true)
    public List<Ja030gDetailDto> getDetailList(String corpGr, String jmCd, BigDecimal nowNo) {
        if (corpGr == null || corpGr.isBlank() || jmCd == null || jmCd.isBlank()) {
            return Collections.emptyList();
        }
        List<Shj0igDetailDto> list = shj0igQueryDslRepository.findDetailList(corpGr.trim(), jmCd.trim(), nowNo);
        return list.stream().map(src -> Ja030gDetailDto.builder()
                .corpGr(src.getCorpGr())
                .jmCd(src.getJmCd())
                .guganNo(src.getGuganNo())
                .guganIlsu(src.getGuganIlsu())
                .guganIja(src.getGuganIja())
                .bfIjaYmd(src.getBfIjaYmd())
                .afIjaYmd(src.getAfIjaYmd())
                .ipUser(src.getIpUser())
                .ipYmd(src.getIpYmd())
                .otherCost(src.getOtherCost())
                .otherCostEndYmd(src.getOtherCostEndYmd())
                .platformFee(src.getPlatformFee())
                .platformYmd(src.getPlatformYmd())
                .fixIjaAek(src.getFixIjaAek())
                .nowNo(src.getNowNo())
                .pVisible(src.getPVisible())
                .isNew(false)
                .isUpdated(false)
                .isDeleted(false)
                .build()
        ).collect(Collectors.toList());
    }

    /**
     * 구간이자 생성 프로시저(SR_SHJ0IG) 호출
     */
    @Transactional
    public void generatePeriodInterest(String corpGr, String jmCd) {
        if (corpGr == null || corpGr.isBlank() || jmCd == null || jmCd.isBlank()) {
            throw new IllegalArgumentException("회사코드와 종목코드가 올바르지 않습니다.");
        }
        shm0hjQueryDslRepository.callSrShj0ig(corpGr.trim(), jmCd.trim(), "ok");
    }

    /**
     * 마스터(SHM0HJ 수정) 및 디테일(SHJ0IG C/U/D) 일괄 저장
     */
    @Transactional
    public void save(Ja030gSaveRequestDto request, String userId) {
        if (request == null || request.getCorpGr() == null || request.getCorpGr().isBlank()) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        String corpGr = request.getCorpGr().trim();
        String actor = (userId != null && !userId.isBlank()) ? userId.trim() : "SYSTEM";
        LocalDateTime now = LocalDateTime.now();

        // 1. 마스터 수정분 반영 (d_ja030g1.srd: ksd_jm_cd, hj_nm 만 update=yes)
        if (request.getMasterList() != null) {
            for (Ja030gMasterDto dto : request.getMasterList()) {
                if (dto.getJmCd() == null || dto.getJmCd().isBlank()) {
                    continue;
                }
                Shm0hj entity = em.find(Shm0hj.class, new Shm0hjId(corpGr, dto.getJmCd().trim()));
                if (entity != null) {
                    entity.setKsdJmCd(dto.getKsdJmCd());
                    entity.setHjNm(dto.getHjNm());
                }
            }
        }

        // 2. 디테일 C/U/D 반영 (d_shj0ig.srd: SHJ0IG)
        if (request.getDetailList() != null) {
            // 삭제 먼저 처리
            for (Ja030gDetailDto dto : request.getDetailList()) {
                if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                    if (dto.getJmCd() == null || dto.getJmCd().isBlank() || dto.getGuganNo() == null) {
                        continue;
                    }
                    Shj0ig target = em.find(Shj0ig.class, new Shj0igId(corpGr, dto.getJmCd().trim(), dto.getGuganNo()));
                    if (target != null) {
                        em.remove(target);
                    }
                }
            }
            em.flush();

            // 등록 및 수정 처리
            for (Ja030gDetailDto dto : request.getDetailList()) {
                if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                    continue;
                }
                if (dto.getJmCd() == null || dto.getJmCd().isBlank() || dto.getGuganNo() == null) {
                    throw new IllegalArgumentException("이자구간 저장 시 종목코드와 구간번호는 필수입니다.");
                }
                String jmCd = dto.getJmCd().trim();
                Shj0igId id = new Shj0igId(corpGr, jmCd, dto.getGuganNo());
                boolean isCreate = Boolean.TRUE.equals(dto.getIsNew()) || "C".equalsIgnoreCase(dto.getRowStatus());
                boolean isUpdate = Boolean.TRUE.equals(dto.getIsUpdated()) || "U".equalsIgnoreCase(dto.getRowStatus());

                if (isCreate) {
                    Shj0ig existing = em.find(Shj0ig.class, id);
                    if (existing != null) {
                        applyDetailFields(existing, dto, actor, now);
                    } else {
                        Shj0ig created = Shj0ig.builder()
                                .corpGr(corpGr)
                                .jmCd(jmCd)
                                .guganNo(dto.getGuganNo())
                                .build();
                        applyDetailFields(created, dto, actor, now);
                        em.persist(created);
                    }
                } else if (isUpdate) {
                    Shj0ig entity = em.find(Shj0ig.class, id);
                    if (entity != null) {
                        applyDetailFields(entity, dto, actor, now);
                    }
                }
            }
        }
    }

    private void applyDetailFields(Shj0ig target, Ja030gDetailDto dto, String actor, LocalDateTime now) {
        target.setGuganIlsu(dto.getGuganIlsu());
        target.setGuganIja(dto.getGuganIja());
        target.setBfIjaYmd(dto.getBfIjaYmd());
        target.setAfIjaYmd(dto.getAfIjaYmd());
        target.setFixIjaAek(dto.getFixIjaAek());
        target.setOtherCost(dto.getOtherCost());
        target.setOtherCostEndYmd(dto.getOtherCostEndYmd());
        target.setPlatformFee(dto.getPlatformFee());
        target.setPlatformYmd(dto.getPlatformYmd());
        target.setIpUser(actor);
        target.setIpYmd(now);
    }
}
