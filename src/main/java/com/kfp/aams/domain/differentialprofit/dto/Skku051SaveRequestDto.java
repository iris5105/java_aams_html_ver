package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.util.List;

/**
 * W_SKKU051 손익차등 종목별 상세현황 저장 요청 DTO
 */
@Data
public class Skku051SaveRequestDto {

    private String corpGr;
    private String mcCode;
    private List<Skku051Dto> rows;
}
