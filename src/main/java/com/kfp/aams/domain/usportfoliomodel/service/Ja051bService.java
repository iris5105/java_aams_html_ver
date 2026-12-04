package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051bDetailDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja051bMasterDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja051bMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 자료교환 메일 CONFIG 관리 (w_ja051b) Service
 */
@Service
@RequiredArgsConstructor
public class Ja051bService {

    private final Ja051bMapper ja051bMapper;

    @Transactional(readOnly = true)
    public List<Ja051bMasterDto> getMasterList(String gr) {
        return ja051bMapper.selectMasterList(gr);
    }

    @Transactional(readOnly = true)
    public List<Ja051bDetailDto> getDetailList(String corpGr) {
        return ja051bMapper.selectDetailList(corpGr);
    }

    @Transactional
    public int saveDetail(String masterCorpGr, List<Ja051bDetailDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        int count = 0;

        for (Ja051bDetailDto row : rows) {
            if (row.getCorpGr() == null || row.getCorpGr().isBlank()) {
                row.setCorpGr(masterCorpGr);
            }
            if (Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051bMapper.deleteDetail(row);
            }
        }

        for (Ja051bDetailDto row : rows) {
            if (Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus())) {
                continue;
            }
            if (row.getCorpGr() == null || row.getCorpGr().isBlank()) {
                row.setCorpGr(masterCorpGr);
            }
            if (row.getMailGb() == null || row.getMailGb().isBlank()) {
                throw new IllegalArgumentException("메일그룹을 선택하세요.");
            }
            if (row.getMailCd() == null || row.getMailCd().isBlank()) {
                throw new IllegalArgumentException("코드를 입력하세요.");
            }
            if (row.getToAddr() == null || row.getToAddr().isBlank()) {
                throw new IllegalArgumentException("수신 이메일 주소를 입력하세요.");
            }

            if (Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051bMapper.insertDetail(row);
            } else if (Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus())) {
                count += ja051bMapper.updateDetail(row);
            }
        }
        return count;
    }
}
