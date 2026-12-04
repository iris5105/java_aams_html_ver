package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

/**
 * 자료교환용 테이블 SELECT 문 관리 (w_ja051d / d_ja051d1 / TABLE_CONV) DTO
 */
@Data
public class Ja051dDto {
    private String tableNm;
    private Long tableSeq;
    private String selectSql;
    private String selectTable;
    private String headerNm;
    private String cmnt;
    private String fileCopy;
    private String sendGroup;

    // 원본 PK (수정/삭제 시 추적용)
    private String origTableNm;
    private Long origTableSeq;

    // CUD 상태 관리 필드
    private Boolean isNew;
    private Boolean isUpdated;
    private Boolean isDeleted;
    private String rowStatus;
}
