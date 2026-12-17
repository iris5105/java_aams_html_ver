package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * 자료교환 FTP CONFIG 관리 (w_ja051a / d_ja051a1 / SHELL_CFG) DTO
 */
@Data
public class Ja051aDto {
    private String basenm;
    private String srFlag;
    private String ftpMode;
    private String ftpSvr;
    private String ftpUser;
    private String ftpPswd;
    private String ftpPort;
    private String ldir;
    private String rdir;
    private String lockSec;
    private String passive;

    // 원본 키 (수정/삭제 시 PK 추적용)
    private String origBasenm;
    private String origSrFlag;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
