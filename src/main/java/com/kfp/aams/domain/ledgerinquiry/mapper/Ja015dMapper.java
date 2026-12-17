package com.kfp.aams.domain.ledgerinquiry.mapper;

import com.kfp.aams.domain.ledgerinquiry.dto.Ja015dDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_JA015D 자산명세표 MyBatis Mapper
 */
@Mapper
public interface Ja015dMapper {

    List<Ja015dDto> selectFundList(@Param("corpGr") String corpGr,
                                   @Param("mgCd") String mgCd,
                                   @Param("ymd") String ymd);

    List<Map<String, Object>> selectUzm0uiExportList(@Param("corpGr") String corpGr,
                                                   @Param("ymdDot") String ymdDot);
}
