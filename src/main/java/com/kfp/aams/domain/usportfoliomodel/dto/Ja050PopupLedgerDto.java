package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA050_POPUP 좌측 원장 내역 DTO (d_ja050_p1.srd)
 */
@Data
public class Ja050PopupLedgerDto {

    private String corpGr;
    private String ymd;
    private String workGb;
    private String fundCd;
    private String fundCurrency;
    private String gwamok;
    private String chadaeGb;
    private BigDecimal junj;
    private BigDecimal drAek;
    private BigDecimal crAek;
    private BigDecimal dang;
    private BigDecimal dangj;
}
