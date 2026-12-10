package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Syx2mmDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface Syx2mmMapper {
    List<Syx2mmDto> selectList(@Param("corpGr") String corpGr);
}
