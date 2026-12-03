package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA050 우하단 계정별 차이 내역 DTO (d_ja050_2.srd)
 */
@Data
public class Ja050DetailDto {

    private String corpGr;
    private String gwamok;
    private BigDecimal masterAek;
    private BigDecimal agAek;
    private String gwamokNm;
    private String fundCurrency;
    private String corpFund;
}
