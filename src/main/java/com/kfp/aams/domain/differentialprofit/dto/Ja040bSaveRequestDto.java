package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.util.List;

/**
 * W_JA040B 일괄 저장 요청 DTO
 */
@Data
public class Ja040bSaveRequestDto {
    private String corpGr;
    private String mcCode;
    private List<Ja040bMasterDto> masterList;
    private List<Ja040bDetailDto> detailList;
}
