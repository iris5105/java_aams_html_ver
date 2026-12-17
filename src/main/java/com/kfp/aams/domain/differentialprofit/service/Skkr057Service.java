package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Skkr057Dto;
import com.kfp.aams.domain.differentialprofit.mapper.Skkr057Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_SKKR057 손익차등 계산계정 점검 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Skkr057Service {

    private final Skkr057Mapper mapper;

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<Skkr057Dto> getList(String corpGr, String ymd) {
        return mapper.selectList(corpGr, ymd);
    }
}
