package com.kfp.aams.domain.reportmanagement.mapper;

import com.kfp.aams.domain.reportmanagement.dto.Ja060bDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_JA060B MyBatis Mapper
 */
@Mapper
public interface Ja060bMapper {

    String selectMaxSicsFundYmd(@Param("corpGr") String corpGr);

    String selectPrevSicsFundYmd(@Param("corpGr") String corpGr, @Param("toYmd") String toYmd);

    String selectMinFstSeoljYmd(@Param("corpGr") String corpGr);

    List<Ja060bDto> selectList(@Param("corpGr") String corpGr,
                               @Param("toYmd") String toYmd,
                               @Param("mgCd") String mgCd);

    void callSrJa060b(Map<String, Object> params);
}
