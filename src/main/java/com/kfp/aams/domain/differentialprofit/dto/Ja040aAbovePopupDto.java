package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_POPUP_SZZE180_ABOVE 우선배당 동일분류 펀드현황 팝업 DTO (d_szze180_above.srd)
 */
@Data
public class Ja040aAbovePopupDto {
    private String corpGr;
    private String fundCd;
    private String mcCode;
    private String aboveGb;
    private String xxFundCd;
    private String fundNm;
    private String bfGyulYmd;
    private String afGyulYmd;
    private BigDecimal fundColor;
    private String fstSeoljYmd;

    public String getXxFundCd() {
        return xxFundCd != null ? xxFundCd : fundNm;
    }

    public void setXxFundCd(String xxFundCd) {
        this.xxFundCd = xxFundCd;
        if (this.fundNm == null) this.fundNm = xxFundCd;
    }

    public String getFundNm() {
        return fundNm != null ? fundNm : xxFundCd;
    }

    public void setFundNm(String fundNm) {
        this.fundNm = fundNm;
        if (this.xxFundCd == null) this.xxFundCd = fundNm;
    }
}
