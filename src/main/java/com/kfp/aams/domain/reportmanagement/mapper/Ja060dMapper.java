package com.kfp.aams.domain.reportmanagement.mapper;

import com.kfp.aams.domain.reportmanagement.dto.Ja060dDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA060D MyBatis Mapper (SPT1TX)
 */
@Mapper
public interface Ja060dMapper {

    List<Ja060dDto> selectList(@Param("corpGr") String corpGr,
                               @Param("fymd") String fymd,
                               @Param("tymd") String tymd);

    int insertRow(Ja060dDto dto);

    int updateRow(Ja060dDto dto);

    int deleteRow(@Param("corpGr") String corpGr,
                  @Param("fsGb") String fsGb,
                  @Param("fsCd") String fsCd,
                  @Param("ymd") String ymd,
                  @Param("textGb") String textGb);
}
