package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja060aDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA060A MyBatis Mapper (SPT1TX)
 */
@Mapper
public interface Ja060aMapper {

    List<Ja060aDto> selectList(@Param("corpGr") String corpGr,
                               @Param("fymd") String fymd);

    int insertRow(Ja060aDto dto);

    int updateRow(Ja060aDto dto);

    int deleteRow(@Param("corpGr") String corpGr,
                  @Param("fsGb") String fsGb,
                  @Param("fsCd") String fsCd,
                  @Param("ymd") String ymd,
                  @Param("textGb") String textGb);

    Ja060aDto selectAttachment(@Param("corpGr") String corpGr,
                               @Param("fsGb") String fsGb,
                               @Param("fsCd") String fsCd,
                               @Param("ymd") String ymd,
                               @Param("textGb") String textGb);

    int updateAttachment(@Param("corpGr") String corpGr,
                         @Param("fsGb") String fsGb,
                         @Param("fsCd") String fsCd,
                         @Param("ymd") String ymd,
                         @Param("textGb") String textGb,
                         @Param("loadExp") String loadExp,
                         @Param("loadFile") byte[] loadFile);
}
