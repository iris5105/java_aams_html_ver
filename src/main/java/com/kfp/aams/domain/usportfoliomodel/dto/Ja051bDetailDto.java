package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * 자료교환 메일 CONFIG 관리 상세 (w_ja051b / d_ja051b2 / MAIL_CFG) DTO
 */
@Data
public class Ja051bDetailDto {
    private String corpGr;
    private String mailGb;
    private String mailCd;
    private String xxMailCd;
    private String toAddr;
    private String toName;
    private String toCc;
    private String bigo;

    // 원본 PK (수정/삭제 시 추적용)
    private String origMailGb;
    private String origMailCd;
    private String origToAddr;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

    public String getXxMailCd() {
        return xxMailCd;
    }

    public void setXxMailCd(String xxMailCd) {
        this.xxMailCd = xxMailCd;
    }
}
