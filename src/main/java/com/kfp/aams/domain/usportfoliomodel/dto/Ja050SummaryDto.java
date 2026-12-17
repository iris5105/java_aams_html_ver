package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA050 결과요약 팝업 DTO (d_ja050_s1.srd)
 */
@Data
public class Ja050SummaryDto {

    private String corpGr;
    private String fundCd;
    private String xxFundCd;
    private String haejiYmd;
    private String gwamok;
    private BigDecimal masterAek;
    private BigDecimal agAek;
    private String gwamokNm;
    private Long fundColor;
    private Long bcolor;
    private String gijungaYmd;
}
