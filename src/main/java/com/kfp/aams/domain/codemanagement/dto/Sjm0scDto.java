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
 * W_SJM0SC (상장(타사)집합투자증권 종목관리) DTO (d_sjm0sc.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sjm0scDto {

    private String corpGr;
    private String tasaJmCd;
    private String fundNm;
    private String typeGb;
    private String distCalc;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate seoljYmd;

    private BigDecimal sintakGigan;
    private BigDecimal transUnit;
    private BigDecimal fstGijunGa;
    private String tasaCd;
    private String xxTasaCd;
    private BigDecimal seqNo;
    private String tasaFundCd;
    private String haejiGb;
    private String navTargetYn;
    private Integer pVisible;

    public String getSebuCdNm() {
        return this.xxTasaCd;
    }

    public void setSebuCdNm(String sebuCdNm) {
        this.xxTasaCd = sebuCdNm;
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
