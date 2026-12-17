package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

/**
 * W_SKKR040 분개장 출력 좌측 펀드 목록 DTO (d_szm0fd.srd 1:1 매핑)
 */
@Data
public class Skkr040Dto {

    private String corpGr;
    private String fundCd;
    private String fundNm;
    private String typeGb;
    private String fundCurrency;
    private String haejiYmd;
    private Long fundColor;
}
