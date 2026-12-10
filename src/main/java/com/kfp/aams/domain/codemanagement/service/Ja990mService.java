package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Ja990mDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990mMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990mSaveRequestDto;
import com.kfp.aams.domain.codemanagement.entity.Ssm0ss;
import com.kfp.aams.domain.codemanagement.entity.Ssm0ssId;
import com.kfp.aams.domain.codemanagement.mapper.Ja990mMapper;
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
 * W_JA990M (선물/옵션 수수료율 등록) 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja990mService {

    private final Ja990mMapper ja990mMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Ja990mMasterDto> getMasterList(String corpGr) {
        if (!StringUtils.hasText(corpGr)) {
            return List.of();
        }
        return ja990mMapper.selectMasterList(corpGr.trim(), "S%");
    }

    @Transactional(readOnly = true)
    public List<Ja990mDetailDto> getDetailList(String corpGr, String trCoCd) {
        if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(trCoCd)) {
            return List.of();
        }
        return ja990mMapper.selectDetailList(corpGr.trim(), trCoCd.trim());
    }

    @Transactional
    public int save(Ja990mSaveRequestDto req) {
        if (req == null || !StringUtils.hasText(req.getCorpGr())) {
            throw new IllegalArgumentException("회사그룹 정보가 누락되었습니다.");
        }
        List<Ja990mDetailDto> rows = req.getDetails();
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        String defaultCorpGr = req.getCorpGr().trim();
        int count = 0;

        for (Ja990mDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String c = StringUtils.hasText(dto.getCorpGr()) ? dto.getCorpGr().trim() : defaultCorpGr;
                String t = trimOrNull(dto.getTrCoCd());
                BigDecimal f = dto.getOrigFromGuganAek() != null ? dto.getOrigFromGuganAek() : dto.getFromGuganAek();
                BigDecimal to = dto.getOrigToGuganAek() != null ? dto.getOrigToGuganAek() : dto.getToGuganAek();
                if (StringUtils.hasText(c) && StringUtils.hasText(t) && f != null && to != null) {
                    Ssm0ss existing = em.find(Ssm0ss.class, new Ssm0ssId(c, t, f, to));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990mDetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                continue;
            }
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) {
                continue;
            }

            String corpGr = StringUtils.hasText(dto.getCorpGr()) ? dto.getCorpGr().trim() : defaultCorpGr;
            String trCoCd = trimOrNull(dto.getTrCoCd());
            BigDecimal fromGa = dto.getFromGuganAek();
            BigDecimal toGa = dto.getToGuganAek();
            if (!StringUtils.hasText(corpGr) || !StringUtils.hasText(trCoCd) || fromGa == null || toGa == null) {
                throw new IllegalArgumentException("매매처, From 구간액, To 구간액은 필수입니다.");
            }
            trCoCd = trCoCd.toUpperCase();

            BigDecimal origFrom = dto.getOrigFromGuganAek();
            BigDecimal origTo = dto.getOrigToGuganAek();
            if (!isNew && origFrom != null && origTo != null
                    && (origFrom.compareTo(fromGa) != 0 || origTo.compareTo(toGa) != 0)) {
                Ssm0ss oldEntity = em.find(Ssm0ss.class, new Ssm0ssId(corpGr, trCoCd, origFrom, origTo));
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
            }

            BigDecimal susuRt = dto.getSusuRt();
            if (susuRt == null && dto.getCsusuRt() != null) {
                susuRt = dto.getCsusuRt().divide(BigDecimal.valueOf(100), 8, RoundingMode.HALF_UP);
            }

            Ssm0ssId pk = new Ssm0ssId(corpGr, trCoCd, fromGa, toGa);
            Ssm0ss entity = em.find(Ssm0ss.class, pk);
            if (entity == null) {
                entity = new Ssm0ss();
                entity.setCorpGr(corpGr);
                entity.setTrCoCd(trCoCd);
                entity.setFromGuganAek(fromGa);
                entity.setToGuganAek(toGa);
                entity.setSusuBaseAek(dto.getSusuBaseAek() != null ? dto.getSusuBaseAek() : BigDecimal.ZERO);
                entity.setSusuRt(susuRt);
                em.persist(entity);
            } else {
                entity.setSusuBaseAek(dto.getSusuBaseAek());
                entity.setSusuRt(susuRt);
            }
            count++;
        }

        em.flush();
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

    private static String trimOrNull(String val) {
        return val != null ? val.trim() : null;
    }
}
