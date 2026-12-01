package com.kfp.aams.domain.foreignassetmanagement.service;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036iDto;
import com.kfp.aams.domain.foreignassetmanagement.mapper.Ja036iMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA036I 외국납부세액 환급신청 서비스.
 */
@Service
@RequiredArgsConstructor
public class Ja036iService {

    private final Ja036iMapper mapper;

    @Transactional(readOnly = true)
    public List<Ja036iDto> getList(String corpGr, String ymd) {
        return mapper.selectList(corpGr, ymd);
    }
}
