package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_SZZE170 펀드기본정보 등록 DTO (d_szze170_1.srd 1:1 매핑)
 */
@Data
public class Szze170Dto {

    private String corpGr;
    private String fundCd;
    private String origFundCd;
    private String fundNm;
    private String fundEfnm;
    private String fstSeoljYmd;
    private Integer sintakGigan;
    private String afBosuYmd1;
    private String afGyulYmd;
    private String bfBosuYmd1;
    private String bfGyulYmd;
    private String bosuGb;
    private Integer bosuGigan1;
    private BigDecimal fstGijunGa;
    private Integer gyulGi;
    private BigDecimal seoljAek;
    private BigDecimal seoljJwa;
    private String sutakCd;
    private String typeGb;
    private String unitGb;
    private String mojaGb;
    private BigDecimal wonbonAek;
    private String distCalc;
    private Integer transUnit;
    private String witakGb;
    private String bosuinchulGb;
    private String haejiYmd;
    private String fundSigaGb;
    private String samuCd;
    private String mcCode;
    private Integer fundColor;
    private BigDecimal contractAek;
    private String fundCurrency;
    private Integer pVisible;
    private Integer rowProtect;
    private Integer textAfGyul;
    private Integer textBfGyul;
    private Integer textAfBosu;
    private Integer textBfBosu;

    // ue_insertstart 기본값용 추가 필드
    private String seriesGb;
    private String kukjeGb;
    private String sangjGb;
    private String lowApply;
    private String seoljG;
    private String seoljT;
    private String haejiG;
    private String haejiT;
    private String haejiG3;
    private String haejiT3;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
