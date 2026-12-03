package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.util.List;

/**
 * W_SZZE370 저장 요청 DTO
 */
@Data
public class Szze370SaveRequestDto {
    private String corpGr;
    private String trYmd;
    private String workGb;
    private String fundCd;
    private String upmuGb;
    private String trCd;
    private Long seqNo;
    private List<Szze370Dto> rows;
}
