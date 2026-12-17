package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA035G 해외주식 권리(무상/유상/분할 등) 상장등록 DTO (d_ja035g.srd 1:1 매핑)
 */
@Data
public class Ja035gDto {

    private BigDecimal jusu;
    private BigDecimal gyuljeAek;
    private BigDecimal wonGyuljeAek;
    private String churiYmd;
    private String gyuljeJmCd;
    private BigDecimal churiJusu;
    private BigDecimal aek;
    private BigDecimal taxAek;
    private BigDecimal wonAek;
    private BigDecimal wonTaxAek;
    private BigDecimal grossUpAek;
    private String trYmd;
    private String trCd;
    private String fundCd;
    private String szm0iaFundNm;
    private String jmCd;
    private String sym0yaJmNm;
    private String trustee;
    private String currency;
    private String hwakjYmd;
    private String corpGr;
    private String ymd;
    private String pyungaJoin;
    private Integer chk;
    private String fundCurrency;
    private BigDecimal syt0ygPyungaFcurGyuljeAek;
    private BigDecimal syt0ygPyungaFcurHwanCha;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
