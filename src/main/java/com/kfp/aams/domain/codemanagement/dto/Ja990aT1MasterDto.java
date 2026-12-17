package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Ja990aT1MasterDto {

    private String corpGr;
    private String grCd;
    private String sebuCdNm;
    private String sebuCd;
    private String sebuCdEfnm;
    private String sebuCdEnm;

    private String origGrCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
