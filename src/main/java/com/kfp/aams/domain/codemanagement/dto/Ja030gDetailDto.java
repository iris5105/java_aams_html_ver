package com.kfp.aams.domain.codemanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * W_JA030G (유동자산 종목정보 관리) 이자구간 상세 DTO (d_shj0ig.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja030gDetailDto {

    private String corpGr;
    private String jmCd;
    private BigDecimal guganNo;
    private BigDecimal guganIlsu;
    private BigDecimal guganIja;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate bfIjaYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate afIjaYmd;

    private String ipUser;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime ipYmd;

    private BigDecimal otherCost;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate otherCostEndYmd;

    private BigDecimal platformFee;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate platformYmd;

    private BigDecimal fixIjaAek;
    private BigDecimal nowNo;
    private Integer pVisible;

    // CUD 상태 필드
    @JsonProperty("isNew")
    private Boolean isNew;

    @JsonProperty("isUpdated")
    private Boolean isUpdated;

    @JsonProperty("isDeleted")
    private Boolean isDeleted;

    private String rowStatus;
}
