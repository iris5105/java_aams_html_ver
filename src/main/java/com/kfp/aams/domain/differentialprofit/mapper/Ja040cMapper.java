package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Ja040cDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA040C 손익차등 분개장 출력 MyBatis Mapper
 */
@Mapper
public interface Ja040cMapper {

    String selectDefaultYmd(@Param("corpGr") String corpGr,
                            @Param("workDate") String workDate);

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<Ja040cDto> selectFundList(@Param("corpGr") String corpGr,
                                   @Param("sutakCd") String sutakCd,
                                   @Param("ymd") String ymd);
}
