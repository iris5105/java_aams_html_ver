package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja050bDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA050B 수기분개입력 MyBatis Mapper
 */
@Mapper
public interface Ja050bMapper {

    List<Ja050bDto> selectList(@Param("corpGr") String corpGr,
                               @Param("trYmd") String trYmd,
                               @Param("workGb") String workGb,
                               @Param("fundCd") String fundCd,
                               @Param("upmuGb") String upmuGb,
                               @Param("trCd") String trCd,
                               @Param("seqNo") Long seqNo);

    Long selectMaxSeqNo(@Param("corpGr") String corpGr,
                        @Param("trYmd") String trYmd,
                        @Param("workGb") String workGb,
                        @Param("fundCd") String fundCd,
                        @Param("upmuGb") String upmuGb,
                        @Param("trCd") String trCd);

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    String selectFundCurrency(@Param("corpGr") String corpGr, @Param("fundCd") String fundCd);

    int insertRow(Ja050bDto row);

    int updateRow(Ja050bDto row);

    int deleteRow(Ja050bDto row);
}
