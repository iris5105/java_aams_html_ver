package com.kfp.aams.domain.foreignassetmanagement.service;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035gDto;
import com.kfp.aams.domain.foreignassetmanagement.mapper.Ja035gMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA035G 해외주식 권리 상장등록 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja035gService {

    private final Ja035gMapper mapper;
    private final WorkDateService workDateService;

    @Transactional(readOnly = true)
    public List<Ja035gDto> getList(String corpGr, String ymd) {
        return mapper.selectList(corpGr, ymd);
    }

    @Transactional(readOnly = true)
    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    @Transactional
    public int save(String corpGr, List<Ja035gDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        String workDate = workDateService.getWorkDateOrDefault(corpGr);
        int changed = 0;

        for (Ja035gDto row : rows) {
            if (row == null) continue;
            boolean isUpdated = Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus());
            if (!isUpdated) continue;

            row.setCorpGr(corpGr);
            changed += mapper.updateSyt0ygPyunga(row);

            if (row.getPyungaJoin() != null && !row.getPyungaJoin().isBlank()) {
                String targetYmd = (row.getChuriYmd() != null && !row.getChuriYmd().isBlank()) ? workDate : null;
                mapper.updateSyt0ygChuriYmd(corpGr, row.getPyungaJoin(), targetYmd);
            }
        }
        return changed;
    }
}
