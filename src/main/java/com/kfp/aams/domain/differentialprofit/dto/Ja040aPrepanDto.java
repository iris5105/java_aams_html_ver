package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA040A 하단 우측 선취판매수수료 그리드 DTO (d_ja040a3.srd -> aams.sjt0sm_mc2)
 */
@Data
public class Ja040aPrepanDto {
    private String corpGr;
    private String fundCd;
    private String origFundCd;
    private String mcCode;
    private String jekyoYmd;
    private String origJekyoYmd;
    private BigDecimal prepanSusu;
    private String xxFundCd;
    private String fundNm;
    private Integer pVisible;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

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
