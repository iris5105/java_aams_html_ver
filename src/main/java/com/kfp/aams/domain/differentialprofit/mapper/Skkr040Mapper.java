package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Skkr040Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_SKKR040 분개장 출력 MyBatis Mapper
 */
@Mapper
public interface Skkr040Mapper {

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<Skkr040Dto> selectFundList(@Param("corpGr") String corpGr,
                                     @Param("ymd") String ymd);
}
