package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Ja040bDetailDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bMasterDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bMedoCalcRequestDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bSaveRequestDto;
import com.kfp.aams.domain.differentialprofit.mapper.Ja040bMapper;
import com.kfp.aams.domain.differentialprofit.repository.Szm0fdRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_JA040B 손익차등 투자종목 관리 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja040bService {

    private final Ja040bMapper mapper;
    private final Szm0fdRepository szm0fdRepository;

    @Transactional(readOnly = true)
    public List<Ja040bMasterDto> getMasterList(String corpGr, String mcCode) {
        return mapper.selectMasterList(corpGr, mcCode);
    }

    @Transactional(readOnly = true)
    public List<Ja040bDetailDto> getDetailList(String corpGr, String mcCode, String jmCd, BigDecimal jmSeq, String ymd) {
        return mapper.selectDetailList(corpGr, mcCode, jmCd, jmSeq, ymd);
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getDefaultSubFunds(String corpGr, String mcCode) {
        return szm0fdRepository.findDefaultSubFunds(corpGr, mcCode).stream()
                .map(f -> {
                    Map<String, Object> row = new HashMap<>();
                    row.put("fundCd", f.getFundCd());
                    row.put("fundNm", f.getFundNm());
                    row.put("fundEnm", f.getFundEnm());
                    return row;
                })
                .toList();
    }

    @Transactional
    public void saveAll(Ja040bSaveRequestDto req, String corpGr) {
        if (req == null) return;
        String defaultMcCode = req.getMcCode();
        saveMasterList(req.getMasterList(), corpGr, defaultMcCode);
        saveDetailList(req.getDetailList(), corpGr, defaultMcCode);
    }

    @Transactional
    public Map<String, Object> calcMedoDistribution(Ja040bMedoCalcRequestDto req, String corpGr) {
        if (req.getMasterList() != null && !req.getMasterList().isEmpty()) {
            saveMasterList(req.getMasterList(), corpGr, req.getMcCode());
        }

        String ymdDigits = req.getYmd() != null ? req.getYmd().replaceAll("\\D", "") : "";
        String medoYmdDigits = req.getMedoYmd() != null ? req.getMedoYmd().replaceAll("\\D", "") : "";

        Map<String, Object> spParams = new HashMap<>();
        spParams.put("corpGr", corpGr);
        spParams.put("ymd", ymdDigits);
        spParams.put("mcCode", req.getMcCode());
        spParams.put("currency", "KRW");
        spParams.put("overPer", 999);
        spParams.put("medoYmd", medoYmdDigits);
        spParams.put("retMsg", null);

        mapper.callComJmProcedure(spParams);
        String msg = spParams.get("retMsg") != null ? String.valueOf(spParams.get("retMsg")) : "N";

        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("retMsg", msg);

        if (req.getFundCd1() != null && !req.getFundCd1().isBlank()) {
            result.put("dist1", mapper.selectTjt0aaDistribution(
                    corpGr, ymdDigits, req.getFundCd1(), req.getJmCd(), req.getMcCode(), req.getJmSeq()));
        }
        if (req.getFundCd2() != null && !req.getFundCd2().isBlank()) {
            result.put("dist2", mapper.selectTjt0aaDistribution(
                    corpGr, ymdDigits, req.getFundCd2(), req.getJmCd(), req.getMcCode(), req.getJmSeq()));
        }
        return result;
    }

    private void saveMasterList(List<Ja040bMasterDto> list, String corpGr, String defaultMcCode) {
        if (list == null || list.isEmpty()) return;

        for (Ja040bMasterDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) {
                String mcCode = notBlank(item.getMcCode(), defaultMcCode);
                String jmCd = notBlank(item.getOrigJmCd(), item.getJmCd());
                BigDecimal jmSeq = item.getOrigJmSeq() != null ? item.getOrigJmSeq() : item.getJmSeq();
                if (mcCode != null && jmCd != null && jmSeq != null) {
                    mapper.deleteMaster(corpGr, mcCode, jmCd, jmSeq);
                }
            }
        }
        for (Ja040bMasterDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) continue;
            item.setCorpGr(corpGr);
            if (item.getMcCode() == null || item.getMcCode().isBlank()) item.setMcCode(defaultMcCode);
            if (isNew(item.getIsNew(), item.getRowStatus())) {
                mapper.insertMaster(item);
            } else if (isUpdated(item.getIsUpdated(), item.getRowStatus())) {
                if (item.getOrigJmCd() == null) item.setOrigJmCd(item.getJmCd());
                if (item.getOrigJmSeq() == null) item.setOrigJmSeq(item.getJmSeq());
                mapper.updateMaster(item);
            }
        }
    }

    private void saveDetailList(List<Ja040bDetailDto> list, String corpGr, String defaultMcCode) {
        if (list == null || list.isEmpty()) return;

        for (Ja040bDetailDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) {
                String mcCode = notBlank(item.getMcCode(), defaultMcCode);
                String fundCd = notBlank(item.getOrigFundCd(), item.getFundCd());
                String ymd = notBlank(item.getOrigYmd(), item.getYmd());
                if (mcCode != null && item.getJmCd() != null && item.getJmSeq() != null && fundCd != null && ymd != null) {
                    mapper.deleteDetail(corpGr, mcCode, item.getJmCd(), item.getJmSeq(), fundCd, ymd);
                }
            }
        }
        for (Ja040bDetailDto item : list) {
            if (isDeleted(item.getIsDeleted(), item.getRowStatus())) continue;
            item.setCorpGr(corpGr);
            if (item.getMcCode() == null || item.getMcCode().isBlank()) item.setMcCode(defaultMcCode);
            if (isNew(item.getIsNew(), item.getRowStatus())) {
                mapper.insertDetail(item);
            } else if (isUpdated(item.getIsUpdated(), item.getRowStatus())) {
                if (item.getOrigFundCd() == null) item.setOrigFundCd(item.getFundCd());
                if (item.getOrigYmd() == null) item.setOrigYmd(item.getYmd());
                mapper.updateDetail(item);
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
