package com.kfp.aams.domain.ledgerinquiry.service;

import com.kfp.aams.domain.ledgerinquiry.dto.Ja015dDto;
import com.kfp.aams.domain.ledgerinquiry.mapper.Ja015dMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

/**
 * W_JA015D 자산명세표 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Ja015dService {

    private static final Charset EUC_KR = Charset.forName("EUC-KR");

    private final Ja015dMapper mapper;

    public List<Ja015dDto> getFundList(String corpGr, String mgCd, String ymd) {
        String resolvedMgCd = (mgCd != null && !mgCd.isBlank()) ? mgCd.trim() : "%";
        return mapper.selectFundList(corpGr, resolvedMgCd, ymd);
    }

    @Transactional
    public Map<String, Object> exportText(String corpGr, String ymd) {
        String ymd8 = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        if (ymd8.length() != 8) {
            throw new IllegalArgumentException("기준일자를 확인해주세요.");
        }
        String ymdDot = ymd8.substring(0, 4) + "." + ymd8.substring(4, 6) + "." + ymd8.substring(6, 8);
        List<Map<String, Object>> rows = mapper.selectUzm0uiExportList(corpGr, ymdDot);
        if (rows == null || rows.isEmpty()) {
            return Map.of("success", false, "message", "정보계 생성 후 작업하십시오.");
        }

        StringBuilder sb = new StringBuilder();
        for (Map<String, Object> row : rows) {
            sb.append(val(row.get("ymd"))).append(',')
              .append(val(row.get("fund_cd"))).append(',')
              .append(val(row.get("fund_nm"))).append(',')
              .append(val(row.get("jm_cd"))).append(',')
              .append(val(row.get("jm_nm"))).append(',')
              .append(val(row.get("aekm"))).append(',')
              .append(val(row.get("siga_aek"))).append(',')
              .append(val(row.get("sise"))).append("\r\n");
        }

        String fileName = "0" + corpGr + "_0703_" + ymd8 + ".txt";
        try {
            Path dir = Paths.get("c:", "up", ymd8);
            Files.createDirectories(dir);
            Files.writeString(dir.resolve(fileName), sb.toString(), EUC_KR);
        } catch (IOException e) {
            log.warn("Failed to write text file {}: {}", fileName, e.getMessage());
        }

        return Map.of(
                "success", true,
                "message", fileName + " 생성이 완료되었습니다. (" + rows.size() + "건)",
                "fileName", fileName,
                "count", rows.size()
        );
    }

    private String val(Object obj) {
        return obj != null ? String.valueOf(obj) : "";
    }
}
