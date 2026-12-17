package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Szze370Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * W_SZZE370 분개장 등록 MyBatis 매퍼
 */
@Mapper
public interface Szze370Mapper {

    List<String> selectHighlightDates(@Param("corpGr") String corpGr);

    Long selectNextSeqNo(@Param("corpGr") String corpGr,
                         @Param("trYmd") String trYmd,
                         @Param("workGb") String workGb,
                         @Param("fundCd") String fundCd,
                         @Param("upmuGb") String upmuGb,
                         @Param("trCd") String trCd);

    List<Szze370Dto> selectList(@Param("corpGr") String corpGr,
                                @Param("trYmd") String trYmd,
                                @Param("workGb") String workGb,
                                @Param("fundCd") String fundCd,
                                @Param("upmuGb") String upmuGb,
                                @Param("trCd") String trCd,
                                @Param("seqNo") Long seqNo);

    int insertRow(Szze370Dto dto);

    int updateRow(Szze370Dto dto);

    int deleteRow(@Param("corpGr") String corpGr,
                  @Param("trYmd") String trYmd,
                  @Param("workGb") String workGb,
                  @Param("fundCd") String fundCd,
                  @Param("upmuGb") String upmuGb,
                  @Param("trCd") String trCd,
                  @Param("seqNo") Long seqNo,
                  @Param("chasu") Integer chasu,
                  @Param("rowNo") Integer rowNo);

    String selectPrevSkm0agYmd(@Param("corpGr") String corpGr,
                               @Param("trYmd") String trYmd,
                               @Param("workGb") String workGb,
                               @Param("fundCd") String fundCd);

    int copyPrevSkm0ag(@Param("corpGr") String corpGr,
                       @Param("trYmd") String trYmd,
                       @Param("prevYmd") String prevYmd,
                       @Param("workGb") String workGb,
                       @Param("fundCd") String fundCd);

    List<Map<String, Object>> selectSamuGwamokMap(@Param("samuGwamok") String samuGwamok);

    int updateSkm0agDrAek(@Param("corpGr") String corpGr,
                          @Param("fundCd") String fundCd,
                          @Param("trYmd") String trYmd,
                          @Param("workGb") String workGb,
                          @Param("gwamok") String gwamok,
                          @Param("delta") BigDecimal delta);

    int insertSkm0agDefault(@Param("corpGr") String corpGr,
                            @Param("trYmd") String trYmd,
                            @Param("workGb") String workGb,
                            @Param("fundCd") String fundCd,
                            @Param("gwamok") String gwamok,
                            @Param("delta") BigDecimal delta);

    int insertSkt0buImport(@Param("corpGr") String corpGr,
                           @Param("trYmd") String trYmd,
                           @Param("workGb") String workGb,
                           @Param("fundCd") String fundCd,
                           @Param("upmuGb") String upmuGb,
                           @Param("rowNo") Integer rowNo,
                           @Param("chadaeGb") String chadaeGb,
                           @Param("gwamok") String gwamok,
                           @Param("aek") BigDecimal aek);

    int insertSjm0sm(@Param("corpGr") String corpGr,
                     @Param("trYmd") String trYmd,
                     @Param("fundCd") String fundCd,
                     @Param("moFundCd") String moFundCd,
                     @Param("bfilJwa") BigDecimal bfilJwa,
                     @Param("bfilAek") BigDecimal bfilAek,
                     @Param("sonik") BigDecimal sonik,
                     @Param("gbfilAek") BigDecimal gbfilAek,
                     @Param("gsonik") BigDecimal gsonik);
}
