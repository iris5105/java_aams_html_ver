package com.kfp.aams.domain.differentialprofit.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * W_JA040B 매도일/매도액 변경 시 프로시저(SR_SKKP010_950_COM_JM) 실행 요청 DTO
 */
@Data
public class Ja040bMedoCalcRequestDto {
    private String corpGr;
    private String mcCode;
    private String jmCd;
    private BigDecimal jmSeq;
    private String ymd;
    private String medoYmd;
    private String fundCd1;
    private String fundCd2;
    private List<Ja040bMasterDto> masterList;
}
