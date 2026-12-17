package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

/**
 * W_SONIK_FLOW 손익차등 수익배분 상세현황 좌측 운용펀드 목록 DTO (d_sonik_flow.srd 1:1 매핑)
 */
@Data
public class SonikFlowDto {

    private String fundCd;
    private String fundNm;
    private Long fundColor;
}
