package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Uznr041Dto;
import com.kfp.aams.domain.differentialprofit.mapper.Uznr041Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_UZNR041 가격대장 출력 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Uznr041Service {

    private final Uznr041Mapper mapper;

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<Uznr041Dto> getFundList(String corpGr, String ymd) {
        return mapper.selectFundList(corpGr, ymd);
    }
}
