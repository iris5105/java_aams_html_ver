package com.kfp.aams.domain.reportmanagement.mapper;

import com.kfp.aams.domain.reportmanagement.dto.Ja060cDto;
import com.kfp.aams.domain.reportmanagement.dto.Ja060cPopupDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA060C MyBatis Mapper (SICS_FUND / SKT0GI)
 */
@Mapper
public interface Ja060cMapper {

    List<Ja060cDto> selectList(@Param("corpGr") String corpGr,
                               @Param("fymd") String fymd,
                               @Param("tymd") String tymd);

    int updateRow(Ja060cDto dto);

    List<Ja060cPopupDto> selectPopupSkt0gi(@Param("corpGr") String corpGr,
                                         @Param("fundCd") String fundCd,
                                         @Param("dates") List<String> dates);
}
