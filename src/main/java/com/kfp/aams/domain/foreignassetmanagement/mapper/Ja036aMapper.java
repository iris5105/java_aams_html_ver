package com.kfp.aams.domain.foreignassetmanagement.mapper;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036aDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA036A 외화세금/환급 조회 MyBatis 매퍼
 */
@Mapper
public interface Ja036aMapper {

    List<Ja036aDto> selectList(@Param("corpGr") String corpGr,
                               @Param("fymd") String fymd,
                               @Param("tymd") String tymd);
}
