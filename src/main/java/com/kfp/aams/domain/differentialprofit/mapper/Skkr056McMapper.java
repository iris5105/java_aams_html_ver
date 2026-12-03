package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Skkr056McDto;
import com.kfp.aams.domain.differentialprofit.dto.Skkr056PopupDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_SKKR056_MC 손익차등 일 예상손익 계산현황 MyBatis Mapper
 */
@Mapper
public interface Skkr056McMapper {

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    List<Skkr056McDto> selectList(@Param("corpGr") String corpGr,
                                  @Param("ymd") String ymd);

    List<Skkr056PopupDto> selectPopupList(@Param("corpGr") String corpGr,
                                          @Param("ymd") String ymd);
}
