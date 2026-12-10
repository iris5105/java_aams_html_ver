package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Szx0ymDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Szx0ymMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Szx0ymSaveRequestDto;
import com.kfp.aams.domain.codemanagement.mapper.Szx0ymMapper;
import com.kfp.aams.domain.foreignassetmanagement.entity.Szx0ym;
import com.kfp.aams.domain.foreignassetmanagement.entity.Szx0ymId;
import com.kfp.aams.domain.usportfoliomodel.entity.Szx0gr;
import com.kfp.aams.domain.usportfoliomodel.entity.Szx0grId;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * W_SZX0YM (년월관리) 서비스
 */
@Service
@RequiredArgsConstructor
public class Szx0ymService {

    private static final String GR_CD_HX = "HX";

    private final Szx0ymMapper szx0ymMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Szx0ymMasterDto> getMasterList() {
        return szx0ymMapper.selectMasterList();
    }

    @Transactional(readOnly = true)
    public List<Szx0ymDetailDto> getDetailList(String ymdGb) {
        if (!StringUtils.hasText(ymdGb)) {
            return List.of();
        }
        return szx0ymMapper.selectDetailList(ymdGb.trim());
    }

    @Transactional
    public int save(Szx0ymSaveRequestDto req) {
        if (req == null) {
            return 0;
        }
        int count = 0;
        count += saveMasters(req.getMasters());
        count += saveDetails(req.getDetails());
        em.flush();
        return count;
    }

    private int saveMasters(List<Szx0ymMasterDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Szx0ymMasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String target = StringUtils.hasText(dto.getOrigYmdGb()) ? dto.getOrigYmdGb().trim() : trimOrNull(dto.getYmdGb());
                if (StringUtils.hasText(target)) {
                    Szx0gr existing = em.find(Szx0gr.class, new Szx0grId(GR_CD_HX, target));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Szx0ymMasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String ymdGb = trimOrNull(dto.getYmdGb());
            if (!StringUtils.hasText(ymdGb)) {
                throw new IllegalArgumentException("년월구분은 필수입니다.");
            }
            ymdGb = ymdGb.toUpperCase();

            String orig = trimOrNull(dto.getOrigYmdGb());
            if (!isNew && StringUtils.hasText(orig) && !orig.equalsIgnoreCase(ymdGb)) {
                Szx0gr oldEntity = em.find(Szx0gr.class, new Szx0grId(GR_CD_HX, orig));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx0grId pk = new Szx0grId(GR_CD_HX, ymdGb);
            Szx0gr entity = em.find(Szx0gr.class, pk);
            if (entity == null) {
                entity = new Szx0gr();
                entity.setGrCd(GR_CD_HX);
                entity.setSebuCd(ymdGb);
                entity.setSebuCdNm(trimToNull(dto.getYmdNm()));
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getYmdNm()));
            }
            count++;
        }
        return count;
    }

    private int saveDetails(List<Szx0ymDetailDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Szx0ymDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String g = StringUtils.hasText(dto.getOrigYmdGb()) ? dto.getOrigYmdGb().trim() : trimOrNull(dto.getYmdGb());
                String id = StringUtils.hasText(dto.getOrigYmdId()) ? dto.getOrigYmdId().trim() : trimOrNull(dto.getYmdId());
                if (StringUtils.hasText(g) && StringUtils.hasText(id)) {
                    Szx0ym existing = em.find(Szx0ym.class, new Szx0ymId(g, id));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Szx0ymDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String ymdGb = trimOrNull(dto.getYmdGb());
            String ymdId = trimOrNull(dto.getYmdId());
            if (!StringUtils.hasText(ymdGb) || !StringUtils.hasText(ymdId)) {
                throw new IllegalArgumentException("년월구분 및 년월 ID는 필수입니다.");
            }
            ymdGb = ymdGb.toUpperCase();
            ymdId = ymdId.toUpperCase();

            String origG = trimOrNull(dto.getOrigYmdGb());
            String origId = trimOrNull(dto.getOrigYmdId());
            if (!isNew && StringUtils.hasText(origG) && StringUtils.hasText(origId)
                    && (!origG.equalsIgnoreCase(ymdGb) || !origId.equalsIgnoreCase(ymdId))) {
                Szx0ym oldEntity = em.find(Szx0ym.class, new Szx0ymId(origG, origId));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx0ymId pk = new Szx0ymId(ymdGb, ymdId);
            Szx0ym entity = em.find(Szx0ym.class, pk);
            if (entity == null) {
                entity = new Szx0ym();
                entity.setYmdGb(ymdGb);
                entity.setYmdId(ymdId);
                applyDetailFields(entity, dto);
                em.persist(entity);
            } else {
                applyDetailFields(entity, dto);
            }
            count++;
        }
        return count;
    }

    private void applyDetailFields(Szx0ym entity, Szx0ymDetailDto dto) {
        entity.setIdDaeCd(trimToNull(dto.getIdDaeCd()));
        entity.setSsDaeCd(trimToNull(dto.getSsDaeCd()));
        entity.setSrsMm(StringUtils.hasText(dto.getSrsMm()) ? dto.getSrsMm().trim().toUpperCase() : null);
        entity.setCallMm(StringUtils.hasText(dto.getCallMm()) ? dto.getCallMm().trim().toUpperCase() : null);
        entity.setPutMm(StringUtils.hasText(dto.getPutMm()) ? dto.getPutMm().trim().toUpperCase() : null);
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
