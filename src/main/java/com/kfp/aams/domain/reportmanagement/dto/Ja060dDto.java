package com.kfp.aams.domain.reportmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA060D 운용역정보 및 규모 DTO (d_ja060d1.srd -> SPT1TX)
 */
@Data
public class Ja060dDto {

    private String corpGr;
    private String fsGb;
    private String fsCd;
    private String ymd;
    private String textGb;
    private String text;
    private String textGr;
    private String positionTel;
    private String startYmd;
    private String endYmd;
    private BigDecimal managementAmt;
    private BigDecimal managementCount;
    private Integer pVisible;

    // 수정 시 PK 변경 추적용 원본 키
    private String origFsGb;
    private String origFsCd;
    private String origYmd;
    private String origTextGb;

    @JsonProperty("isNew")
    private boolean isNew;

    @JsonProperty("isUpdated")
    private boolean isUpdated;

    @JsonProperty("isDeleted")
    private boolean isDeleted;

    private String rowStatus;
}
