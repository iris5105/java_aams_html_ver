package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.*;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja050Mapper;
import com.kfp.aams.domain.usportfoliomodel.repository.Szx3ckRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * W_JA050 자가진단 및 결과조회 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Ja050Service {

    private final Ja050Mapper mapper;
    private final Szx3ckRepository szx3ckRepository;

    public List<Ja050MasterDto> getMasterList(String ymd) {
        List<Ja050MasterDto> result = new ArrayList<>();
        List<Ja050MasterDto> mainRows = mapper.selectMasterList(ymd);
        if (mainRows != null) result.addAll(mainRows);

        List<Ja050MasterDto> completed = mapper.selectCompletedCorps(ymd);
        if (completed != null) result.addAll(completed);

        List<Ja050MasterDto> pending = mapper.selectPendingCorps(ymd);
        if (pending != null) result.addAll(pending);

        result.sort(Comparator
                .comparing((Ja050MasterDto d) -> d.getCorpGr() != null ? d.getCorpGr() : "")
                .thenComparing(d -> d.getFundCd() != null ? d.getFundCd() : ""));
        return result;
    }

    public List<Map<String, Object>> getErrList(String corpGr) {
        return szx3ckRepository.findDistinctErrRows(corpGr).stream()
                .map(cols -> {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("corpGr", cols[0]);
                    row.put("errMsg", cols[1]);
                    row.put("color", cols[2]);
                    return row;
                })
                .toList();
    }

    public List<Map<String, Object>> getGwamokList(String corpGr) {
        return mapper.selectGwamokList(corpGr);
    }

    public List<Ja050DetailDto> getDetailList(String corpGr, String fundCd) {
        if (fundCd == null || fundCd.isBlank()) {
            return List.of();
        }
        return mapper.selectDetailList(corpGr, fundCd);
    }

    public List<Ja050DetailSubDto> getDetailSubList(String corpGr, String fundCd, String gwamok) {
        if (fundCd == null || fundCd.isBlank() || gwamok == null || gwamok.isBlank()) {
            return List.of();
        }
        return mapper.selectDetailSubList(corpGr, fundCd, gwamok);
    }

    public List<Ja050SummaryDto> getSummaryList(String ymd) {
        return mapper.selectSummaryList(ymd);
    }

    public List<Ja050PopupLedgerDto> getPopupLedgerList(String corpGr, String fallbackYmd, String fundCd, String gwamok) {
        String hyunYmd = mapper.selectCorpHyunYmd(corpGr);
        String targetYmd = (hyunYmd != null && !hyunYmd.isBlank()) ? hyunYmd : fallbackYmd;
        return mapper.selectPopupLedgerList(corpGr, targetYmd, fundCd, gwamok);
    }

    @Transactional
    public List<Ja050PopupJournalDto> getPopupJournalList(String corpGr, String ymd, String fundCd, String gwamok,
                                                          boolean manualOnly, String userId) {
        String ymd8 = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        String ymdDot = ymd8.length() == 8
                ? ymd8.substring(0, 4) + "." + ymd8.substring(4, 6) + "." + ymd8.substring(6, 8)
                : ymd;
        String rtKey = corpGr + (userId != null ? userId : "USR") + LocalTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));

        Map<String, Object> spParams = new HashMap<>();
        spParams.put("corpGr", corpGr);
        spParams.put("rtKey", rtKey);
        spParams.put("ymdDot", ymdDot);
        spParams.put("fundCd", fundCd);
        spParams.put("procStep", manualOnly ? "9" : "999");
        mapper.callSrAcPopup(spParams);

        return mapper.selectPopupJournalList(rtKey, gwamok);
    }

    @Transactional
    public Map<String, Object> diagnose(String userCorpGr, String ymd, boolean adjustYn) {
        String ymd8 = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        String ymdDot = ymd8.length() == 8
                ? ymd8.substring(0, 4) + "." + ymd8.substring(4, 6) + "." + ymd8.substring(6, 8)
                : ymd;

        List<Map<String, Object>> targets = mapper.selectDiagnoseTargets(ymd);
        List<String> errorCorps = new ArrayList<>();

        for (Map<String, Object> t : targets) {
            String targetCorpGr = String.valueOf(t.get("corpGr"));
            String targetCorpNm = String.valueOf(t.getOrDefault("companyName", targetCorpGr));

            Map<String, Object> spParams = new HashMap<>();
            spParams.put("corpGr", targetCorpGr);
            spParams.put("ymdDot", ymdDot);
            spParams.put("adjustYn", (targetCorpGr.equals(userCorpGr) && adjustYn) ? "1" : "0");
            spParams.put("retMsg", null);
            mapper.callSrJa050(spParams);

            String retMsg = spParams.get("retMsg") != null ? String.valueOf(spParams.get("retMsg")).trim() : "N";
            if (!"Y".equalsIgnoreCase(retMsg)) {
                return Map.of("success", false, "message", retMsg);
            }
            if (szx3ckRepository.countByCorpGr(targetCorpGr) > 0) {
                errorCorps.add(targetCorpNm);
            }
        }

        String msg = errorCorps.isEmpty()
                ? "자가진단 처리가 완료되었습니다."
                : String.join(", ", errorCorps) + " 자가진단 결과를 확인하십시오.";
        return Map.of("success", true, "message", msg, "errorCorps", errorCorps);
    }
}
