package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Szx0waDto {

    private String nationCd;
    private String currency;
    private String nationHnm;
    private String nationEnm;
    private String currencyGb;
    private String sjx0jb;
    private String currencyNm;
    private String currencyEnm;
    private String groupNm;
    private String apiId;
    private BigDecimal unitAek;

    private String origNationCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
