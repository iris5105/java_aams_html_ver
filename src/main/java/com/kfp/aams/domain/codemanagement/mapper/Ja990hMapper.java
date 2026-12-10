package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Ja990hBondDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hBondTypeDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hPeriodDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * W_JA990H (채권 종목관리) MyBatis Mapper
 */
@Mapper
public interface Ja990hMapper {

    List<Ja990hBondDto> selectBondList(@Param("corpGr") String corpGr,
                                       @Param("bondAttr") String bondAttr,
                                       @Param("wkdate") LocalDate wkdate);

    List<Ja990hPeriodDto> selectPeriodList(@Param("corpGr") String corpGr,
                                           @Param("jmCd") String jmCd,
                                           @Param("nowNo") BigDecimal nowNo);

    List<Ja990hBondTypeDto> selectBondTypes(@Param("bondAttr") String bondAttr);

    List<Map<String, Object>> selectBondTypeDddw(@Param("bondAttr") String bondAttr);

    int deleteScj0igByJmCd(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    int countScm0bjByJmCd(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    int deleteScm0bjByJmCd(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    BigDecimal selectNowGuganNo(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    int insertScm0cjApiBack(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    int deleteScm0cjByJmCd(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    int insertScm0cjFromApi(@Param("corpGr") String corpGr, @Param("jmCd") String jmCd);

    int insertApiBondQueue(@Param("corpGr") String corpGr, @Param("asCjCd") String asCjCd);
}
