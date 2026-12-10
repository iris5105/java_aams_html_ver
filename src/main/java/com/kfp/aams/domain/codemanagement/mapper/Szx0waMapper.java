package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Szx0waDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface Szx0waMapper {
    List<Szx0waDto> selectList();
}
