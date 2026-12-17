package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA050 우하단 체크구분별 상세 DTO (d_ja050_2a.srd)
 */
@Data
public class Ja050DetailSubDto {

    private String corpGr;
    private String chkNo;
    private String chkGb;
    private String fundCurrency;
    private String chkGbNm;
    private String szx0grSebuCdNm;
    private BigDecimal masterAek;
}
