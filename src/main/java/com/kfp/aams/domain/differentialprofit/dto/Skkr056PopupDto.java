package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_SKKR056_POPUP 손익차등 펀드현황 팝업 DTO (d_skkr056_popup.srd 1:1 매핑)
 */
@Data
public class Skkr056PopupDto {

    private String mcCode;
    private String mcNm;
    private String fundCd;
    private String fundNm;
    private String aboveGb;
    private String aboveYn;
    private BigDecimal overPer;
    private BigDecimal iikHandoPer;
}
