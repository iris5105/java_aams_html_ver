package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Sjm0scDto;
import com.kfp.aams.domain.codemanagement.entity.Sjm0sc;
import com.kfp.aams.domain.codemanagement.entity.Sjm0scId;
import com.kfp.aams.domain.codemanagement.mapper.Sjm0scMapper;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_SJM0SC (상장(타사)집합투자증권 종목관리) 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class Sjm0scService {

    private final Sjm0scMapper sjm0scMapper;
    private final EntityManager em;

    @Transactional(readOnly = true)
    public List<Sjm0scDto> getList(String corpGr) {
        if (corpGr == null || corpGr.isBlank()) {
            return Collections.emptyList();
        }
        return sjm0scMapper.selectList(corpGr.trim());
    }

    /**
     * 타사코드 변경 시 순번 및 타사집합투자증권코드 채번 ('KR5' + 5자리 타사코드 + 4자리 순번)
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getNextCode(String corpGr, String tasaCd) {
        Map<String, Object> result = new HashMap<>();
        if (corpGr == null || corpGr.isBlank() || tasaCd == null || tasaCd.isBlank()) {
            return result;
        }
        String cg = corpGr.trim();
        String tc = tasaCd.trim();
        BigDecimal nextSeq = sjm0scMapper.selectNextSeqNo(cg, tc);
        if (nextSeq == null) {
            nextSeq = BigDecimal.ONE;
        }

        String tasa5 = padLeftZero(tc, 5);
        String seq4 = String.format("%04d", nextSeq.intValue());
        result.put("seqNo", nextSeq);
        result.put("tasaJmCd", "KR5" + tasa5 + seq4);
        return result;
    }

    @Transactional
    public void save(String corpGr, List<Sjm0scDto> list) {
        if (corpGr == null || corpGr.isBlank()) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        String cg = corpGr.trim();

        // 삭제 먼저 처리
        for (Sjm0scDto dto : list) {
            if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                if (dto.getTasaJmCd() == null || dto.getTasaJmCd().isBlank()) continue;
                Sjm0sc target = em.find(Sjm0sc.class, new Sjm0scId(cg, dto.getTasaJmCd().trim()));
                if (target != null) {
                    em.remove(target);
                }
            }
        }
        em.flush();

        // 등록 및 수정 처리
        for (Sjm0scDto dto : list) {
            if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                continue;
            }
            if (dto.getTasaJmCd() == null || dto.getTasaJmCd().isBlank()) {
                throw new IllegalArgumentException("타사집합투자증권코드는 필수입니다.");
            }
            String jmCd = dto.getTasaJmCd().trim();
            Sjm0scId id = new Sjm0scId(cg, jmCd);
            boolean isCreate = Boolean.TRUE.equals(dto.getIsNew()) || "C".equalsIgnoreCase(dto.getRowStatus());
            boolean isUpdate = Boolean.TRUE.equals(dto.getIsUpdated()) || "U".equalsIgnoreCase(dto.getRowStatus());

            if (isCreate) {
                Sjm0sc existing = em.find(Sjm0sc.class, id);
                if (existing != null) {
                    applyFields(existing, dto);
                } else {
                    Sjm0sc created = Sjm0sc.builder().corpGr(cg).tasaJmCd(jmCd).build();
                    applyFields(created, dto);
                    em.persist(created);
                }
            } else if (isUpdate) {
                Sjm0sc entity = em.find(Sjm0sc.class, id);
                if (entity != null) {
                    applyFields(entity, dto);
                }
            }
        }
    }

    private void applyFields(Sjm0sc target, Sjm0scDto dto) {
        target.setFundNm(dto.getFundNm());
        target.setTypeGb(dto.getTypeGb());
        target.setDistCalc(dto.getDistCalc());
        target.setSeoljYmd(dto.getSeoljYmd());
        target.setSintakGigan(dto.getSintakGigan());
        target.setTransUnit(dto.getTransUnit());
        target.setFstGijunGa(dto.getFstGijunGa());
        target.setTasaCd(dto.getTasaCd());
        target.setSeqNo(dto.getSeqNo());
        target.setTasaFundCd(dto.getTasaFundCd());
        target.setHaejiGb(dto.getHaejiGb());
        target.setNavTargetYn(dto.getNavTargetYn() != null ? dto.getNavTargetYn() : "Y");
    }

    private String padLeftZero(String val, int length) {
        if (val.length() >= length) {
            return val.substring(val.length() - length);
        }
        return "0".repeat(length - val.length()) + val;
    }
}
