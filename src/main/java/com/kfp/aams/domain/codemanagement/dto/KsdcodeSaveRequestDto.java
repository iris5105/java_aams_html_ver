package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class KsdcodeSaveRequestDto {
    private List<KsdcodeMasterDto> masters;
    private List<KsdcodeDetailDto> details;
}
