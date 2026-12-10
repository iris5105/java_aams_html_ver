package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.KsdcodeDetailDto;
import com.kfp.aams.domain.codemanagement.dto.KsdcodeMasterDto;
import com.kfp.aams.domain.codemanagement.dto.KsdcodeSaveRequestDto;
import com.kfp.aams.domain.codemanagement.entity.Ksdcode;
import com.kfp.aams.domain.codemanagement.entity.KsdcodeId;
import com.kfp.aams.domain.codemanagement.mapper.KsdcodeMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * W_KSDCODE (예탁원 코드관리) 서비스
 */
@Service
@RequiredArgsConstructor
public class KsdcodeService {

    private final KsdcodeMapper ksdcodeMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<KsdcodeMasterDto> getMasterList() {
        return ksdcodeMapper.selectMasterList();
    }

    @Transactional(readOnly = true)
    public List<KsdcodeDetailDto> getDetailList(String grCd) {
        if (!StringUtils.hasText(grCd)) {
            return List.of();
        }
        return ksdcodeMapper.selectDetailList(grCd.trim());
    }

    @Transactional
    public int save(KsdcodeSaveRequestDto req) {
        if (req == null) {
            return 0;
        }
        int count = 0;
        count += saveMasters(req.getMasters());
        count += saveDetails(req.getDetails());
        em.flush();
        return count;
    }

    private int saveMasters(List<KsdcodeMasterDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (KsdcodeMasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String targetGrCd = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                if (StringUtils.hasText(targetGrCd)) {
                    Ksdcode existing = em.find(Ksdcode.class, new KsdcodeId(targetGrCd.trim(), "."));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (KsdcodeMasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String grCd = trimOrNull(dto.getGrCd());
            if (!StringUtils.hasText(grCd)) {
                throw new IllegalArgumentException("코드(GR_CD)는 필수입니다.");
            }
            grCd = grCd.toUpperCase();

            String origGrCd = trimOrNull(dto.getOrigGrCd());
            if (!isNew && StringUtils.hasText(origGrCd) && !origGrCd.equalsIgnoreCase(grCd)) {
                Ksdcode oldEntity = em.find(Ksdcode.class, new KsdcodeId(origGrCd, "."));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            KsdcodeId pk = new KsdcodeId(grCd, ".");
            Ksdcode entity = em.find(Ksdcode.class, pk);
            if (entity == null) {
                entity = new Ksdcode();
                entity.setGrCd(grCd);
                entity.setSebuCd(".");
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
            }
            count++;
        }
        return count;
    }

    private int saveDetails(List<KsdcodeDetailDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (KsdcodeDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String g = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                String s = firstNonBlank(dto.getOrigSebuCd(), dto.getSebuCd());
                if (StringUtils.hasText(g) && StringUtils.hasText(s)) {
                    Ksdcode existing = em.find(Ksdcode.class, new KsdcodeId(g.trim(), s.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (KsdcodeDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String grCd = trimOrNull(dto.getGrCd());
            String sebuCd = trimOrNull(dto.getSebuCd());
            if (!StringUtils.hasText(grCd) || !StringUtils.hasText(sebuCd)) {
                throw new IllegalArgumentException("그룹코드와 세부코드는 필수입니다.");
            }
            grCd = grCd.toUpperCase();
            sebuCd = sebuCd.toUpperCase();

            String origG = trimOrNull(dto.getOrigGrCd());
            String origS = trimOrNull(dto.getOrigSebuCd());
            if (!isNew && StringUtils.hasText(origG) && StringUtils.hasText(origS)
                    && (!origG.equalsIgnoreCase(grCd) || !origS.equalsIgnoreCase(sebuCd))) {
                Ksdcode oldEntity = em.find(Ksdcode.class, new KsdcodeId(origG, origS));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            KsdcodeId pk = new KsdcodeId(grCd, sebuCd);
            Ksdcode entity = em.find(Ksdcode.class, pk);
            if (entity == null) {
                entity = new Ksdcode();
                entity.setGrCd(grCd);
                entity.setSebuCd(sebuCd);
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setGrcdF1(trimToNull(dto.getGrcdF1()));
                entity.setRefBank(trimToNull(dto.getRefBank()));
                entity.setRefSamu(trimToNull(dto.getRefSamu()));
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setGrcdF1(trimToNull(dto.getGrcdF1()));
                entity.setRefBank(trimToNull(dto.getRefBank()));
                entity.setRefSamu(trimToNull(dto.getRefSamu()));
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

    private static String firstNonBlank(String a, String b) {
        if (StringUtils.hasText(a)) {
            return a;
        }
        return StringUtils.hasText(b) ? b : null;
    }

    private static String trimOrNull(String val) {
        return val != null ? val.trim() : null;
    }

    private static String trimToNull(String val) {
        if (val == null) {
            return null;
        }
        String t = val.trim();
        return t.isEmpty() ? null : t;
    }
}
