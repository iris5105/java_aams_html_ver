package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Ja990eT1MasterDto {

    private String gwamok;
    private String gwamokFnm;
    private String gwamokNm;
    private String gwamokEnm;
    private String gwamokGb;
    private String taxGb;
    private String inpGb;
    private String krwFormat;
    private String numFormat;
    private String gwamokGg;
    private String jasan;

    private String origGwamok;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
