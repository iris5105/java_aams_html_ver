package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA050_POPUP 우측 분개 내역 DTO (d_ja050_p2.srd)
 */
@Data
public class Ja050PopupJournalDto {

    private String workGb;
    private String trCd;
    private String trNm;
    private String jekyoCd;
    private String jmCd;
    private String drGwamok;
    private String crGwamok;
    private BigDecimal sortKey;
    private BigDecimal seqNo;
    private BigDecimal chasu;
    private BigDecimal drAek;
    private BigDecimal crAek;
    private BigDecimal procStep;
    private Long drColor;
    private Long crColor;
}
