package com.kfp.aams.domain.codemanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * W_JA030G (유동자산 종목정보 관리) 마스터 DTO (d_ja030g1.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja030gMasterDto {

    private String corpGr;
    private String jmCd;
    private String hjNm;
    private String cashCd;
    private BigDecimal aekm;
    private BigDecimal chuiAek;
    private BigDecimal trAek;
    private BigDecimal sanghwAek;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate balhYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate meibYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate sanghwYmd;

    private String bojngGb;
    private String sunhuGb;
    private String sunhuTaxGb;
    private String giupGyumo;
    private BigDecimal yyIjaHoicha;
    private BigDecimal ijaYySu;
    private BigDecimal totIjaGugan;
    private String jachCd;
    private String meibMkGb;
    private BigDecimal meibSuikRt;
    private BigDecimal pyomIyul;
    private BigDecimal nowIjaHoicha;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate bfIjaYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate afIjaYmd;

    private String trCoCd;
    private String offerCoCd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate budoYmd;

    private String cdJigubGb;
    private String taxOfferGb;
    private String daeyeoGb;
    private String brokerCd;
    private BigDecimal susuGa;
    private BigDecimal sungCost;
    private String bojngCd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate opYmd;

    private String ksdJmCd;
    private BigDecimal seqNo;
    private String taxGb;
    private BigDecimal susu09900;
    private BigDecimal pyomIyulPer;
    private BigDecimal meibSuikRtPer;

    // CUD 상태 필드
    @JsonProperty("isNew")
    private Boolean isNew;

    @JsonProperty("isUpdated")
    private Boolean isUpdated;

    @JsonProperty("isDeleted")
    private Boolean isDeleted;

    private String rowStatus;
}
