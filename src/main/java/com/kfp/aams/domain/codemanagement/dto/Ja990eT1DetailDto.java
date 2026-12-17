package com.kfp.aams.domain.codemanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Ja990eT1DetailDto {

    private String szx0gmGwamok;
    private String gwamok;
    private String xxGwamok;
    private BigDecimal yonsan;

    private String origSzx0gmGwamok;
    private String origGwamok;

    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
