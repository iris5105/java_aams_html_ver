package com.kfp.aams.domain.foreignassetmanagement.mapper;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035fDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA035F 해외주식 종목변경 등록 MyBatis 매퍼
 */
@Mapper
public interface Ja035fMapper {

    List<Ja035fDto> selectList(@Param("corpGr") String corpGr,
                               @Param("ymd") String ymd,
                               @Param("trCd") String trCd);

    List<Ja035fDto> selectSym0yzForChange(@Param("corpGr") String corpGr,
                                          @Param("ymd") String ymd,
                                          @Param("jmCd") String jmCd,
                                          @Param("currency") String currency);

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<String> selectPastTrCds(@Param("corpGr") String corpGr,
                                 @Param("ymd") String ymd);

    String selectNextPyungaJoin(@Param("ymd") String ymd);

    Long selectMaxTrSeq(@Param("corpGr") String corpGr,
                        @Param("ymd") String ymd,
                        @Param("trCd") String trCd);

    int insertSyt0yg(Ja035fDto dto);

    int updateSyt0yg(Ja035fDto dto);

    int deleteSyt0yg(Ja035fDto dto);
}
