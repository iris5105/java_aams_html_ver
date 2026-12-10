package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Ja990mDetailDto {

    private String corpGr;
    private String trCoCd;
    private BigDecimal fromGuganAek;
    private BigDecimal toGuganAek;
    private BigDecimal susuBaseAek;
    private BigDecimal susuRt;
    private BigDecimal csusuRt;

    private BigDecimal origFromGuganAek;
    private BigDecimal origToGuganAek;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
