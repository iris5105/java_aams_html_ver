package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_UZNR041 가격대장 출력 좌측 펀드 목록 DTO (d_uznr041_1.srd 1:1 매핑)
 */
@Data
public class Uznr041Dto {

    private String fundCd;
    private String mcCode;
    private String fundNm;
    private String workGb;
    private String fstSeoljYmd;
    private BigDecimal gijunGa;
    private BigDecimal ggijunGa;
    private String typeGb;
    private String fundSigaGb;
    private String fundCurrency;
    private Long fundColor;
    private String bosuGb;
    private String chk;
}
