package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Ja040dDto;
import com.kfp.aams.domain.differentialprofit.mapper.Ja040dMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA040D 손익차등 가격대장 출력 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Ja040dService {

    private final Ja040dMapper mapper;

    public String getInitialYmd(String corpGr, String workDate) {
        String maxYmd = mapper.selectDefaultYmd(corpGr, workDate);
        return (maxYmd != null && !maxYmd.isBlank()) ? maxYmd : workDate;
    }

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<Ja040dDto> getFundList(String corpGr, String ymd) {
        return mapper.selectFundList(corpGr, "%", ymd);
    }
}
