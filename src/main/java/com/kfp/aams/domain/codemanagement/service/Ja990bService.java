package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Ja990bAddDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bSaveRequestDto;
import com.kfp.aams.domain.codemanagement.entity.Szx0su;
import com.kfp.aams.domain.codemanagement.entity.Szx0suId;
import com.kfp.aams.domain.codemanagement.mapper.Ja990bMapper;
import com.kfp.aams.domain.foreignassetmanagement.entity.Szx2mm;
import com.kfp.aams.domain.foreignassetmanagement.entity.Szx2mmId;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * W_JA990B (매매처) 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja990bService {

    private final Ja990bMapper ja990bMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Ja990bMasterDto> getMasterList(String corpGr) {
        if (!StringUtils.hasText(corpGr)) {
            return List.of();
        }
        return ja990bMapper.selectMasterList(corpGr.trim());
    }

    @Transactional(readOnly = true)
    public List<Ja990bDetailDto> getDetailList(String corpGr, String trCoCd) {
        if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(trCoCd)) {
            return List.of();
        }
        return ja990bMapper.selectDetailList(corpGr.trim(), trCoCd.trim());
    }

    @Transactional(readOnly = true)
    public List<Ja990bAddDto> getAddCandidates(String corpGr) {
        if (!StringUtils.hasText(corpGr)) {
            return List.of();
        }
        return ja990bMapper.selectAddCandidates(corpGr.trim());
    }

    @Transactional
    public void addFromCandidate(String corpGr, Ja990bAddDto candidate) {
        if (!StringUtils.hasText(corpGr) || candidate == null || !StringUtils.hasText(candidate.getKsdCd())) {
            throw new IllegalArgumentException("회사그룹 또는 매매처 코드가 누락되었습니다.");
        }
        String c = corpGr.trim();
        String code = candidate.getKsdCd().trim().toUpperCase();
        Szx2mmId pk = new Szx2mmId(c, code);
        if (em.find(Szx2mm.class, pk) != null) {
            throw new IllegalArgumentException("이미 등록된 매매처 코드입니다: " + code);
        }
        Szx2mm entity = Szx2mm.builder()
                .corpGr(c)
                .trCoCd(code)
                .trCoNm(trimToNull(candidate.getXxKsdCd()))
                .trGb(trimToNull(candidate.getTrGb()))
                .fssTrCoCd(trimToNull(candidate.getFssTrCoCd()))
                .compCd(trimToNull(candidate.getCompCd()))
                .bankCd(null)
                .used("1")
                .cutGb(trimToNull(candidate.getCutGb()))
                .insUser("ADD")
                .build();
        em.persist(entity);
        em.flush();
    }

    @Transactional
    public int save(Ja990bSaveRequestDto req) {
        if (req == null || !StringUtils.hasText(req.getCorpGr())) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        String defaultCorpGr = req.getCorpGr().trim();
        int count = 0;
        count += saveMasters(defaultCorpGr, req.getMasters());
        count += saveDetails(defaultCorpGr, req.getDetails());
        em.flush();
        return count;
    }

    private int saveMasters(String defaultCorpGr, List<Ja990bMasterDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja990bMasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String c = firstNonBlank(dto.getOrigCorpGr(), dto.getCorpGr(), defaultCorpGr);
                String k = firstNonBlank(dto.getOrigKsdCd(), dto.getKsdCd());
                if (StringUtils.hasText(c) && StringUtils.hasText(k)) {
                    Szx2mm existing = em.find(Szx2mm.class, new Szx2mmId(c.trim(), k.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990bMasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String corpGr = firstNonBlank(dto.getCorpGr(), defaultCorpGr);
            String ksdCd = trimOrNull(dto.getKsdCd());
            if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(ksdCd)) {
                throw new IllegalArgumentException("매매처 코드는 필수입니다.");
            }
            corpGr = corpGr.trim();
            ksdCd = ksdCd.toUpperCase();

            String origC = trimOrNull(dto.getOrigCorpGr());
            String origK = trimOrNull(dto.getOrigKsdCd());
            if (!isNew && StringUtils.hasText(origC) && StringUtils.hasText(origK)
                    && (!origC.equals(corpGr) || !origK.equalsIgnoreCase(ksdCd))) {
                Szx2mm oldEntity = em.find(Szx2mm.class, new Szx2mmId(origC, origK));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx2mmId pk = new Szx2mmId(corpGr, ksdCd);
            Szx2mm entity = em.find(Szx2mm.class, pk);
            if (entity == null) {
                entity = new Szx2mm();
                entity.setCorpGr(corpGr);
                entity.setTrCoCd(ksdCd);
                applyMasterFields(entity, dto);
                em.persist(entity);
            } else {
                applyMasterFields(entity, dto);
            }
            count++;
        }
        return count;
    }

    private void applyMasterFields(Szx2mm entity, Ja990bMasterDto dto) {
        entity.setTrCoNm(trimToNull(dto.getXxKsdCd()));
        entity.setTrGb(StringUtils.hasText(dto.getTrGb()) ? dto.getTrGb().trim() : "1");
        entity.setFssTrCoCd(trimToNull(dto.getFssTrCoCd()));
        entity.setCompCd(trimToNull(dto.getCompCd()));
        entity.setBankCd(trimToNull(dto.getBankCd()));
        entity.setUsed(StringUtils.hasText(dto.getUsed()) ? dto.getUsed().trim() : "1");
        entity.setCutGb(StringUtils.hasText(dto.getCutGb()) ? dto.getCutGb().trim() : "0");
        entity.setMap(trimToNull(dto.getMap()));
        entity.setDivPrePer(dto.getDivPrePer());
        entity.setDivBasicPer(dto.getDivBasicPer());
        entity.setDivSuccessPer(dto.getDivSuccessPer());
        entity.setBigo(trimToNull(dto.getBigo()));
        entity.setKsdRef(trimToNull(dto.getKsdRef()));
    }

    private int saveDetails(String defaultCorpGr, List<Ja990bDetailDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja990bDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String c = firstNonBlank(dto.getCorpGr(), defaultCorpGr);
                String t = trimOrNull(dto.getTrCoCd());
                BigDecimal f = dto.getOrigFromChgylGa() != null ? dto.getOrigFromChgylGa() : dto.getFromChgylGa();
                BigDecimal to = dto.getOrigToChgylGa() != null ? dto.getOrigToChgylGa() : dto.getToChgylGa();
                if (StringUtils.hasText(c) && StringUtils.hasText(t) && f != null && to != null) {
                    Szx0su existing = em.find(Szx0su.class, new Szx0suId(c.trim(), t, f, to));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990bDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String corpGr = firstNonBlank(dto.getCorpGr(), defaultCorpGr);
            String trCoCd = trimOrNull(dto.getTrCoCd());
            BigDecimal fromGa = dto.getFromChgylGa();
            BigDecimal toGa = dto.getToChgylGa();
            if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(trCoCd) || fromGa == null || toGa == null) {
                throw new IllegalArgumentException("From 구간액, To 구간액은 필수입니다.");
            }
            corpGr = corpGr.trim();
            trCoCd = trCoCd.toUpperCase();

            BigDecimal origFrom = dto.getOrigFromChgylGa();
            BigDecimal origTo = dto.getOrigToChgylGa();
            if (!isNew && origFrom != null && origTo != null
                    && (origFrom.compareTo(fromGa) != 0 || origTo.compareTo(toGa) != 0)) {
                Szx0su oldEntity = em.find(Szx0su.class, new Szx0suId(corpGr, trCoCd, origFrom, origTo));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            BigDecimal susuRt = dto.getSusuRt();
            if (susuRt == null && dto.getCsusuRt() != null) {
                susuRt = dto.getCsusuRt().divide(BigDecimal.valueOf(100), 8, RoundingMode.HALF_UP);
            }

            Szx0suId pk = new Szx0suId(corpGr, trCoCd, fromGa, toGa);
            Szx0su entity = em.find(Szx0su.class, pk);
            if (entity == null) {
                entity = new Szx0su();
                entity.setCorpGr(corpGr);
                entity.setTrCoCd(trCoCd);
                entity.setFromChgylGa(fromGa);
                entity.setToChgylGa(toGa);
                entity.setSusuSangGa(dto.getSusuSangGa());
                entity.setSusuRt(susuRt);
                em.persist(entity);
            } else {
                entity.setSusuSangGa(dto.getSusuSangGa());
                entity.setSusuRt(susuRt);
            }
            count++;
        }
        return count;
    }

    private static boolean isDeleted(Boolean isDeleted, String rowStatus) {
        return Boolean.TRUE.equals(isDeleted) || "D".equalsIgnoreCase(rowStatus);
    }

    private static boolean isNewRow(Boolean isNew, String rowStatus) {
        return Boolean.TRUE.equals(isNew) || "C".equalsIgnoreCase(rowStatus);
    }

    private static boolean isUpdatedRow(Boolean isUpdated, String rowStatus) {
        return Boolean.TRUE.equals(isUpdated) || "U".equalsIgnoreCase(rowStatus);
    }

    private static String firstNonBlank(String... vals) {
        if (vals == null) return null;
        for (String v : vals) {
            if (StringUtils.hasText(v)) return v;
        }
        return null;
    }

    private static String trimOrNull(String val) {
        return val != null ? val.trim() : null;
    }

    private static String trimToNull(String val) {
        if (val == null) return null;
        String t = val.trim();
        return t.isEmpty() ? null : t;
    }
}
