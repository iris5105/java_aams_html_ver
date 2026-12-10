package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Sjm0scDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * W_SJM0SC (상장(타사)집합투자증권 종목관리) MyBatis Mapper
 */
@Mapper
public interface Sjm0scMapper {

    List<Sjm0scDto> selectList(@Param("corpGr") String corpGr);

    BigDecimal selectNextSeqNo(@Param("corpGr") String corpGr,
                               @Param("tasaCd") String tasaCd);
}
