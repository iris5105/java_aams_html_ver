package com.kfp.aams.domain.codemanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * W_JA990H 채권종류 DTO (d_ja990h_t2.srd / SCX0CB)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja990hBondTypeDto {

    private String bondAttr;
    private String bondSeq;
    private String bondCd;
    private String bondNm;
    private String bondFnm;
    private String jySuikCd;

    // CUD 상태 필드
    @JsonProperty("isNew")
    private Boolean isNew;

    @JsonProperty("isUpdated")
    private Boolean isUpdated;

    @JsonProperty("isDeleted")
    private Boolean isDeleted;

    private String rowStatus;
}
