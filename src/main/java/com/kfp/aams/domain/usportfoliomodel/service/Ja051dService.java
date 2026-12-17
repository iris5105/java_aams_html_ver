package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051dDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja051dMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 자료교환용 테이블 SELECT 문 관리 (w_ja051d) Service
 */
@Service
@RequiredArgsConstructor
public class Ja051dService {

    private final Ja051dMapper ja051dMapper;

    @Transactional(readOnly = true)
    public List<Ja051dDto> getList() {
        return ja051dMapper.selectList();
    }

    @Transactional
    public int save(List<Ja051dDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja051dDto row : rows) {
            if (Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051dMapper.deleteRow(row);
            }
        }

        for (Ja051dDto row : rows) {
            if (Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus())) {
                continue;
            }
            if (row.getTableNm() == null || row.getTableNm().isBlank()) {
                row.setTableNm("FII");
            }
            if (row.getTableSeq() == null) {
                throw new IllegalArgumentException("순번을 입력하세요.");
            }
            if (row.getFileCopy() == null || row.getFileCopy().isBlank()) {
                row.setFileCopy("0");
            }

            if (Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051dMapper.insertRow(row);
            } else if (Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051dMapper.updateRow(row);
            }
        }
        return count;
    }
}
