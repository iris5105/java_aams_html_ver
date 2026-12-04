package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051eDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 자료교환용 테이블별 자료조회 및 생성 (w_ja051e) Mapper
 */
@Mapper
public interface Ja051eMapper {

    List<Ja051eDto> selectList();

    List<String> selectTargetDates(@Param("ymd") String ymd);
}
