package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA035E 해외주식 권리(증자/분할/기타) 등록 DTO (d_ja035e.srd / d_ja035e_g92.srd 매핑)
 */
@Data
public class Ja035eDto {

    private String corpGr;
    private String trYmd;
    private String trCd;
    private Long trSeq;
    private String fundCd;
    private String trustee;
    private String yjCd;
    private String currency;
    private String hwakjYmd;
    private BigDecimal hwakjJusu;
    private BigDecimal hwakjPer;
    private BigDecimal jusu;
    private BigDecimal aek;
    private BigDecimal taxAek;
    private BigDecimal wonAek;
    private BigDecimal wonTaxAek;
    private BigDecimal taxPer;
    private BigDecimal gyuljeAek;
    private BigDecimal wonGyuljeAek;
    private String pyungaJoin;
    private BigDecimal orgWonAek;
    private BigDecimal orgWonTaxAek;
    private String xxFundCd;
    private String fundNm;
    private String xxYjCd;
    private Integer pVisible;
    private Integer recordColor;
    private Long bsType;
    private String orgPyungaJoin;
    private String ygRowid;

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
