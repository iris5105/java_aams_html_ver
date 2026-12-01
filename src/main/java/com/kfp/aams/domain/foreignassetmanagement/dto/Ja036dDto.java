package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/** W_JA036D 외화 납부세금 환급 DTO (d_ja036d.srd). */
@Data
public class Ja036dDto {
    private String corpGr;
    private String ymd;
    private String trYmd;
    private String trCd;
    private String fundCd;
    private BigDecimal trSeq;
    private String trCoCd;
    private String jmCd;
    private String trustee;
    private String currency;
    private String requestYmd;
    private BigDecimal requestAek;
    private String returnYmd;
    private BigDecimal returnAek;
    private BigDecimal gwaAek;
    private BigDecimal wonGwaAek;
    private BigDecimal taxAek;
    private BigDecimal wonTaxAek;
    private BigDecimal grossUpRt;
    private BigDecimal grossUpTax;
    private BigDecimal grossUpAek;
    private String jmNm;
    private Integer gi;
    private Integer chk;
    private String fundNm;
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
