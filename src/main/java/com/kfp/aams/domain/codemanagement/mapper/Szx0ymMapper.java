package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Szx0ymDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Szx0ymMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface Szx0ymMapper {

    List<Szx0ymMasterDto> selectMasterList();

    List<Szx0ymDetailDto> selectDetailList(@Param("ymdGb") String ymdGb);
}
