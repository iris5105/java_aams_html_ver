package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja050eDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja050eMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 기준가격 명세표 (w_ja050e) Service
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Ja050eService {

    private final Ja050eMapper ja050eMapper;

    public List<Ja050eDto> getList(String corpGr, String ymd) {
        String cleanYmd = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        List<Ja050eDto> list = ja050eMapper.selectList(corpGr, cleanYmd);
        List<Ja050eDto> result = new ArrayList<>(list != null ? list : List.of());

        // w_ja050e.srw dw_list::retrieveend - '%' 전체 행 추가
        Ja050eDto allRow = new Ja050eDto();
        allRow.setMgCd("%");
        allRow.setTrCoNm("전체");
        result.add(allRow);

        return result;
    }

    public boolean isOpenYmd(String ymd) {
        String cleanYmd = ymd != null ? ymd.replaceAll("[^0-9]", "") : "";
        if (cleanYmd.length() != 8) {
            return false;
        }
        String openYmd = ja050eMapper.checkOpenYmd(cleanYmd);
        return cleanYmd.equals(openYmd);
    }
}
