package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja060aDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja060aMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * W_JA060A 명세서 주석/텍스트 관리 서비스 (SPT1TX)
 */
@Service
@RequiredArgsConstructor
public class Ja060aService {

    private final Ja060aMapper mapper;

    /**
     * Oracle F_BUNGI_YMD(:workDate, monthOffset) 동일 로직
     */
    public String calcBungiYmd(String workDateStr, int monthOffset) {
        LocalDate base = LocalDate.parse(workDateStr.replace(".", "-").trim());
        LocalDate shifted = base.plusMonths(monthOffset);
        LocalDate lastDayOfMonth = shifted.withDayOfMonth(shifted.lengthOfMonth());
        int m = lastDayOfMonth.getMonthValue();
        int y = lastDayOfMonth.getYear();
        LocalDate qEnd;
        if (m >= 10) qEnd = LocalDate.of(y, 12, 31);
        else if (m >= 7) qEnd = LocalDate.of(y, 9, 30);
        else if (m >= 4) qEnd = LocalDate.of(y, 6, 30);
        else qEnd = LocalDate.of(y, 3, 31);
        return qEnd.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    @Transactional(readOnly = true)
    public List<Ja060aDto> getList(String corpGr, String fymd) {
        return mapper.selectList(corpGr, fymd);
    }

    @Transactional
    public int saveAll(String corpGr, List<Ja060aDto> rows) {
        if (rows == null || rows.isEmpty()) return 0;
        int count = 0;

        // 삭제 먼저 처리 (PK 충돌 방지)
        for (Ja060aDto row : rows) {
            if (row == null) continue;
            if (row.isDeleted() || "D".equalsIgnoreCase(row.getRowStatus())) {
                if (row.isNew() || "C".equalsIgnoreCase(row.getRowStatus())) continue;
                String fsGb = nonBlank(row.getOrigFsGb(), row.getFsGb(), "F");
                String fsCd = nonBlank(row.getOrigFsCd(), row.getFsCd(), "");
                String ymd = nonBlank(row.getOrigYmd(), row.getYmd(), "");
                String textGb = nonBlank(row.getOrigTextGb(), row.getTextGb(), "");
                count += mapper.deleteRow(corpGr, fsGb, fsCd, ymd, textGb);
            }
        }

        // 신규/수정 처리
        for (Ja060aDto row : rows) {
            if (row == null) continue;
            if (row.isDeleted() || "D".equalsIgnoreCase(row.getRowStatus())) continue;

            row.setCorpGr(corpGr);
            if (row.getFsGb() == null || row.getFsGb().isBlank()) {
                row.setFsGb("F");
            }
            if (row.getFsCd() != null) {
                row.setFsCd(row.getFsCd().trim());
            }
            if (row.getTextGb() != null) {
                row.setTextGb(row.getTextGb().trim());
            }

            if (row.isNew() || "C".equalsIgnoreCase(row.getRowStatus())) {
                count += mapper.insertRow(row);
            } else if (row.isUpdated() || "U".equalsIgnoreCase(row.getRowStatus())) {
                if (row.getOrigFsGb() == null || row.getOrigFsGb().isBlank()) row.setOrigFsGb(row.getFsGb());
                if (row.getOrigFsCd() == null || row.getOrigFsCd().isBlank()) row.setOrigFsCd(row.getFsCd());
                if (row.getOrigYmd() == null || row.getOrigYmd().isBlank()) row.setOrigYmd(row.getYmd());
                if (row.getOrigTextGb() == null || row.getOrigTextGb().isBlank()) row.setOrigTextGb(row.getTextGb());
                count += mapper.updateRow(row);
            }
        }

        return count;
    }

    @Transactional(readOnly = true)
    public Ja060aDto getAttachment(String corpGr, String fsGb, String fsCd, String ymd, String textGb) {
        return mapper.selectAttachment(corpGr, fsGb, fsCd, ymd, textGb);
    }

    @Transactional
    public void uploadAttachment(String corpGr, String fsGb, String fsCd, String ymd, String textGb,
                                 String loadExp, byte[] bytes) {
        int updated = mapper.updateAttachment(corpGr, fsGb, fsCd, ymd, textGb, loadExp, bytes);
        if (updated == 0) {
            throw new IllegalStateException("저장된 행을 찾을 수 없습니다. 먼저 행을 저장한 후 파일을 첨부해주세요.");
        }
    }

    private String nonBlank(String primary, String fallback, String defaultVal) {
        if (primary != null && !primary.isBlank()) return primary.trim();
        if (fallback != null && !fallback.isBlank()) return fallback.trim();
        return defaultVal;
    }
}
