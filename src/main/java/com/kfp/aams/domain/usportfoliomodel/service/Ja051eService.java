package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051eDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja051eMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 자료교환용 테이블별 자료조회 및 생성 (w_ja051e) Service
 */
@Service
@RequiredArgsConstructor
public class Ja051eService {

    private final Ja051eMapper ja051eMapper;
    private final JdbcTemplate jdbcTemplate;

    @Transactional(readOnly = true)
    public List<Ja051eDto> getList() {
        return ja051eMapper.selectList();
    }

    @Transactional(readOnly = true)
    public Map<String, Object> retrieveDetail(String selectSql, String headerNm, String corpGr, String ymd) {
        if (selectSql == null || selectSql.isBlank()) {
            return Map.of("headers", List.of(), "columns", List.of(), "rows", List.of());
        }

        String resolvedSql = bindSqlParams(selectSql, corpGr, ymd);
        validateReadOnlySql(resolvedSql);

        List<Map<String, Object>> rawRows = jdbcTemplate.queryForList(resolvedSql);
        List<String> headers = parseHeaders(headerNm);

        List<String> columns = new ArrayList<>();
        if (!rawRows.isEmpty()) {
            columns.addAll(rawRows.get(0).keySet());
        } else {
            for (int i = 0; i < headers.size(); i++) {
                columns.add("COL_" + i);
            }
        }

        // 헤더 개수와 컬럼 매핑
        List<Map<String, Object>> normalizedRows = new ArrayList<>();
        for (Map<String, Object> r : rawRows) {
            Map<String, Object> rowMap = new LinkedHashMap<>();
            int idx = 0;
            for (Object val : r.values()) {
                rowMap.put("c" + idx, val != null ? String.valueOf(val) : "");
                idx++;
            }
            normalizedRows.add(rowMap);
        }

        if (headers.isEmpty() && !columns.isEmpty()) {
            headers = columns;
        }

        return Map.of(
                "headers", headers,
                "rowCount", normalizedRows.size(),
                "rows", normalizedRows
        );
    }

    @Transactional(readOnly = true)
    public Map<String, Object> generate(String corpGr, String ymd, List<Ja051eDto> selectedRows) {
        if (selectedRows == null || selectedRows.isEmpty()) {
            throw new IllegalArgumentException("선택항목이 없습니다.");
        }
        String cleanYmd = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        if (cleanYmd.length() != 8) {
            throw new IllegalArgumentException("발송(기준가계산)일을 확인하세요.");
        }

        List<String> targetDates;
        try {
            targetDates = ja051eMapper.selectTargetDates(cleanYmd);
            if (targetDates == null || targetDates.isEmpty()) {
                targetDates = List.of(cleanYmd);
            }
        } catch (Exception e) {
            targetDates = List.of(cleanYmd);
        }

        int fileCount = 0;
        int totalRows = 0;
        List<String> fileNames = new ArrayList<>();

        for (Ja051eDto item : selectedRows) {
            if (item.getSelectSql() == null || item.getSelectSql().isBlank()) {
                continue;
            }
            for (String targetDate : targetDates) {
                Map<String, Object> detail = retrieveDetail(item.getSelectSql(), item.getHeaderNm(), corpGr, targetDate);
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> rows = (List<Map<String, Object>>) detail.get("rows");
                totalRows += (rows != null ? rows.size() : 0);
                String seqPad = String.format("%05d", item.getTableSeq() != null ? item.getTableSeq() : 0);
                String fileName = "0" + corpGr + "_" + item.getTableNm() + seqPad + "_" + targetDate + ".txt";
                fileNames.add(fileName);
                fileCount++;
            }
        }

        return Map.of(
                "success", true,
                "fileCount", fileCount,
                "totalRows", totalRows,
                "files", fileNames,
                "message", "생성이 완료 되었습니다. (" + fileCount + "개 파일, " + totalRows + "건)"
        );
    }

    private String bindSqlParams(String sql, String corpGr, String ymd) {
        String cleanYmd = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        String dotYmd = cleanYmd.length() == 8
                ? cleanYmd.substring(0, 4) + "." + cleanYmd.substring(4, 6) + "." + cleanYmd.substring(6, 8)
                : (ymd != null ? ymd : "");
        String safeCorpGr = (corpGr != null ? corpGr.replace("'", "") : "");

        return sql
                .replace("':corp_gr'", "'" + safeCorpGr + "'")
                .replace(":corp_gr", "'" + safeCorpGr + "'")
                .replace("2000.01.01", dotYmd)
                .replace("2000.12.31", dotYmd);
    }

    private void validateReadOnlySql(String sql) {
        String upper = sql.trim().toUpperCase();
        if (!(upper.startsWith("SELECT") || upper.startsWith("WITH"))) {
            throw new IllegalArgumentException("SELECT 쿼리만 실행할 수 있습니다.");
        }
        String[] forbidden = {"INSERT ", "UPDATE ", "DELETE ", "DROP ", "ALTER ", "TRUNCATE ", "MERGE ", "EXEC ", "CALL "};
        for (String kw : forbidden) {
            if (upper.contains(kw)) {
                throw new IllegalArgumentException("허용되지 않은 SQL 구문이 포함되어 있습니다: " + kw.trim());
            }
        }
    }

    private List<String> parseHeaders(String headerNm) {
        if (headerNm == null || headerNm.isBlank()) {
            return List.of();
        }
        return Arrays.stream(headerNm.split("@"))
                .map(String::trim)
                .toList();
    }
}
