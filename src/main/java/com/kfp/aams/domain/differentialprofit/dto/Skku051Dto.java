package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_SKKU051 손익차등 종목별 상세현황 DTO (d_skku051.srd 1:1 매핑)
 */
@Data
public class Skku051Dto {

    private String corpGr;
    private String mcCode;
    private String jmCd;
    private Long jmSeq;
    private String xxJmCd;
    private String jmNm;
    private String fstMeibYmd;
    private BigDecimal a0413;
    private BigDecimal b03c1;
    private BigDecimal aekm;
    private BigDecimal chuiAek;
    private BigDecimal susu;
    private String inchulYmd;
    private String medoYmd;
    private BigDecimal medoAek;
    private BigDecimal danAek;
    private String ymd;
    private Integer pVisible;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

    public String getXxJmCd() {
        return xxJmCd != null ? xxJmCd : jmNm;
    }

    public void setXxJmCd(String xxJmCd) {
        this.xxJmCd = xxJmCd;
        if (this.jmNm == null) {
            this.jmNm = xxJmCd;
        }
    }

    public String getJmNm() {
        return jmNm != null ? jmNm : xxJmCd;
    }

    public void setJmNm(String jmNm) {
        this.jmNm = jmNm;
        if (this.xxJmCd == null) {
            this.xxJmCd = jmNm;
        }
    }
}
