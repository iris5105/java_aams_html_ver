package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.KsdcodeDetailDto;
import com.kfp.aams.domain.codemanagement.dto.KsdcodeMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface KsdcodeMapper {

    List<KsdcodeMasterDto> selectMasterList();

    List<KsdcodeDetailDto> selectDetailList(@Param("grCd") String grCd);
}
