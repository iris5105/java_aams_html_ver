package com.kfp.aams.domain.usportfoliomodel.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * W_JA060A 명세서 주석/텍스트 관리 DTO (d_ja060a1.srd -> SPT1TX)
 */
@Data
public class Ja060aDto {

    private String corpGr;
    private String fsGb;
    private String fsCd;
    private String ymd;
    private String textGb;
    private String xxFsCd;
    private String text;
    private String textGr;
    private String loadExp;
    private Integer pVisible;
    private Integer pFile;

    // 수정 시 PK 변경 추적용 원본 키
    private String origFsGb;
    private String origFsCd;
    private String origYmd;
    private String origTextGb;

    // 첨부파일 바이너리 (다운로드용)
    private byte[] loadFile;

    // CUD 상태 필드
    @JsonProperty("isNew")
    private boolean isNew;

    @JsonProperty("isUpdated")
    private boolean isUpdated;

    @JsonProperty("isDeleted")
    private boolean isDeleted;

    private String rowStatus;

    // 레거시/SQL 별칭 양방향 매핑 (fundNm <-> xxFsCd)
    public String getFundNm() {
        return this.xxFsCd;
    }

    public void setFundNm(String fundNm) {
        this.xxFsCd = fundNm;
    }
}
