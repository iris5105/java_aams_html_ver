package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Szx0waDto;
import com.kfp.aams.domain.codemanagement.mapper.Szx0waMapper;
import com.kfp.aams.domain.usportfoliomodel.entity.Szx0wa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;

/**
 * W_SZX0WA (국가코드 관리) 서비스
 */
@Service
@RequiredArgsConstructor
public class Szx0waService {

    private final Szx0waMapper szx0waMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Szx0waDto> getList() {
        return szx0waMapper.selectList();
    }

    @Transactional
    public int save(List<Szx0waDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Szx0waDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String target = StringUtils.hasText(dto.getOrigNationCd()) ? dto.getOrigNationCd().trim() : trimOrNull(dto.getNationCd());
                if (StringUtils.hasText(target)) {
                    Szx0wa existing = em.find(Szx0wa.class, target);
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Szx0waDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String nationCd = trimOrNull(dto.getNationCd());
            if (!StringUtils.hasText(nationCd)) {
                throw new IllegalArgumentException("국가코드는 필수입니다.");
            }
            nationCd = nationCd.toUpperCase();

            String orig = trimOrNull(dto.getOrigNationCd());
            if (!isNew && StringUtils.hasText(orig) && !orig.equalsIgnoreCase(nationCd)) {
                Szx0wa oldEntity = em.find(Szx0wa.class, orig);
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx0wa entity = em.find(Szx0wa.class, nationCd);
            if (entity == null) {
                entity = new Szx0wa();
                entity.setNationCd(nationCd);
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

    private void applyFields(Szx0wa entity, Szx0waDto dto) {
        entity.setCurrency(StringUtils.hasText(dto.getCurrency()) ? dto.getCurrency().trim().toUpperCase() : null);
        entity.setNationHnm(trimToNull(dto.getNationHnm()));
        entity.setNationEnm(trimToNull(dto.getNationEnm()));
        entity.setCurrencyGb(trimToNull(dto.getCurrencyGb()));
        entity.setSjx0jb(StringUtils.hasText(dto.getSjx0jb()) ? dto.getSjx0jb().trim() : "0");
        entity.setCurrencyNm(trimToNull(dto.getCurrencyNm()));
        entity.setCurrencyEnm(trimToNull(dto.getCurrencyEnm()));
        entity.setGroupNm(trimToNull(dto.getGroupNm()));
        entity.setApiId(trimToNull(dto.getApiId()));
        entity.setUnitAek(dto.getUnitAek() != null ? dto.getUnitAek() : BigDecimal.ONE);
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
