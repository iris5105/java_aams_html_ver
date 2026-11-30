package com.kfp.aams.domain.foreignassetmanagement.mapper;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035gDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA035G 해외주식 권리 상장등록 MyBatis 매퍼
 */
@Mapper
public interface Ja035gMapper {

    List<Ja035gDto> selectList(@Param("corpGr") String corpGr,
                               @Param("ymd") String ymd);

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    int updateSyt0ygPyunga(Ja035gDto dto);

    int updateSyt0ygChuriYmd(@Param("corpGr") String corpGr,
                             @Param("pyungaJoin") String pyungaJoin,
                             @Param("churiYmd") String churiYmd);
}
