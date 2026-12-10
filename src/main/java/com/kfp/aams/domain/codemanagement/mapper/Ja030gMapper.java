package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Ja030gMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * W_JA030G (유동자산 종목정보 관리) MyBatis Mapper
 */
@Mapper
public interface Ja030gMapper {

    List<Ja030gMasterDto> selectMasterList(@Param("corpGr") String corpGr,
                                           @Param("cashCd") String cashCd,
                                           @Param("ymd") LocalDate ymd);
}
