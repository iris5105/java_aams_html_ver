package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Ja990bAddDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface Ja990bMapper {

    List<Ja990bMasterDto> selectMasterList(@Param("corpGr") String corpGr);

    List<Ja990bDetailDto> selectDetailList(@Param("corpGr") String corpGr, @Param("trCoCd") String trCoCd);

    List<Ja990bAddDto> selectAddCandidates(@Param("corpGr") String corpGr);
}
