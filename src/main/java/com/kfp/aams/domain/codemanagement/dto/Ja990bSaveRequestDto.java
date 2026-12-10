package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class Ja990bSaveRequestDto {
    private String corpGr;
    private List<Ja990bMasterDto> masters;
    private List<Ja990bDetailDto> details;
}
