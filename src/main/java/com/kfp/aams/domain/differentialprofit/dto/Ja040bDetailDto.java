package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA040B 하단 상세 그리드 DTO (d_ja040b2.srd -> aams.tjt0aa + aams.szm0fd)
 */
@Data
public class Ja040bDetailDto {
    private String corpGr;
    private String mcCode;
    private String jmCd;
    private BigDecimal jmSeq;
    private String fundCd;
    private String origFundCd;
    private String xxFundCd;
    private String fundNm;
    private String xxFundEnm;
    private String ymd;
    private String origYmd;
    private BigDecimal fundPer;
    private BigDecimal b0306;
    private BigDecimal b0307;
    private BigDecimal ccosts;
    private BigDecimal b0308;
    private BigDecimal b0311;
    private String pVisible;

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
