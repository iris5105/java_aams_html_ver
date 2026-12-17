package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

@Data
public class Ja990eT2MasterDto {
    private String pgmId;
    private String origPgmId;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
