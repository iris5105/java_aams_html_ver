package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA040A 상단 마스터 그리드 DTO (d_ja040a1.srd -> aams.sjm0sm_mc)
 */
@Data
public class Ja040aMasterDto {
    private String corpGr;
    private String fundCd;
    private String origFundCd;
    private String mcCode;
    private String origMcCode;
    private String aboveGb;
    private BigDecimal overPer;
    private String xxFundCd;
    private String fundNm;
    private String xxMcCode;
    private String bfGyulYmd;
    private String afGyulYmd;
    private BigDecimal iikHandoPer;
    private BigDecimal fundColor;
    private String fstSeoljYmd;
    private String aboveYn;
    private String specialNote;
    private String b0313Yn;
    private String exDate;
    private String y365;
    private BigDecimal haejiFixAek;
    private BigDecimal seoljAek;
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
