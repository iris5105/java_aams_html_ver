package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Uznr041Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_UZNR041 가격대장 출력 MyBatis Mapper
 */
@Mapper
public interface Uznr041Mapper {

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<Uznr041Dto> selectFundList(@Param("corpGr") String corpGr,
                                    @Param("ymd") String ymd);
}
