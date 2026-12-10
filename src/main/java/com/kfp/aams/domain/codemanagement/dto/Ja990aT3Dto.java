package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Ja990aT3Dto {

    private String upjCd;
    private String upjFnm;
    private String upjNm;
    private String lgUpjCd;
    private String upjGb;

    private String origUpjCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
