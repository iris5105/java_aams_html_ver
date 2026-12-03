package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Ja040bDetailDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * W_JA040B 손익차등 투자종목 관리 MyBatis 매퍼
 */
@Mapper
public interface Ja040bMapper {

    List<Ja040bMasterDto> selectMasterList(@Param("corpGr") String corpGr,
                                           @Param("mcCode") String mcCode);

    List<Ja040bDetailDto> selectDetailList(@Param("corpGr") String corpGr,
                                           @Param("mcCode") String mcCode,
                                           @Param("jmCd") String jmCd,
                                           @Param("jmSeq") BigDecimal jmSeq,
                                           @Param("ymd") String ymd);

    List<Map<String, Object>> selectDefaultSubFunds(@Param("corpGr") String corpGr,
                                                    @Param("mcCode") String mcCode);

    Map<String, Object> selectTjt0aaDistribution(@Param("corpGr") String corpGr,
                                                 @Param("ymd") String ymd,
                                                 @Param("fundCd") String fundCd,
                                                 @Param("jmCd") String jmCd,
                                                 @Param("mcCode") String mcCode,
                                                 @Param("jmSeq") BigDecimal jmSeq);

    void callComJmProcedure(Map<String, Object> params);

    int insertMaster(Ja040bMasterDto dto);

    int updateMaster(Ja040bMasterDto dto);

    int deleteMaster(@Param("corpGr") String corpGr,
                     @Param("mcCode") String mcCode,
                     @Param("jmCd") String jmCd,
                     @Param("jmSeq") BigDecimal jmSeq);

    int insertDetail(Ja040bDetailDto dto);

    int updateDetail(Ja040bDetailDto dto);

    int deleteDetail(@Param("corpGr") String corpGr,
                     @Param("mcCode") String mcCode,
                     @Param("jmCd") String jmCd,
                     @Param("jmSeq") BigDecimal jmSeq,
                     @Param("fundCd") String fundCd,
                     @Param("ymd") String ymd);
}
