package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051bDetailDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja051bMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 자료교환 메일 CONFIG 관리 (w_ja051b / MAIL_CFG) Mapper
 */
@Mapper
public interface Ja051bMapper {

    List<Ja051bMasterDto> selectMasterList(@Param("gr") String gr);

    List<Ja051bDetailDto> selectDetailList(@Param("corpGr") String corpGr);

    int insertDetail(Ja051bDetailDto dto);

    int updateDetail(Ja051bDetailDto dto);

    int deleteDetail(Ja051bDetailDto dto);
}
