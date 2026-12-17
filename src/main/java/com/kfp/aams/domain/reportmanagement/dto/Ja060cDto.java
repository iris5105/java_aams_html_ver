package com.kfp.aams.domain.reportmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA060C 분기 운용보고서 계좌 목록 DTO (d_ja060c1.srd -> SICS_FUND)
 */
@Data
public class Ja060cDto {

    private String corpGr;
    private String fundCd;
    private String xxFundCd;
    private String ymd;
    private String mgCd;
    private String gymd;
    private String bymd;
    private String seoljYmd;

    private BigDecimal suikRt;
    private BigDecimal suik3rt;
    private BigDecimal suik6rt;
    private BigDecimal suik9rt;
    private BigDecimal suik12rt;

    private BigDecimal bm3rt;
    private BigDecimal bm6rt;
    private BigDecimal bm9rt;
    private BigDecimal bm12rt;

    private BigDecimal bungiStockMaesu;
    private BigDecimal bungiStockMaedo;
    private BigDecimal bungiStockTurnoverRt;
    private BigDecimal stockMmAek;
    private BigDecimal stockTurnoverRt;

    private BigDecimal bungiTsusu;
    private BigDecimal bungiSbosu;
    private BigDecimal bungiStockSusu;
    private BigDecimal bungiStockTax;
    private BigDecimal bungiStockFee;

    private BigDecimal tsusu;
    private BigDecimal sbosu;
    private BigDecimal susu;
    private BigDecimal tax;
    private BigDecimal fee;

    private BigDecimal wonbonAek;
    private BigDecimal sunJasanAek;
    private String sabun;

    private String b1m;
    private String b3m;
    private String b6m;
    private String b9m;
    private String b1y;
    private String jasanGijunYmd;
    private String reSeoljYmd;

    private String sendType;
    private String eMail;
    private String mailCc;
    private String repGb;
    private String mailQ;
    private String seriesGb;
    private String bigoBungi;
    private String bigoGi;
    private String chk;
    private String sendStatus;

    @JsonProperty("isNew")
    private boolean isNew;

    @JsonProperty("isUpdated")
    private boolean isUpdated;

    @JsonProperty("isDeleted")
    private boolean isDeleted;

    private String rowStatus;

    public String getFundNm() {
        return this.xxFundCd;
    }

    public void setFundNm(String fundNm) {
        this.xxFundCd = fundNm;
    }
}
