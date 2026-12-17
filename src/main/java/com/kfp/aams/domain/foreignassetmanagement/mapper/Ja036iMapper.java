package com.kfp.aams.domain.foreignassetmanagement.mapper;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036iDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA036I 외국납부세액 환급신청 대상 계좌 MyBatis 매퍼.
 */
@Mapper
public interface Ja036iMapper {

    List<Ja036iDto> selectList(@Param("corpGr") String corpGr,
                               @Param("ymd") String ymd);
}
