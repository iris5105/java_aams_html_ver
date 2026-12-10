package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Szx0ymDetailDto {

    private String ymdGb;
    private String ymdId;
    private String idDaeCd;
    private String ssDaeCd;
    private String srsMm;
    private String callMm;
    private String putMm;

    private String origYmdGb;
    private String origYmdId;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
