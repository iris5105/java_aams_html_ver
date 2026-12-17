package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051aDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 자료교환 FTP CONFIG 관리 (w_ja051a / SHELL_CFG) Mapper
 */
@Mapper
public interface Ja051aMapper {

    List<Ja051aDto> selectList();

    int insertRow(Ja051aDto dto);

    int updateRow(Ja051aDto dto);

    int deleteRow(Ja051aDto dto);
}
