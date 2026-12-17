package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class Szx0ymSaveRequestDto {
    private List<Szx0ymMasterDto> masters;
    private List<Szx0ymDetailDto> details;
}
