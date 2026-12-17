package com.kfp.aams.domain.ledgerinquiry.dto;

import lombok.Data;

/**
 * W_JA015D 자산명세표 좌측 펀드 목록 DTO (d_ja015d1.srd 1:1 매핑)
 */
@Data
public class Ja015dDto {

    private String fundCd;
    private String fundNm;
    private String unyongNm;
    private Long fundColor;
}
