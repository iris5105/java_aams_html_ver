package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051cDetailDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja051cFtpLogDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja051cMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_JA051C 핀케치 주문자료 발송 MyBatis Mapper
 */
@Mapper
public interface Ja051cMapper {

    List<Ja051cMasterDto> selectMasterList(@Param("ymd") String ymd);

    List<Ja051cDetailDto> selectDetailList(@Param("sendGroup") String sendGroup);

    List<Ja051cFtpLogDto> selectFtpLogList(@Param("corpGr") String corpGr,
                                           @Param("ymd") String ymd,
                                           @Param("objId") String objId);

    List<String> selectTargetDates(@Param("ymd") String ymd);

    int insertFtpQlog(Map<String, Object> params);

    int insertSftpQ(Map<String, Object> params);

    int updateSzx0aaH2o(@Param("corpGr") String corpGr);
}
