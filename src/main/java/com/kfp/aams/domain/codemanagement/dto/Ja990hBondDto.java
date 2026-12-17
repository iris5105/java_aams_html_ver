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
 * W_JA990H 채권종목 마스터 DTO (d_ja990h_t1a.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja990hBondDto {

    private String corpGr;
    private String jmCd;
    private String cjFnm;
    private String cjNm;
    private String cjEnm;
    private String bondAttr;
    private String bondCd;
    private String balhSeq;
    private BigDecimal balhAek;
    private BigDecimal balhGa;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate balhYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate medoYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate sanghwYmd;

    private String bunhalGb;
    private String ydongGb;
    private String sangjGb;
    private String sunhuGb;
    private String halinGb;
    private String ijaJigubGb;
    private BigDecimal ijaYySu;
    private BigDecimal yyIjaHoisu;
    private BigDecimal totIjaHoicha;
    private BigDecimal pyomIyul;
    private BigDecimal halinIyul;
    private BigDecimal mangiIyul;
    private BigDecimal mangiSanghwPer;
    private BigDecimal nowGuganNo;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate sunmeIjaYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate bfIjaYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate afIjaYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate budoYmd;

    private String bojngCd;
    private String jachCd;
    private String balhCo;
    private BigDecimal haljIyul;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate jmCreDt;

    private String asCjCd;
    private String mojibGb;
    private String sunTaxNapbuGb;
    private String holiIjaSu;

    private BigDecimal comPyomIyul;
    private BigDecimal comHalinIyul;
    private BigDecimal comHaljIyul;
    private BigDecimal comMangiIyul;

    private String xxBojngCd;
    private String xxBalhCo;
    private String sigaYn;

    private String sanghwIjaGb1;
    private String sanghwIjaGb2;
    private BigDecimal sanghwIjaIyul;
    private String sanghwAekmGb1;
    private String sanghwAekmGb2;
    private BigDecimal sanghwAekmIyul;
    private BigDecimal comSanghwIjaIyul;
    private BigDecimal comSanghwAekmIyul;
    private BigDecimal textColor;
    private Integer pVisible;

    public String getBalhNm() {
        return this.xxBalhCo;
    }

    public void setBalhNm(String balhNm) {
        this.xxBalhCo = balhNm;
    }

    // CUD 상태 필드
    @JsonProperty("isNew")
    private Boolean isNew;

    @JsonProperty("isUpdated")
    private Boolean isUpdated;

    @JsonProperty("isDeleted")
    private Boolean isDeleted;

    private String rowStatus;
}
