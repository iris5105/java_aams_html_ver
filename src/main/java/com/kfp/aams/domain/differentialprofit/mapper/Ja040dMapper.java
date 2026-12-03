package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Ja040dDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA040D 손익차등 가격대장 출력 MyBatis Mapper
 */
@Mapper
public interface Ja040dMapper {

    String selectDefaultYmd(@Param("corpGr") String corpGr,
                            @Param("workDate") String workDate);

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<Ja040dDto> selectFundList(@Param("corpGr") String corpGr,
                                   @Param("sutakCd") String sutakCd,
                                   @Param("ymd") String ymd);
}
