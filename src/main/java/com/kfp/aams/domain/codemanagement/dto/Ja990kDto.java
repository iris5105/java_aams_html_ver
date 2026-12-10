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
 * W_JA990K (선물/옵션 종목등록) DTO (d_ja990k1.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja990kDto {

    private String corpGr;
    private String sjCd;
    private String sjNm;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate lsyYmd;

    private BigDecimal unitAek;
    private String sjGb;
    private BigDecimal hangsaGa;
    private String jasan;
    private String xxJasan;
    private String seq;
    private String ksdSjCd;
    private String koscomCd;
    private String gyulGigan;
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
