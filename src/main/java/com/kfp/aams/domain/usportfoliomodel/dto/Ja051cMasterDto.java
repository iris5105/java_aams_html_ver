package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * W_JA051C 핀케치 주문자료 발송 좌측 회사 목록 DTO (d_ja051c1.srd 1:1 매핑)
 */
@Data
public class Ja051cMasterDto {

    private String chk;
    private String corpGr;
    private String companyName;
    private String h2o;
    private Long corpColor;
    private String corpData;
}
