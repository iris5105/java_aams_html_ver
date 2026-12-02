package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA040A 하단 좌측 상세 그리드 DTO (d_ja040a2.srd -> aams.sjt0sm_mc)
 */
@Data
public class Ja040aDetailDto {
    private String corpGr;
    private String mcCode;
    private String jekyoYmd;
    private String origJekyoYmd;
    private BigDecimal basePer;
    private BigDecimal alphaPer;
    private String currency;
    private BigDecimal jekyoAek;
    private BigDecimal abcpAek;
    private BigDecimal addAek;
    private BigDecimal basePer2;
    private BigDecimal handoPer1;
    private BigDecimal handoPer2;
    private Integer pVisible;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
