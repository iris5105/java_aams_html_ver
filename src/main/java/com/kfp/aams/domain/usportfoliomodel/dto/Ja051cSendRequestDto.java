package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.util.List;

/**
 * W_JA051C 자료생성 및 SFTP 전송 요청 DTO
 */
@Data
public class Ja051cSendRequestDto {

    private String ymd;
    private List<Ja051cMasterDto> companies;
    private List<Ja051cDetailDto> items;
}
