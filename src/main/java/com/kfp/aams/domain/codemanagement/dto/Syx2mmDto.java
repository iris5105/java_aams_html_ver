package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Syx2mmDto {

    private String corpGr;
    private String trustee;
    private String trusteeNm;
    private String currency;
    private BigDecimal keepCost;
    private BigDecimal taxPer;
    private String used;
    private String fundCurrency;
    private BigDecimal keepCostMon;
    private String keepCurrency;

    private String origCorpGr;
    private String origTrustee;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
