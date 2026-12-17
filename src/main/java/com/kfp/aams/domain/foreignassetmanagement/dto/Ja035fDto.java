package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA035F 해외주식 종목변경/합병/분할(종목전환) 등록 DTO (d_ja035f.srd 1:1 매핑)
 */
@Data
public class Ja035fDto {

    private String corpGr;
    private String trYmd;
    private String trCd;
    private Long trSeq;
    private String fundCd;
    private String trustee;
    private String yjCd;
    private String currency;
    private BigDecimal jusu;
    private BigDecimal aek;
    private BigDecimal taxAek;
    private BigDecimal wonAek;
    private BigDecimal wonTaxAek;
    private BigDecimal gyuljeAek;
    private BigDecimal wonGyuljeAek;
    private String pyungaJoin;
    private BigDecimal orgWonAek;
    private BigDecimal orgWonTaxAek;
    private String g53YjCd;
    private String hwakjYmd;
    private String xxFundCd;
    private String fundNm;
    private String xxYjCd;
    private String xxG53YjCd;
    private Integer pVisible;
    private Long bsType;
    private String orgPyungaJoin;
    private String endTrCd;
    private String endYmd;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

    // 양방향 명칭 프로퍼티 (Zero-Serialization-Loss)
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
