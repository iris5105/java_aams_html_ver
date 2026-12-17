package com.kfp.aams.domain.reportmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA060B 운용보고서 생성 목록 DTO (d_ja060b2.srd)
 */
@Data
public class Ja060bDto {

    private String chk;
    private String fundCd;
    private String fundNm;
    private String fstSeoljYmd;
    private String haejiYmd;
    private BigDecimal sintakGigan;
    private String jaMgCd;
    private String bfGyulYmd;
    private String afGyulYmd;
    private String createDt;
    private String reCreateDt;
    private String reCreateBigo;
}
