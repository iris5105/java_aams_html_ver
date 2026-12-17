package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class Ja990mSaveRequestDto {
    private String corpGr;
    private List<Ja990mDetailDto> details;
}
