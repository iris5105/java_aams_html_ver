package com.kfp.aams.domain.reportmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA060C 수익률 더블클릭 팝업 DTO (d_ja060c_p1.srd -> SKT0GI)
 */
@Data
public class Ja060cPopupDto {

    private String corpGr;
    private String ymd;
    private String fundCd;
    private BigDecimal sunJasanAek;
    private BigDecimal seoljJwa;
    private BigDecimal gijunGa;
    private BigDecimal gijunGaDr;
}
