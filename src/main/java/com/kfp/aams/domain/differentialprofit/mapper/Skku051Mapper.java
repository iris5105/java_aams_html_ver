package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Skku051Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_SKKU051 손익차등 종목별 상세현황 MyBatis Mapper
 */
@Mapper
public interface Skku051Mapper {

    List<Skku051Dto> selectList(@Param("corpGr") String corpGr,
                               @Param("mcCode") String mcCode);

    int updateRow(Skku051Dto row);

    void callComJmProcedure(Map<String, Object> params);
}
