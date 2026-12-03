package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Skkr057Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_SKKR057 손익차등 계산계정 점검 MyBatis Mapper
 */
@Mapper
public interface Skkr057Mapper {

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<Skkr057Dto> selectList(@Param("corpGr") String corpGr,
                                @Param("ymd") String ymd);
}
