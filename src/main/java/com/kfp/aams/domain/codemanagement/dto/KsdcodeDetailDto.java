package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class KsdcodeDetailDto {

    private String grCd;
    private String sebuCd;
    private String sebuCdNm;
    private String grcdF1;
    private String refBank;
    private String refSamu;

    private String origGrCd;
    private String origSebuCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
