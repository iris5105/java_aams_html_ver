package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Ja990aT1DetailDto {

    private String corpGr;
    private String grCd;
    private String sebuCd;
    private String sebuCdNm;
    private String sebuCdEfnm;
    private String sebuCdEnm;
    private BigDecimal sebuNum;

    private String origCorpGr;
    private String origGrCd;
    private String origSebuCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
