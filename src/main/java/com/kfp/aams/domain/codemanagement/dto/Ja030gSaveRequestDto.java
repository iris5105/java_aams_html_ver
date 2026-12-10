package com.kfp.aams.domain.codemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * W_JA030G (유동자산 종목정보 관리) 일괄 저장 요청 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ja030gSaveRequestDto {

    private String corpGr;
    private List<Ja030gMasterDto> masterList;
    private List<Ja030gDetailDto> detailList;
}
