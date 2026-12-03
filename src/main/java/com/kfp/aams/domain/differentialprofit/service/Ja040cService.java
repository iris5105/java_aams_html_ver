package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Ja040cDto;
import com.kfp.aams.domain.differentialprofit.mapper.Ja040cMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA040C 손익차등 분개장 출력 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Ja040cService {

    private final Ja040cMapper mapper;

    public String getInitialYmd(String corpGr, String workDate) {
        String maxYmd = mapper.selectDefaultYmd(corpGr, workDate);
        return (maxYmd != null && !maxYmd.isBlank()) ? maxYmd : workDate;
    }

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<Ja040cDto> getFundList(String corpGr, String ymd) {
        return mapper.selectFundList(corpGr, "%", ymd);
    }
}
