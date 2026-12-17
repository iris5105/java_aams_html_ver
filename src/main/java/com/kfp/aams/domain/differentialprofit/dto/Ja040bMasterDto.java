package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA040B 상단 마스터 그리드 DTO (d_ja040b1.srd -> aams.tjm0aa + aams.tjt0aa)
 */
@Data
public class Ja040bMasterDto {
    private String corpGr;
    private String mcCode;
    private String jmCd;
    private String origJmCd;
    private BigDecimal jmSeq;
    private BigDecimal origJmSeq;
    private String xxJmCd;
    private String jmNm;
    private String fstMeibYmd;
    private BigDecimal a0413;
    private BigDecimal b03c1;
    private BigDecimal aekm;
    private BigDecimal chuiAek;
    private String inchulYmd;
    private String medoYmd;
    private BigDecimal medoAek;
    private BigDecimal danAek;
    private BigDecimal susu;
    private String fundCd;
    private String fundEnm;
    private String ymd;
    private BigDecimal jaPer;
    private BigDecimal b0306;
    private BigDecimal b0307;
    private BigDecimal ccosts;
    private BigDecimal b0308;
    private BigDecimal b0311;
    private Integer pVisible;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

    public String getXxJmCd() {
        return xxJmCd != null ? xxJmCd : jmNm;
    }

    public void setXxJmCd(String xxJmCd) {
        this.xxJmCd = xxJmCd;
        if (this.jmNm == null) this.jmNm = xxJmCd;
    }

    public String getJmNm() {
        return jmNm != null ? jmNm : xxJmCd;
    }

    public void setJmNm(String jmNm) {
        this.jmNm = jmNm;
        if (this.xxJmCd == null) this.xxJmCd = jmNm;
    }
}
