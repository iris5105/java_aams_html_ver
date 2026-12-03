package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.SonikFlowDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_SONIK_FLOW 손익차등 수익배분 상세현황 MyBatis Mapper
 */
@Mapper
public interface SonikFlowMapper {

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<SonikFlowDto> selectFundList(@Param("corpGr") String corpGr,
                                      @Param("ymd") String ymd);
}
