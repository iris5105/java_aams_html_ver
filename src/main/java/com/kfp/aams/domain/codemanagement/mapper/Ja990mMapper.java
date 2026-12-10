package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Ja990mDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990mMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface Ja990mMapper {

    List<Ja990mMasterDto> selectMasterList(@Param("corpGr") String corpGr, @Param("susuGb") String susuGb);

    List<Ja990mDetailDto> selectDetailList(@Param("corpGr") String corpGr, @Param("trCoCd") String trCoCd);
}
