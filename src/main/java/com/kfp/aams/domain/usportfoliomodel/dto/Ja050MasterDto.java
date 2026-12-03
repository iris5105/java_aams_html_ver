package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * W_JA050 좌상단 점검대상 펀드 목록 DTO (d_ja050_1.srd)
 */
@Data
public class Ja050MasterDto {

    private String corpGr;
    private String fundCd;
    private String xxFundCd;
    private String haejiYmd;
    private Long fundColor;
    private Long bcolor;
}
