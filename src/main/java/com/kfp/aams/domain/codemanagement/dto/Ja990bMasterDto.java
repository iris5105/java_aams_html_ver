package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Ja990bMasterDto {

    private String corpGr;
    private String ksdCd;        // t1.TR_CO_CD
    private String xxKsdCd;      // t1.TR_CO_NM
    private String trGb;
    private String fssTrCoCd;
    private String xxFssTrCoCd;  // t2.SEBU_CD_NM
    private String compCd;
    private String xxCompCd;     // t3.BALH_NM
    private String bankCd;
    private String xxBankCd;     // t4.SEBU_CD_NM
    private String used;
    private String cutGb;
    private String map;
    private BigDecimal divPrePer;
    private BigDecimal divBasicPer;
    private BigDecimal divSuccessPer;
    private String bigo;
    private String ksdRef;

    private String origCorpGr;
    private String origKsdCd;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
