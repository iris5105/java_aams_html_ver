package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * W_JA050F 점검구분(SZX0CK) 상세 DTO (d_ja050f2.srd 1:1 매핑)
 */
@Data
public class Ja050fDetailDto {

    private String chkNo;
    private String chkGb;
    private String origChkGb;
    private String chkGbNm;
    private String gwamok;
    private String xxGwamok;
    private String gwamokNm;
    private Integer pVisible;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

    public String getXxGwamok() {
        return xxGwamok != null ? xxGwamok : gwamokNm;
    }

    public void setXxGwamok(String xxGwamok) {
        this.xxGwamok = xxGwamok;
        if (this.gwamokNm == null) {
            this.gwamokNm = xxGwamok;
        }
    }

    public String getGwamokNm() {
        return gwamokNm != null ? gwamokNm : xxGwamok;
    }

    public void setGwamokNm(String gwamokNm) {
        this.gwamokNm = gwamokNm;
        if (this.xxGwamok == null) {
            this.xxGwamok = gwamokNm;
        }
    }
}
