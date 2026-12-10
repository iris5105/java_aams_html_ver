package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Szx0ymMasterDto {

    private String grCd;
    private String ymdGb;
    private String ymdNm;

    private String origYmdGb;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
