package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.SonikFlowDto;
import com.kfp.aams.domain.differentialprofit.mapper.SonikFlowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_SONIK_FLOW 손익차등 수익배분 상세현황 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SonikFlowService {

    private final SonikFlowMapper mapper;

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<SonikFlowDto> getFundList(String corpGr, String ymd) {
        return mapper.selectFundList(corpGr, ymd);
    }
}
