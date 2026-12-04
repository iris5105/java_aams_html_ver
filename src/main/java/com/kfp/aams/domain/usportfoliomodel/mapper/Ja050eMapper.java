package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja050eDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 기준가격 명세표 (w_ja050e / d_ja050e1) Mapper
 */
@Mapper
public interface Ja050eMapper {

    List<Ja050eDto> selectList(@Param("corpGr") String corpGr,
                               @Param("ymd") String ymd);

    String checkOpenYmd(@Param("ymd") String ymd);
}
