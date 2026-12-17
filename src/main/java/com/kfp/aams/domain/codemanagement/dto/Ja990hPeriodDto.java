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
 * W_JA990H 채권 이자구간 상세 DTO (d_scj0ig.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja990hPeriodDto {

    private String corpGr;
    private String jmCd;
    private String ijaGb;
    private BigDecimal guganNo;
    private BigDecimal guganIlsu;
    private BigDecimal guganIja;
    private BigDecimal guganIyul;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate bfIjaYmd;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate afIjaYmd;

    private BigDecimal nowNo;
    private String ipUser;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime ipYmd;

    private String comIjaGb;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate chgIjaYmd;

    private BigDecimal bfGuganIyul;
    private BigDecimal bfGuganIja;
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
