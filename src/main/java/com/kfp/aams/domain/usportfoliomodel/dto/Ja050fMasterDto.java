package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * W_JA050F 점검그룹(SZX0GR) 마스터 DTO (d_ja050f1.srd 1:1 매핑)
 */
@Data
public class Ja050fMasterDto {

    private String grCd;
    private String sebuCd;
    private String origSebuCd;
    private String sebuCdNm;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
