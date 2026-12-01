package com.kfp.aams.domain.foreignassetmanagement.service;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036aDto;
import com.kfp.aams.domain.foreignassetmanagement.mapper.Ja036aMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA036A 외화세금/환급 조회 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja036aService {

    private final Ja036aMapper mapper;

    @Transactional(readOnly = true)
    public List<Ja036aDto> getList(String corpGr, String fymd, String tymd) {
        return mapper.selectList(corpGr, fymd, tymd);
    }
}
