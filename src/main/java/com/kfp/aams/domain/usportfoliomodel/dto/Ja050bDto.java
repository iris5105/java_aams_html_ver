package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA050B 수기분개입력 그리드 DTO (d_ja050b1.srd / SKT0BU 1:1 매핑)
 */
@Data
public class Ja050bDto {

    private String corpGr;
    private String trYmd;
    private String workGb;
    private String fundCd;
    private String upmuGb;
    private String trCd;
    private String jmCd;
    private Long seqNo;
    private Integer chasu;
    private Integer rowNo;
    private String chadaeGb;
    private String gwamok;
    private String xxGwamok;
    private String gwamokFnm;
    private BigDecimal aek;
    private String jeokyoCd;
    private String xxJeokyoCd;
    private String jeokyoNm;
    private Integer procStep;
    private String fundCurrency;
    private String bigo;
    private BigDecimal dAek;
    private BigDecimal cAek;
    private String xxJmCd;
    private String jmNm;
    private Integer pVisible;

    // 수정·삭제 시 원본 키 보존
    private String origJmCd;
    private Integer origChasu;
    private Integer origRowNo;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;

    public String getXxGwamok() {
        return xxGwamok != null ? xxGwamok : gwamokFnm;
    }

    public void setXxGwamok(String xxGwamok) {
        this.xxGwamok = xxGwamok;
        if (this.gwamokFnm == null) this.gwamokFnm = xxGwamok;
    }

    public String getGwamokFnm() {
        return gwamokFnm != null ? gwamokFnm : xxGwamok;
    }

    public void setGwamokFnm(String gwamokFnm) {
        this.gwamokFnm = gwamokFnm;
        if (this.xxGwamok == null) this.xxGwamok = gwamokFnm;
    }

    public String getXxJeokyoCd() {
        return xxJeokyoCd != null ? xxJeokyoCd : jeokyoNm;
    }

    public void setXxJeokyoCd(String xxJeokyoCd) {
        this.xxJeokyoCd = xxJeokyoCd;
        if (this.jeokyoNm == null) this.jeokyoNm = xxJeokyoCd;
    }

    public String getJeokyoNm() {
        return jeokyoNm != null ? jeokyoNm : xxJeokyoCd;
    }

    public void setJeokyoNm(String jeokyoNm) {
        this.jeokyoNm = jeokyoNm;
        if (this.xxJeokyoCd == null) this.xxJeokyoCd = jeokyoNm;
    }

    public String getXxJmCd() {
        return xxJmCd != null ? xxJmCd : jmNm;
    }

    public void setXxJmCd(String xxJmCd) {
        this.xxJmCd = xxJmCd;
        if (this.jmNm == null) this.jmNm = xxJmCd;
    }

    public String getJmNm() {
        return jmNm != null ? jmNm : xxJmCd;
    }

    public void setJmNm(String jmNm) {
        this.jmNm = jmNm;
        if (this.xxJmCd == null) this.xxJmCd = jmNm;
    }
}
