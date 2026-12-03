package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

/**
 * W_JA040C 손익차등 분개장 출력 좌측 펀드 목록 DTO (d_ja040d1.srd 1:1 매핑)
 */
@Data
public class Ja040cDto {

    private String fundCd;
    private String mcCode;
    private String fundNm;
    private String workGb;
    private String fstSeoljYmd;
    private String fundCurrency;
    private Long fundColor;
    private String bosuGb;
    private String fundSort;
}
