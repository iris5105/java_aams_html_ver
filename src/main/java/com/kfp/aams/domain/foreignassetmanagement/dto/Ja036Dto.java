package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA036 외화 채권 종목등록 화면 전용 DTO (d_ja0361 / d_ja0362 매핑)
 */
@Data
public class Ja036Dto {

    private String corpGr;
    private String jmCd;
    private String jmNm;
    private String jasanGb;
    private String jsJongryu;
    private String sjGubun;
    private BigDecimal seqNo;
    private String balhNation;
    private String currency;
    private BigDecimal ijaPer;
    private String balhYmd;
    private String sanghwYmd;
    private BigDecimal aekm;
    private String sangjYmd;
    private String sjGb;
    private BigDecimal sangjJusu;
    private String gyuljeJm;
    private String blbgTckr;
    private String isinCd;
    private String sigaAgent;
    private String ijaBdc;
    private String ijaDcf;
    private BigDecimal yyIjaHoisu;
    private String ijaJigubGb;
    private String fstIjaYmd;
    private BigDecimal nowGuganNo;
    private String jasanAttr;
    private BigDecimal taxPer;
    private String sedol;
    private String fen0055;
    private String balhNm;
    private String jasan;
    private String daysCalcGb;
    private Integer pVisible;

    // Tabulator CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
