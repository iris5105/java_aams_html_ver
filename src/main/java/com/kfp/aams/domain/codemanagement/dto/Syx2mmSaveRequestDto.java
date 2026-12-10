package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class Syx2mmSaveRequestDto {
    private String corpGr;
    private List<Syx2mmDto> rows;
}
