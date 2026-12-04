package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051dDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 자료교환용 테이블 SELECT 문 관리 (w_ja051d / TABLE_CONV) Mapper
 */
@Mapper
public interface Ja051dMapper {

    List<Ja051dDto> selectList();

    int insertRow(Ja051dDto dto);

    int updateRow(Ja051dDto dto);

    int deleteRow(Ja051dDto dto);
}
