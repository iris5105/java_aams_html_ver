package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.util.List;

/**
 * W_JA040A 일괄 저장 요청 DTO
 */
@Data
public class Ja040aSaveRequestDto {
    private String corpGr;
    private List<Ja040aMasterDto> masterList;
    private List<Ja040aDetailDto> detailList;
    private List<Ja040aPrepanDto> prepanList;
}
