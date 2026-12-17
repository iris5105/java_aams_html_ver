package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.util.List;

@Data
public class Ja990aSaveRequestDto {

    private String tabType; // T1, T2, T3
    private List<Ja990aT1MasterDto> t1Masters;
    private List<Ja990aT1DetailDto> t1Details;
    private List<Ja990aT2MasterDto> t2Masters;
    private List<Ja990aT2DetailDto> t2Details;
    private List<Ja990aT3Dto> t3Rows;
}
