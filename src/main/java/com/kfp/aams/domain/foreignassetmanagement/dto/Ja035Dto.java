package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA035 외화파생(9) / 해외선물·옵션(A) 종목등록 화면 전용 DTO
 */
@Data
public class Ja035Dto {

    private String corpGr;
    private String jmCd;
    private String jmNm;
    private String stockGb;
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
    private BigDecimal sangjJusu;
    private String gyuljeJm;
    private String blbgTckr;
    private String isinCd;
    private String ijaBdc;
    private String ijaDcf;
    private String jasanAttr;
    private String sjGb;
    private String lsyYmd;
    private BigDecimal unitAek;
    private BigDecimal hangsaGa;
    private String jasan;
    private String sedol;
    private String sigaAgent;
    private String changeCurrency;
    private BigDecimal changeExRt;
    private String changeJmCd;
    private String xxChangeJmCd;
    private String fen0118;
    private String upjGb;
    private Integer pVisible;

    // Tabulator CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
