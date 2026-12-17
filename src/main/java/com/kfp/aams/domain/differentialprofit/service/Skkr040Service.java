package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Skkr040Dto;
import com.kfp.aams.domain.differentialprofit.mapper.Skkr040Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_SKKR040 분개장 출력 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Skkr040Service {

    private final Skkr040Mapper mapper;

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<Skkr040Dto> getFundList(String corpGr, String ymd) {
        return mapper.selectFundList(corpGr, ymd);
    }
}
