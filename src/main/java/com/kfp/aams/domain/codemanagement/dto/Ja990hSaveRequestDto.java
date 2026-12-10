package com.kfp.aams.domain.codemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * W_JA990H 일괄 저장 요청 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ja990hSaveRequestDto {

    private String corpGr;
    private String tabType; // "T1" (채권종목+이자구간) or "T2" (채권종류)
    private List<Ja990hBondDto> bondList;
    private List<Ja990hPeriodDto> periodList;
    private List<Ja990hBondTypeDto> bondTypeList;
}
