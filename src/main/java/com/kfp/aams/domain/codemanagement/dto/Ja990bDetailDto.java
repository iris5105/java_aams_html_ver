package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Ja990bDetailDto {

    private String corpGr;
    private String trCoCd;
    private BigDecimal fromChgylGa;
    private BigDecimal toChgylGa;
    private BigDecimal susuSangGa;
    private BigDecimal susuRt;
    private BigDecimal csusuRt;

    private BigDecimal origFromChgylGa;
    private BigDecimal origToChgylGa;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
