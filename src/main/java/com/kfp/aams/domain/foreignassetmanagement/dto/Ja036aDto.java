package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA036A 외화세금/환급 조회 DTO (d_ja036a.srd 1:1 매핑)
 */
@Data
public class Ja036aDto {

    private String corpGr;
    private String ymd;
    private String trYmd;
    private String trCd;
    private String fundCd;
    private Long trSeq;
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
    private String fundNm;
    private String xxFundCd;

    public String getXxFundCd() {
        return xxFundCd != null ? xxFundCd : fundNm;
    }

    public void setXxFundCd(String xxFundCd) {
        this.xxFundCd = xxFundCd;
        if (this.fundNm == null) {
            this.fundNm = xxFundCd;
        }
    }

    public String getFundNm() {
        return fundNm != null ? fundNm : xxFundCd;
    }

    public void setFundNm(String fundNm) {
        this.fundNm = fundNm;
        if (this.xxFundCd == null) {
            this.xxFundCd = fundNm;
        }
    }
}
