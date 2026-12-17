package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.*;
import com.kfp.aams.domain.differentialprofit.mapper.Ja040aMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA040A 손익차등 우선배당율 관리 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja040aService {

    private final Ja040aMapper mapper;

    @Transactional(readOnly = true)
    public List<Ja040aMasterDto> getMasterList(String corpGr) {
        return mapper.selectMasterList(corpGr);
    }

    @Transactional(readOnly = true)
    public List<Ja040aDetailDto> getDetailList(String corpGr, String mcCode) {
        return mapper.selectDetailList(corpGr, mcCode);
    }

    @Transactional(readOnly = true)
    public List<Ja040aPrepanDto> getPrepanList(String corpGr, String mcCode) {
        return mapper.selectPrepanList(corpGr, mcCode);
    }

    @Transactional(readOnly = true)
    public List<Ja040aAbovePopupDto> getAbovePopupList(String aboveGb) {
        return mapper.selectAbovePopupList(aboveGb);
    }

    @Transactional
    public void saveAll(Ja040aSaveRequestDto req, String corpGr) {
        if (req == null) {
            return;
        }
        saveMasterList(req.getMasterList(), corpGr);
        saveDetailList(req.getDetailList(), corpGr);
        savePrepanList(req.getPrepanList(), corpGr);
    }

    private void saveMasterList(List<Ja040aMasterDto> list, String corpGr) {
        if (list == null || list.isEmpty()) return;

        for (Ja040aMasterDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) {
                String fundCd = notBlank(item.getOrigFundCd(), item.getFundCd());
                String mcCode = notBlank(item.getOrigMcCode(), item.getMcCode());
                if (fundCd != null && mcCode != null) {
                    mapper.deleteMaster(corpGr, fundCd, mcCode);
                }
            }
        }
        for (Ja040aMasterDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) continue;
            item.setCorpGr(corpGr);
            if (isNew(item.getIsNew(), item.getRowStatus())) {
                mapper.insertMaster(item);
            } else if (isUpdated(item.getIsUpdated(), item.getRowStatus())) {
                if (item.getOrigFundCd() == null) item.setOrigFundCd(item.getFundCd());
                if (item.getOrigMcCode() == null) item.setOrigMcCode(item.getMcCode());
                mapper.updateMaster(item);
            }
        }
    }

    private void saveDetailList(List<Ja040aDetailDto> list, String corpGr) {
        if (list == null || list.isEmpty()) return;

        for (Ja040aDetailDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) {
                String jekyoYmd = notBlank(item.getOrigJekyoYmd(), item.getJekyoYmd());
                if (item.getMcCode() != null && jekyoYmd != null) {
                    mapper.deleteDetail(corpGr, item.getMcCode(), jekyoYmd);
                }
            }
        }
        for (Ja040aDetailDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) continue;
            item.setCorpGr(corpGr);
            if (isNew(item.getIsNew(), item.getRowStatus())) {
                mapper.insertDetail(item);
            } else if (isUpdated(item.getIsUpdated(), item.getRowStatus())) {
                if (item.getOrigJekyoYmd() == null) item.setOrigJekyoYmd(item.getJekyoYmd());
                mapper.updateDetail(item);
            }
        }
    }

    private void savePrepanList(List<Ja040aPrepanDto> list, String corpGr) {
        if (list == null || list.isEmpty()) return;

        for (Ja040aPrepanDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) {
                String fundCd = notBlank(item.getOrigFundCd(), item.getFundCd());
                String jekyoYmd = notBlank(item.getOrigJekyoYmd(), item.getJekyoYmd());
                if (fundCd != null && item.getMcCode() != null && jekyoYmd != null) {
                    mapper.deletePrepan(corpGr, fundCd, item.getMcCode(), jekyoYmd);
                }
            }
        }
        for (Ja040aPrepanDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) continue;
            item.setCorpGr(corpGr);
            if (isNew(item.getIsNew(), item.getRowStatus())) {
                mapper.insertPrepan(item);
            } else if (isUpdated(item.getIsUpdated(), item.getRowStatus())) {
                if (item.getOrigFundCd() == null) item.setOrigFundCd(item.getFundCd());
                if (item.getOrigJekyoYmd() == null) item.setOrigJekyoYmd(item.getJekyoYmd());
                mapper.updatePrepan(item);
            }
        }
    }

    private boolean isDeleted(Boolean isDeleted, String rowStatus) {
        return Boolean.TRUE.equals(isDeleted) || "D".equalsIgnoreCase(rowStatus);
    }

    private boolean isNew(Boolean isNew, String rowStatus) {
        return Boolean.TRUE.equals(isNew) || "C".equalsIgnoreCase(rowStatus);
    }

    private boolean isUpdated(Boolean isUpdated, String rowStatus) {
        return Boolean.TRUE.equals(isUpdated) || "U".equalsIgnoreCase(rowStatus);
    }

    private String notBlank(String primary, String fallback) {
        if (primary != null && !primary.isBlank()) return primary;
        if (fallback != null && !fallback.isBlank()) return fallback;
        return null;
    }
}
