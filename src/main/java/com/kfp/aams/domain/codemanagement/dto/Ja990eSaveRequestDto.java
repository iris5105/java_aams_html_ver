package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class Ja990eSaveRequestDto {
    private String tabType; // T1, T2, T3
    private List<Ja990eT1MasterDto> t1Masters;
    private List<Ja990eT1DetailDto> t1Details;
    private List<Ja990eT2DetailDto> t2Details;
    private List<Ja990eT3Dto> t3Rows;
}
