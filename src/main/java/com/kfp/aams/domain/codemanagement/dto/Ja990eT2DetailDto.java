package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Ja990eT2DetailDto {

    private String pgmId;
    private BigDecimal seqNo;
    private String gwamok;
    private String descNm;
    private BigDecimal yonsan;
    private String xxGwamok;

    private String origPgmId;
    private BigDecimal origSeqNo;
    private String origGwamok;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
