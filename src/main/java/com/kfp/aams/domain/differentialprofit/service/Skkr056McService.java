package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.domain.differentialprofit.dto.Skkr056McDto;
import com.kfp.aams.domain.differentialprofit.dto.Skkr056PopupDto;
import com.kfp.aams.domain.differentialprofit.mapper.Skkr056McMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_SKKR056_MC 손익차등 일 예상손익 계산현황 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Skkr056McService {

    private final Skkr056McMapper mapper;

    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    public List<Skkr056McDto> getList(String corpGr, String ymd) {
        return mapper.selectList(corpGr, ymd);
    }

    public List<Skkr056PopupDto> getPopupList(String corpGr, String ymd) {
        return mapper.selectPopupList(corpGr, ymd);
    }
}
