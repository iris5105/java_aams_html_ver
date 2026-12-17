package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Syx2mmDto;
import com.kfp.aams.domain.codemanagement.dto.Syx2mmSaveRequestDto;
import com.kfp.aams.domain.codemanagement.mapper.Syx2mmMapper;
import com.kfp.aams.domain.usportfoliomodel.entity.Syx2mm;
import com.kfp.aams.domain.usportfoliomodel.entity.Syx2mmId;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * W_SYX2MM (해외보관처) 서비스
 */
@Service
@RequiredArgsConstructor
public class Syx2mmService {

    private final Syx2mmMapper syx2mmMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Syx2mmDto> getList(String corpGr) {
        if (!StringUtils.hasText(corpGr)) {
            return List.of();
        }
        return syx2mmMapper.selectList(corpGr.trim());
    }

    @Transactional
    public int save(Syx2mmSaveRequestDto req) {
        if (req == null || !StringUtils.hasText(req.getCorpGr())) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        List<Syx2mmDto> rows = req.getRows();
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        String defaultCorpGr = req.getCorpGr().trim();
        int count = 0;

        for (Syx2mmDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String c = StringUtils.hasText(dto.getOrigCorpGr()) ? dto.getOrigCorpGr().trim()
                        : (StringUtils.hasText(dto.getCorpGr()) ? dto.getCorpGr().trim() : defaultCorpGr);
                String t = StringUtils.hasText(dto.getOrigTrustee()) ? dto.getOrigTrustee().trim() : trimOrNull(dto.getTrustee());
                if (StringUtils.hasText(c) && StringUtils.hasText(t)) {
                    Syx2mm existing = em.find(Syx2mm.class, new Syx2mmId(c, t));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Syx2mmDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String corpGr = StringUtils.hasText(dto.getCorpGr()) ? dto.getCorpGr().trim() : defaultCorpGr;
            String trustee = trimOrNull(dto.getTrustee());
            if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(trustee)) {
                throw new IllegalArgumentException("해외거래소 보관처 코드는 필수입니다.");
            }
            trustee = trustee.toUpperCase();

            String origC = trimOrNull(dto.getOrigCorpGr());
            String origT = trimOrNull(dto.getOrigTrustee());
            if (!isNew && StringUtils.hasText(origC) && StringUtils.hasText(origT)
                    && (!origC.equals(corpGr) || !origT.equalsIgnoreCase(trustee))) {
                Syx2mm oldEntity = em.find(Syx2mm.class, new Syx2mmId(origC, origT));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Syx2mmId pk = new Syx2mmId(corpGr, trustee);
            Syx2mm entity = em.find(Syx2mm.class, pk);
            if (entity == null) {
                entity = new Syx2mm();
                entity.setCorpGr(corpGr);
                entity.setTrustee(trustee);
                applyFields(entity, dto);
                em.persist(entity);
            } else {
                applyFields(entity, dto);
            }
            count++;
        }

        em.flush();
        return count;
    }

    private void applyFields(Syx2mm entity, Syx2mmDto dto) {
        entity.setTrusteeNm(trimToNull(dto.getTrusteeNm()));
        entity.setCurrency(StringUtils.hasText(dto.getCurrency()) ? dto.getCurrency().trim().toUpperCase() : null);
        entity.setKeepCost(dto.getKeepCost());
        entity.setTaxPer(dto.getTaxPer());
        entity.setUsed(StringUtils.hasText(dto.getUsed()) ? dto.getUsed().trim() : "1");
        entity.setFundCurrency("Y".equalsIgnoreCase(dto.getFundCurrency()) ? "Y" : "N");
        entity.setKeepCostMon(dto.getKeepCostMon());
        entity.setKeepCurrency(StringUtils.hasText(dto.getKeepCurrency()) ? dto.getKeepCurrency().trim().toUpperCase() : "USD");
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

    private static String trimOrNull(String val) {
        return val != null ? val.trim() : null;
    }

    private static String trimToNull(String val) {
        if (val == null) return null;
        String t = val.trim();
        return t.isEmpty() ? null : t;
    }
}
