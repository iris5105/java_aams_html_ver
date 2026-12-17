package com.kfp.aams.domain.foreignassetmanagement.service;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036kLoadDto;
import com.kfp.aams.domain.foreignassetmanagement.mapper.Ja036kMapper;
import com.kfp.aams.domain.foreignassetmanagement.repository.Syt0mgLoadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Ja036kService {
    private final Ja036kMapper mapper;
    private final Syt0mgLoadRepository syt0mgLoadRepository;

    @Transactional(readOnly = true)
    public List<Ja036kLoadDto> getList(String mode, String corpGr, LocalDate ymd) {
        return switch (mode) {
            case "status" -> mapper.selectStatusList(corpGr, ymd);
            case "trade" -> syt0mgLoadRepository.findByCorpGrAndTrYmdOrderByTrSeqAsc(corpGr, ymd).stream()
                    .map(e -> {
                        Ja036kLoadDto dto = new Ja036kLoadDto();
                        dto.setCorpGr(e.getCorpGr());
                        dto.setLoadYmd(e.getTrYmd());
                        dto.setTrSeq(e.getTrSeq());
                        dto.setFundCd(e.getFundCd());
                        dto.setJmCd(e.getJmCd());
                        dto.setJmNm(e.getJmNm());
                        dto.setCurrency(e.getCurrency());
                        dto.setStockNm(e.getStockNm());
                        dto.setTrNm(e.getTrNm());
                        dto.setMemeYmd(e.getMemeYmd());
                        dto.setGyulYmd(e.getGyulYmd());
                        dto.setTrJusu(e.getTrJusu());
                        dto.setTrDanga(e.getTrDanga());
                        dto.setTrSusu(e.getTrSusu());
                        dto.setTrTax(e.getTrTax());
                        dto.setTrAek(e.getTrAek());
                        dto.setMemeGijunRt(e.getMemeGijunRt());
                        dto.setGyulGijunRt(e.getGyulGijunRt());
                        dto.setLoadDt(e.getLoadDt());
                        dto.setLoadOk("1");
                        return dto;
                    })
                    .toList();
            case "balance" -> mapper.selectBalanceList(corpGr, ymd);
            default -> throw new IllegalArgumentException("지원하지 않는 조회 구분입니다.");
        };
    }
}
