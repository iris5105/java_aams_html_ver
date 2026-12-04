package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051aDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja051aMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 자료교환 FTP CONFIG 관리 (w_ja051a) Service
 */
@Service
@RequiredArgsConstructor
public class Ja051aService {

    private final Ja051aMapper ja051aMapper;

    @Transactional(readOnly = true)
    public List<Ja051aDto> getList() {
        return ja051aMapper.selectList();
    }

    @Transactional
    public int save(List<Ja051aDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        // 삭제 우선 처리
        for (Ja051aDto row : rows) {
            if (Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051aMapper.deleteRow(row);
            }
        }

        // 등록 및 수정 처리
        for (Ja051aDto row : rows) {
            if (Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus())) {
                continue;
            }
            if (row.getBasenm() == null || row.getBasenm().isBlank()) {
                throw new IllegalArgumentException("BASENM을 입력하세요.");
            }
            if (row.getSrFlag() == null || row.getSrFlag().isBlank()) {
                throw new IllegalArgumentException("송수신 방향을 선택하세요.");
            }
            if (row.getPassive() == null || row.getPassive().isBlank()) {
                row.setPassive("0");
            }

            if (Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051aMapper.insertRow(row);
            } else if (Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051aMapper.updateRow(row);
            }
        }
        return count;
    }
}
