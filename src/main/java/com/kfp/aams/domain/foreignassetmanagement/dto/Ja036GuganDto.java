package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_JA036 구간이자(SYJ0IG) 전용 DTO (d_syj0ig 매핑)
 */
@Data
public class Ja036GuganDto {

    private String corpGr;
    private String jmCd;
    private BigDecimal guganNo;
    private BigDecimal guganIlsu;
    private BigDecimal guganIja;
    private BigDecimal guganIyul;
    private BigDecimal sanghwAek;
    private String bfIjaYmd;
    private String afIjaYmd;
    private String ipUser;
    private String ipYmd;
    private BigDecimal nowNo;
    private Integer pVisible;

    // Tabulator CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
