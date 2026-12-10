package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Ja990eT3Dto {

    private String gwamokGg;
    private String ggNm;
    private String grCd;
    private String cpos;
    private String xxGrCd;
    private String jasanDesc;

    private String origGwamokGg;
    private String origGrCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
