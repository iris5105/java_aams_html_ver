package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.util.List;

/**
 * W_JA050F 저장 요청 DTO (마스터 + 디테일 일괄 저장)
 */
@Data
public class Ja050fSaveRequestDto {

    private List<Ja050fMasterDto> masterRows;
    private List<Ja050fDetailDto> detailRows;
}
