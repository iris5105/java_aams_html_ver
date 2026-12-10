package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.assetmanagement.entity.Szx1gr;
import com.kfp.aams.domain.assetmanagement.entity.Szx1grId;
import com.kfp.aams.domain.codemanagement.dto.Ja990aSaveRequestDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT3Dto;
import com.kfp.aams.domain.codemanagement.entity.Szx0uj;
import com.kfp.aams.domain.codemanagement.mapper.Ja990aMapper;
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
 * W_JA990A (그룹(RD)/업종코드) 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja990aService {

    private final Ja990aMapper ja990aMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Ja990aT1MasterDto> getT1MasterList() {
        return ja990aMapper.selectT1MasterList();
    }

    @Transactional(readOnly = true)
    public List<Ja990aT1DetailDto> getT1DetailList(String grCd) {
        if (!StringUtils.hasText(grCd)) {
            return List.of();
        }
        return ja990aMapper.selectT1DetailList(grCd.trim());
    }

    @Transactional(readOnly = true)
    public List<Ja990aT2MasterDto> getT2MasterList() {
        return ja990aMapper.selectT2MasterList();
    }

    @Transactional(readOnly = true)
    public List<Ja990aT2DetailDto> getT2DetailList(String grCd) {
        if (!StringUtils.hasText(grCd)) {
            return List.of();
        }
        return ja990aMapper.selectT2DetailList(grCd.trim());
    }

    @Transactional(readOnly = true)
    public List<Ja990aT3Dto> getT3List() {
        return ja990aMapper.selectT3List();
    }

    @Transactional(readOnly = true)
    public String getFundName(String corpGr, String fundCd) {
        if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(fundCd)) {
            return null;
        }
        return ja990aMapper.selectFundName(corpGr.trim(), fundCd.trim());
    }

    @Transactional
    public int save(Ja990aSaveRequestDto req) {
        if (req == null || !StringUtils.hasText(req.getTabType())) {
            return 0;
        }

        int count = 0;
        switch (req.getTabType().trim().toUpperCase()) {
            case "T1" -> {
                count += saveT1Masters(req.getT1Masters());
                count += saveT1Details(req.getT1Details());
            }
            case "T2" -> {
                count += saveT2Masters(req.getT2Masters());
                count += saveT2Details(req.getT2Details());
            }
            case "T3" -> count += saveT3Rows(req.getT3Rows());
            default -> throw new IllegalArgumentException("지원하지 않는 탭 구분입니다: " + req.getTabType());
        }
        em.flush();
        return count;
    }

    private int saveT1Masters(List<Ja990aT1MasterDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        // 삭제 우선 처리
        for (Ja990aT1MasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String targetGrCd = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                if (StringUtils.hasText(targetGrCd)) {
                    Szx1gr existing = em.find(Szx1gr.class, new Szx1grId("0000", targetGrCd.trim(), "."));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        // 생성 및 수정
        for (Ja990aT1MasterDto dto : rows) {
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
                throw new IllegalArgumentException("대분류 코드(**)는 필수입니다.");
            }
            grCd = grCd.toUpperCase();

            String origGrCd = trimOrNull(dto.getOrigGrCd());
            if (!isNew && StringUtils.hasText(origGrCd) && !origGrCd.equalsIgnoreCase(grCd)) {
                Szx1gr oldEntity = em.find(Szx1gr.class, new Szx1grId("0000", origGrCd, "."));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx1grId pk = new Szx1grId("0000", grCd, ".");
            Szx1gr entity = em.find(Szx1gr.class, pk);
            if (entity == null) {
                entity = new Szx1gr();
                entity.setCorpGr("0000");
                entity.setGrCd(grCd);
                entity.setSebuCd(".");
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
            }
            count++;
        }
        return count;
    }

    private int saveT1Details(List<Ja990aT1DetailDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja990aT1DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String c = firstNonBlank(dto.getOrigCorpGr(), dto.getCorpGr());
                String g = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                String s = firstNonBlank(dto.getOrigSebuCd(), dto.getSebuCd());
                if (StringUtils.hasText(c) && StringUtils.hasText(g) && StringUtils.hasText(s)) {
                    Szx1gr existing = em.find(Szx1gr.class, new Szx1grId(c.trim(), g.trim(), s.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990aT1DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String corpGr = trimOrNull(dto.getCorpGr());
            String grCd = trimOrNull(dto.getGrCd());
            String sebuCd = trimOrNull(dto.getSebuCd());
            if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(grCd) || !StringUtils.hasText(sebuCd)) {
                throw new IllegalArgumentException("회사, 대분류코드, 세부코드는 필수입니다.");
            }
            grCd = grCd.toUpperCase();
            sebuCd = sebuCd.toUpperCase();

            String origC = trimOrNull(dto.getOrigCorpGr());
            String origG = trimOrNull(dto.getOrigGrCd());
            String origS = trimOrNull(dto.getOrigSebuCd());
            if (!isNew && StringUtils.hasText(origC) && StringUtils.hasText(origG) && StringUtils.hasText(origS)
                    && (!origC.equals(corpGr) || !origG.equalsIgnoreCase(grCd) || !origS.equalsIgnoreCase(sebuCd))) {
                Szx1gr oldEntity = em.find(Szx1gr.class, new Szx1grId(origC, origG, origS));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx1grId pk = new Szx1grId(corpGr, grCd, sebuCd);
            Szx1gr entity = em.find(Szx1gr.class, pk);
            if (entity == null) {
                entity = new Szx1gr();
                entity.setCorpGr(corpGr);
                entity.setGrCd(grCd);
                entity.setSebuCd(sebuCd);
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                entity.setSebuNum(dto.getSebuNum());
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                entity.setSebuNum(dto.getSebuNum());
            }
            count++;
        }
        return count;
    }

    private int saveT2Masters(List<Ja990aT2MasterDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja990aT2MasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String targetGrCd = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                if (StringUtils.hasText(targetGrCd)) {
                    Szx0gr existing = em.find(Szx0gr.class, new Szx0grId(targetGrCd.trim(), "."));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990aT2MasterDto dto : rows) {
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
                throw new IllegalArgumentException("대분류 코드(**)는 필수입니다.");
            }
            grCd = grCd.toUpperCase();

            String origGrCd = trimOrNull(dto.getOrigGrCd());
            if (!isNew && StringUtils.hasText(origGrCd) && !origGrCd.equalsIgnoreCase(grCd)) {
                Szx0gr oldEntity = em.find(Szx0gr.class, new Szx0grId(origGrCd, "."));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx0grId pk = new Szx0grId(grCd, ".");
            Szx0gr entity = em.find(Szx0gr.class, pk);
            if (entity == null) {
                entity = new Szx0gr();
                entity.setGrCd(grCd);
                entity.setSebuCd(".");
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                entity.setSebuNum(dto.getSebuNum());
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                entity.setSebuNum(dto.getSebuNum());
            }
            count++;
        }
        return count;
    }

    private int saveT2Details(List<Ja990aT2DetailDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja990aT2DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String g = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                String s = firstNonBlank(dto.getOrigSebuCd(), dto.getSebuCd());
                if (StringUtils.hasText(g) && StringUtils.hasText(s)) {
                    Szx0gr existing = em.find(Szx0gr.class, new Szx0grId(g.trim(), s.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990aT2DetailDto dto : rows) {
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
                throw new IllegalArgumentException("대분류코드, 세부코드는 필수입니다.");
            }
            grCd = grCd.toUpperCase();
            sebuCd = sebuCd.toUpperCase();

            String origG = trimOrNull(dto.getOrigGrCd());
            String origS = trimOrNull(dto.getOrigSebuCd());
            if (!isNew && StringUtils.hasText(origG) && StringUtils.hasText(origS)
                    && (!origG.equalsIgnoreCase(grCd) || !origS.equalsIgnoreCase(sebuCd))) {
                Szx0gr oldEntity = em.find(Szx0gr.class, new Szx0grId(origG, origS));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx0grId pk = new Szx0grId(grCd, sebuCd);
            Szx0gr entity = em.find(Szx0gr.class, pk);
            if (entity == null) {
                entity = new Szx0gr();
                entity.setGrCd(grCd);
                entity.setSebuCd(sebuCd);
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                entity.setSebuNum(dto.getSebuNum());
                em.persist(entity);
            } else {
                entity.setSebuCdNm(trimToNull(dto.getSebuCdNm()));
                entity.setSebuCdEfnm(trimToNull(dto.getSebuCdEfnm()));
                entity.setSebuCdEnm(trimToNull(dto.getSebuCdEnm()));
                entity.setSebuNum(dto.getSebuNum());
            }
            count++;
        }
        return count;
    }

    private int saveT3Rows(List<Ja990aT3Dto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja990aT3Dto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String targetUpjCd = firstNonBlank(dto.getOrigUpjCd(), dto.getUpjCd());
                if (StringUtils.hasText(targetUpjCd)) {
                    Szx0uj existing = em.find(Szx0uj.class, targetUpjCd.trim());
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990aT3Dto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String upjCd = trimOrNull(dto.getUpjCd());
            if (!StringUtils.hasText(upjCd)) {
                throw new IllegalArgumentException("업종코드는 필수입니다.");
            }
            upjCd = upjCd.toUpperCase();

            String origUpjCd = trimOrNull(dto.getOrigUpjCd());
            if (!isNew && StringUtils.hasText(origUpjCd) && !origUpjCd.equalsIgnoreCase(upjCd)) {
                Szx0uj oldEntity = em.find(Szx0uj.class, origUpjCd);
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            Szx0uj entity = em.find(Szx0uj.class, upjCd);
            if (entity == null) {
                entity = new Szx0uj();
                entity.setUpjCd(upjCd);
                entity.setUpjFnm(trimToNull(dto.getUpjFnm()));
                entity.setUpjNm(trimToNull(dto.getUpjNm()));
                entity.setLgUpjCd(trimToNull(dto.getLgUpjCd()));
                entity.setUpjGb(StringUtils.hasText(dto.getUpjGb()) ? dto.getUpjGb().trim() : "1");
                em.persist(entity);
            } else {
                entity.setUpjFnm(trimToNull(dto.getUpjFnm()));
                entity.setUpjNm(trimToNull(dto.getUpjNm()));
                entity.setLgUpjCd(trimToNull(dto.getLgUpjCd()));
                entity.setUpjGb(trimToNull(dto.getUpjGb()));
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
