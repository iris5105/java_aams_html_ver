package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.codemanagement.dto.Ja990hBondDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hBondTypeDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hDangaDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hPeriodDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hSaveRequestDto;
import com.kfp.aams.domain.codemanagement.entity.Scj0ig;
import com.kfp.aams.domain.codemanagement.entity.Scj0igId;
import com.kfp.aams.domain.codemanagement.entity.Scm0cj;
import com.kfp.aams.domain.codemanagement.entity.Scm0cjId;
import com.kfp.aams.domain.codemanagement.entity.Scx0cb;
import com.kfp.aams.domain.codemanagement.entity.Scx0cbId;
import com.kfp.aams.domain.codemanagement.mapper.Ja990hMapper;
import com.kfp.aams.domain.subscriptionrights.entity.Scm0cjKap;
import com.kfp.aams.domain.subscriptionrights.mapper.repository.Scm0cjKapRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * W_JA990H (채권 종목관리) 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class Ja990hService {

    private final Ja990hMapper ja990hMapper;
    private final Scm0cjKapRepository scm0cjKapRepository;
    private final WorkDateService workDateService;
    private final EntityManager em;
    private final JdbcTemplate jdbcTemplate;

    @Transactional(readOnly = true)
    public String getWorkDate(String corpGr) {
        return workDateService.getWorkDateOrDefault(corpGr);
    }

    @Transactional(readOnly = true)
    public List<Ja990hBondDto> getBondList(String corpGr, String bondAttr) {
        if (corpGr == null || corpGr.isBlank() || bondAttr == null || bondAttr.isBlank()) {
            return Collections.emptyList();
        }
        LocalDate wkdate = LocalDate.parse(getWorkDate(corpGr.trim()));
        return ja990hMapper.selectBondList(corpGr.trim(), bondAttr.trim(), wkdate);
    }

    @Transactional(readOnly = true)
    public List<Ja990hPeriodDto> getPeriodList(String corpGr, String jmCd, BigDecimal nowNo) {
        if (corpGr == null || corpGr.isBlank() || jmCd == null || jmCd.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hMapper.selectPeriodList(corpGr.trim(), jmCd.trim(), nowNo);
    }

    @Transactional(readOnly = true)
    public List<Ja990hBondTypeDto> getBondTypes(String bondAttr) {
        if (bondAttr == null || bondAttr.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hMapper.selectBondTypes(bondAttr.trim());
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getBondTypeDddw(String bondAttr) {
        if (bondAttr == null || bondAttr.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hMapper.selectBondTypeDddw(bondAttr.trim());
    }

    @Transactional(readOnly = true)
    public Scm0cjKap getKapBondInfo(String asCjCd) {
        if (asCjCd == null || asCjCd.isBlank()) {
            return null;
        }
        return scm0cjKapRepository.findById(asCjCd.trim()).orElse(null);
    }

    /**
     * 채권 단가/유효이자율/상환손익 계산 (d_danga.srd / AAMS.SR_BOND_CALC)
     */
    public Ja990hDangaDto calcBondDanga(String corpGr, LocalDate ymd, String jmCd,
                                        BigDecimal aekm, BigDecimal danga, BigDecimal aek) {
        Ja990hDangaDto fallback = Ja990hDangaDto.builder()
                .jmCd(jmCd)
                .d0(ymd)
                .aekm(aekm != null ? aekm : BigDecimal.valueOf(100000000L))
                .sDanga(danga != null ? danga : BigDecimal.valueOf(10000L))
                .aek(aek != null ? aek : BigDecimal.valueOf(100000000L))
                .build();

        if (corpGr == null || corpGr.isBlank() || jmCd == null || jmCd.isBlank() || ymd == null) {
            return fallback;
        }

        String ymdStr = ymd.format(DateTimeFormatter.BASIC_ISO_DATE);
        BigDecimal pAekm = fallback.getAekm();
        BigDecimal pDanga = fallback.getSDanga();
        BigDecimal pAek = fallback.getAek();

        try {
            Ja990hDangaDto result = jdbcTemplate.execute(
                    "{ call AAMS.SR_BOND_CALC(?, ?, ?, ?, ?, ?, ?) }",
                    (CallableStatement cs) -> {
                        cs.setString(1, corpGr.trim());
                        cs.setString(2, ymdStr);
                        cs.setString(3, jmCd.trim());
                        cs.setBigDecimal(4, pAekm);
                        cs.setBigDecimal(5, pDanga);
                        cs.setBigDecimal(6, pAek);
                        cs.registerOutParameter(7, Types.REF_CURSOR);
                        cs.execute();

                        try (ResultSet rs = (ResultSet) cs.getObject(7)) {
                            if (rs != null && rs.next()) {
                                return Ja990hDangaDto.builder()
                                        .rtKey(rs.getString(1))
                                        .d0(toLocalDate(rs.getObject(2), ymd))
                                        .yuhyoRt(rs.getBigDecimal(3))
                                        .danga(rs.getBigDecimal(4))
                                        .ssonik(rs.getBigDecimal(5))
                                        .d1(toLocalDate(rs.getObject(6), null))
                                        .yuhyoRt1(rs.getBigDecimal(7))
                                        .danga1(rs.getBigDecimal(8))
                                        .ssonik1(rs.getBigDecimal(9))
                                        .d2(toLocalDate(rs.getObject(10), null))
                                        .yuhyoRt2(rs.getBigDecimal(11))
                                        .danga2(rs.getBigDecimal(12))
                                        .ssonik2(rs.getBigDecimal(13))
                                        .jmCd(jmCd.trim())
                                        .aekm(pAekm)
                                        .sDanga(pDanga)
                                        .aek(pAek)
                                        .build();
                            }
                        }
                        return null;
                    }
            );
            return result != null ? result : fallback;
        } catch (Exception e) {
            log.warn("[W_JA990H] AAMS.SR_BOND_CALC call failed (jmCd={}): {}", jmCd, e.getMessage());
            return fallback;
        }
    }

    /**
     * 구간이자 생성 프로시저(SR_SCJ0IG) 호출
     */
    @Transactional
    public void generatePeriodInterest(String corpGr, String jmCd) {
        if (corpGr == null || corpGr.isBlank()) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        String workDateDot = LocalDate.parse(getWorkDate(corpGr.trim()))
                .format(DateTimeFormatter.ofPattern("yyyy.MM.dd"));

        StoredProcedureQuery query = em.createStoredProcedureQuery("KFP.SR_SCJ0IG");
        query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
        query.setParameter(1, corpGr.trim());
        query.setParameter(2, workDateDot);

        if (jmCd != null && !jmCd.isBlank()) {
            query.registerStoredProcedureParameter(3, String.class, ParameterMode.IN);
            query.setParameter(3, jmCd.trim());
        }
        query.execute();
    }

    /**
     * API 종목 생성 (w_ja990h.srw cb_api::clicked)
     */
    @Transactional
    public void createApiBond(String corpGr, String jmCd) {
        if (corpGr == null || corpGr.isBlank() || jmCd == null || jmCd.isBlank()) {
            throw new IllegalArgumentException("회사그룹 및 종목코드가 필요합니다.");
        }
        String cg = corpGr.trim();
        String code = jmCd.trim();

        BigDecimal nowGuganNo = ja990hMapper.selectNowGuganNo(cg, code);
        if (nowGuganNo != null && nowGuganNo.compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalStateException("이미 등록된 종목입니다.");
        }

        ja990hMapper.insertScm0cjApiBack(cg, code);
        ja990hMapper.deleteScm0cjByJmCd(cg, code);

        int inserted = ja990hMapper.insertScm0cjFromApi(cg, code);
        if (inserted != 1) {
            throw new IllegalStateException("API 종목요청내용 확인 후 다시 실행하세요.");
        }
    }

    /**
     * 일괄 저장 (Tab 1: 채권종목 + 이자구간, Tab 2: 채권종류)
     */
    @Transactional
    public void save(Ja990hSaveRequestDto request, String userId) {
        if (request == null || request.getCorpGr() == null || request.getCorpGr().isBlank()) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        String corpGr = request.getCorpGr().trim();
        String actor = (userId != null && !userId.isBlank()) ? userId.trim() : "SYSTEM";
        LocalDateTime now = LocalDateTime.now();

        if ("T2".equalsIgnoreCase(request.getTabType())) {
            saveBondTypes(request.getBondTypeList());
            return;
        }

        // T1: 채권종목 C/U/D
        if (request.getBondList() != null) {
            for (Ja990hBondDto dto : request.getBondList()) {
                if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                    if (dto.getJmCd() == null || dto.getJmCd().isBlank()) continue;
                    String jmCd = dto.getJmCd().trim();
                    ja990hMapper.deleteScm0bjByJmCd(corpGr, jmCd);
                    ja990hMapper.deleteScj0igByJmCd(corpGr, jmCd);
                    Scm0cj target = em.find(Scm0cj.class, new Scm0cjId(corpGr, jmCd));
                    if (target != null) {
                        em.remove(target);
                    }
                }
            }
            em.flush();

            for (Ja990hBondDto dto : request.getBondList()) {
                if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                    continue;
                }
                if (dto.getJmCd() == null || dto.getJmCd().isBlank()) {
                    throw new IllegalArgumentException("종목코드는 필수입니다.");
                }
                String jmCd = dto.getJmCd().trim();
                boolean isCreate = Boolean.TRUE.equals(dto.getIsNew()) || "C".equalsIgnoreCase(dto.getRowStatus());
                boolean isUpdate = Boolean.TRUE.equals(dto.getIsUpdated()) || "U".equalsIgnoreCase(dto.getRowStatus());

                if (isCreate) {
                    Scm0cj entity = Scm0cj.builder()
                            .corpGr(corpGr)
                            .jmCd(jmCd)
                            .build();
                    applyBondFields(entity, dto);
                    em.persist(entity);
                    if (dto.getAsCjCd() != null && !dto.getAsCjCd().isBlank()) {
                        ja990hMapper.insertApiBondQueue(corpGr, dto.getAsCjCd().trim());
                    }
                } else if (isUpdate) {
                    Scm0cj entity = em.find(Scm0cj.class, new Scm0cjId(corpGr, jmCd));
                    if (entity != null) {
                        if (isInterestKeyChanged(entity, dto)) {
                            ja990hMapper.deleteScj0igByJmCd(corpGr, jmCd);
                        }
                        applyBondFields(entity, dto);
                    }
                }
            }
        }

        // T1: 이자구간(SCJ0IG) C/U/D
        if (request.getPeriodList() != null) {
            for (Ja990hPeriodDto dto : request.getPeriodList()) {
                if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                    if (dto.getJmCd() == null || dto.getIjaGb() == null || dto.getGuganNo() == null) continue;
                    Scj0ig target = em.find(Scj0ig.class,
                            new Scj0igId(corpGr, dto.getJmCd().trim(), dto.getIjaGb().trim(), dto.getGuganNo()));
                    if (target != null) {
                        em.remove(target);
                    }
                }
            }
            em.flush();

            for (Ja990hPeriodDto dto : request.getPeriodList()) {
                if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                    continue;
                }
                if (dto.getJmCd() == null || dto.getIjaGb() == null || dto.getGuganNo() == null) {
                    throw new IllegalArgumentException("이자구간 저장 시 종목코드, 구분, 구간번호는 필수입니다.");
                }
                Scj0igId id = new Scj0igId(corpGr, dto.getJmCd().trim(), dto.getIjaGb().trim(), dto.getGuganNo());
                boolean isCreate = Boolean.TRUE.equals(dto.getIsNew()) || "C".equalsIgnoreCase(dto.getRowStatus());
                boolean isUpdate = Boolean.TRUE.equals(dto.getIsUpdated()) || "U".equalsIgnoreCase(dto.getRowStatus());

                if (isCreate) {
                    Scj0ig existing = em.find(Scj0ig.class, id);
                    if (existing != null) {
                        applyPeriodFields(existing, dto, actor, now);
                    } else {
                        Scj0ig created = Scj0ig.builder()
                                .corpGr(corpGr)
                                .jmCd(dto.getJmCd().trim())
                                .ijaGb(dto.getIjaGb().trim())
                                .guganNo(dto.getGuganNo())
                                .build();
                        applyPeriodFields(created, dto, actor, now);
                        em.persist(created);
                    }
                } else if (isUpdate) {
                    Scj0ig entity = em.find(Scj0ig.class, id);
                    if (entity != null) {
                        applyPeriodFields(entity, dto, actor, now);
                    }
                }
            }
        }
    }

    private void saveBondTypes(List<Ja990hBondTypeDto> list) {
        if (list == null) return;
        for (Ja990hBondTypeDto dto : list) {
            if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) {
                if (dto.getBondAttr() == null || dto.getBondSeq() == null || dto.getBondCd() == null) continue;
                Scx0cb target = em.find(Scx0cb.class,
                        new Scx0cbId(dto.getBondAttr().trim(), dto.getBondSeq().trim(), dto.getBondCd().trim()));
                if (target != null) {
                    em.remove(target);
                }
            }
        }
        em.flush();

        for (Ja990hBondTypeDto dto : list) {
            if (Boolean.TRUE.equals(dto.getIsDeleted()) || "D".equalsIgnoreCase(dto.getRowStatus())) continue;
            if (dto.getBondAttr() == null || dto.getBondSeq() == null || dto.getBondCd() == null) {
                throw new IllegalArgumentException("채권속성, 적용No., 채권종류코드는 필수입니다.");
            }
            Scx0cbId id = new Scx0cbId(dto.getBondAttr().trim(), dto.getBondSeq().trim(), dto.getBondCd().trim());
            boolean isCreate = Boolean.TRUE.equals(dto.getIsNew()) || "C".equalsIgnoreCase(dto.getRowStatus());
            boolean isUpdate = Boolean.TRUE.equals(dto.getIsUpdated()) || "U".equalsIgnoreCase(dto.getRowStatus());

            if (isCreate) {
                Scx0cb existing = em.find(Scx0cb.class, id);
                if (existing != null) {
                    existing.setBondNm(dto.getBondNm());
                    existing.setBondFnm(dto.getBondFnm());
                    existing.setJySuikCd(dto.getJySuikCd());
                } else {
                    em.persist(Scx0cb.builder()
                            .bondAttr(dto.getBondAttr().trim())
                            .bondSeq(dto.getBondSeq().trim())
                            .bondCd(dto.getBondCd().trim())
                            .bondNm(dto.getBondNm())
                            .bondFnm(dto.getBondFnm())
                            .jySuikCd(dto.getJySuikCd())
                            .build());
                }
            } else if (isUpdate) {
                Scx0cb entity = em.find(Scx0cb.class, id);
                if (entity != null) {
                    entity.setBondNm(dto.getBondNm());
                    entity.setBondFnm(dto.getBondFnm());
                    entity.setJySuikCd(dto.getJySuikCd());
                }
            }
        }
    }

    private boolean isInterestKeyChanged(Scm0cj entity, Ja990hBondDto dto) {
        return !Objects.equals(entity.getBalhYmd(), dto.getBalhYmd())
                || !Objects.equals(entity.getIjaJigubGb(), dto.getIjaJigubGb())
                || !Objects.equals(entity.getBondCd(), dto.getBondCd())
                || !Objects.equals(entity.getHalinGb(), dto.getHalinGb())
                || !Objects.equals(entity.getHalinIyul(), dto.getHalinIyul())
                || !Objects.equals(entity.getYyIjaHoisu(), dto.getYyIjaHoisu())
                || !Objects.equals(entity.getPyomIyul(), dto.getPyomIyul())
                || !Objects.equals(entity.getHaljIyul(), dto.getHaljIyul());
    }

    private void applyBondFields(Scm0cj target, Ja990hBondDto dto) {
        target.setCjFnm(dto.getCjFnm());
        target.setCjNm(dto.getCjNm());
        target.setCjEnm(dto.getCjEnm());
        target.setBondAttr(dto.getBondAttr());
        target.setBondCd(dto.getBondCd());
        target.setBalhSeq(dto.getBalhSeq());
        target.setBalhAek(dto.getBalhAek());
        target.setBalhGa(dto.getBalhGa());
        target.setBalhYmd(dto.getBalhYmd());
        target.setMedoYmd(dto.getMedoYmd());
        target.setSanghwYmd(dto.getSanghwYmd());
        target.setBunhalGb(dto.getBunhalGb());
        target.setYdongGb(dto.getYdongGb());
        target.setSangjGb(dto.getSangjGb());
        target.setSunhuGb(dto.getSunhuGb());
        target.setHalinGb(dto.getHalinGb());
        target.setIjaJigubGb(dto.getIjaJigubGb());
        target.setIjaYySu(dto.getIjaYySu());
        target.setYyIjaHoisu(dto.getYyIjaHoisu());
        target.setTotIjaHoicha(dto.getTotIjaHoicha());
        target.setPyomIyul(dto.getPyomIyul());
        target.setHalinIyul(dto.getHalinIyul());
        target.setMangiIyul(dto.getMangiIyul());
        target.setMangiSanghwPer(dto.getMangiSanghwPer());
        target.setNowGuganNo(dto.getNowGuganNo());
        target.setSunmeIjaYmd(dto.getSunmeIjaYmd());
        target.setBfIjaYmd(dto.getBfIjaYmd());
        target.setAfIjaYmd(dto.getAfIjaYmd());
        target.setBudoYmd(dto.getBudoYmd());
        target.setBojngCo(dto.getBojngCd());
        target.setJachCd(dto.getJachCd());
        target.setBalhCo(dto.getBalhCo());
        target.setHaljIyul(dto.getHaljIyul());
        target.setJmCreDt(dto.getJmCreDt());
        target.setAsCjCd(dto.getAsCjCd());
        target.setMojibGb(dto.getMojibGb());
        target.setSunTaxNapbuGb(dto.getSunTaxNapbuGb());
        target.setHoliIjaSu(dto.getHoliIjaSu());
        target.setSanghwIjaGb1(dto.getSanghwIjaGb1());
        target.setSanghwIjaGb2(dto.getSanghwIjaGb2());
        target.setSanghwIjaIyul(dto.getSanghwIjaIyul());
        target.setSanghwAekmGb1(dto.getSanghwAekmGb1());
        target.setSanghwAekmGb2(dto.getSanghwAekmGb2());
        target.setSanghwAekmIyul(dto.getSanghwAekmIyul());
    }

    private void applyPeriodFields(Scj0ig target, Ja990hPeriodDto dto, String actor, LocalDateTime now) {
        target.setGuganIlsu(dto.getGuganIlsu());
        target.setGuganIja(dto.getGuganIja());
        target.setGuganIyul(dto.getGuganIyul());
        target.setBfIjaYmd(dto.getBfIjaYmd());
        target.setAfIjaYmd(dto.getAfIjaYmd());
        target.setComIjaGb(dto.getComIjaGb());
        target.setChgIjaYmd(dto.getChgIjaYmd());
        target.setBfGuganIyul(dto.getBfGuganIyul());
        target.setBfGuganIja(dto.getBfGuganIja());
        target.setIpUser(actor);
        target.setIpYmd(now);
    }

    private LocalDate toLocalDate(Object val, LocalDate fallback) {
        if (val == null) return fallback;
        if (val instanceof LocalDate ld) return ld;
        if (val instanceof Timestamp ts) return ts.toLocalDateTime().toLocalDate();
        if (val instanceof java.sql.Date sd) return sd.toLocalDate();
        try {
            String s = String.valueOf(val).trim().substring(0, 10);
            return LocalDate.parse(s);
        } catch (Exception e) {
            return fallback;
        }
    }
}
