package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class KsdcodeMasterDto {

    private String grCd;
    private String sebuCd;
    private String sebuCdNm;

    private String origGrCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
