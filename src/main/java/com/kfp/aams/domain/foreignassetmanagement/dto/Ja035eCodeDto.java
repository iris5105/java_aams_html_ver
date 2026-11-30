package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA035E_CODE 권리락 처리현황 팝업 DTO (d_ja035e_code.srd 1:1 매핑)
 */
@Data
public class Ja035eCodeDto {

    private String corpGr;
    private String trYmd;
    private String trCd;
    private String fundCd;
    private String fundNm;
    private String trustee;
    private String jmCd;
    private String jmNm;
    private String currency;
    private String hwakjYmd;
    private BigDecimal hwakjJusu;
    private BigDecimal hwakjPer;
    private BigDecimal jusu;
    private BigDecimal aek;
    private BigDecimal taxAek;
    private BigDecimal wonAek;
    private BigDecimal wonTaxAek;
    private String updUser;
    private String endTrCd;
    private String endYmd;
    private BigDecimal taxPer;
    private BigDecimal gyuljeAek;
    private BigDecimal wonGyuljeAek;
    private BigDecimal grossUpAek;
    private String pyungaJoin;
}
