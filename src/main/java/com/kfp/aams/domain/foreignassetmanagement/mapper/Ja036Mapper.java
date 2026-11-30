package com.kfp.aams.domain.foreignassetmanagement.mapper;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036Dto;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036GuganDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_JA036 외화 채권 종목등록 및 구간이자 MyBatis 매퍼
 */
@Mapper
public interface Ja036Mapper {

    List<Ja036Dto> selectList(@Param("corpGr") String corpGr);

    int insertItem(Ja036Dto item);

    int updateItem(Ja036Dto item);

    int deleteItem(@Param("corpGr") String corpGr,
                   @Param("jmCd") String jmCd,
                   @Param("jasanGb") String jasanGb);

    List<Ja036GuganDto> selectGuganList(@Param("corpGr") String corpGr,
                                        @Param("jmCd") String jmCd,
                                        @Param("nowNo") Integer nowNo);

    int insertGugan(Ja036GuganDto item);

    int updateGugan(Ja036GuganDto item);

    int deleteGugan(@Param("corpGr") String corpGr,
                    @Param("jmCd") String jmCd,
                    @Param("guganNo") Integer guganNo);

    void callSrSyj0ig(Map<String, Object> params);

    String selectCurrencyByNation(@Param("nationCd") String nationCd);

    Integer selectCalcDays(@Param("bfYmd") String bfYmd,
                           @Param("afYmd") String afYmd,
                           @Param("daysCalcGb") String daysCalcGb);

    Integer selectCalcDcfIlsu(@Param("ijaDcf") String ijaDcf,
                              @Param("bfYmd") String bfYmd,
                              @Param("afYmd") String afYmd,
                              @Param("daysCalcGb") String daysCalcGb);
}
