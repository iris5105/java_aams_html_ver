package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Szze170Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_SZZE170 펀드기본정보 등록 MyBatis 매퍼
 */
@Mapper
public interface Szze170Mapper {

    List<Szze170Dto> selectList(@Param("corpGr") String corpGr,
                                @Param("workDate") String workDate);

    Long selectMaxFundCdNum(@Param("corpGr") String corpGr,
                            @Param("minCode") long minCode);

    Map<String, Object> selectSeriesDefaults(@Param("corpGr") String corpGr,
                                             @Param("seriesGb") String seriesGb);

    Integer selectNextMcFundSuffixAscii(@Param("corpGr") String corpGr,
                                        @Param("mcCode") String mcCode);

    Integer selectDaysBetween(@Param("fromYmd") String fromYmd,
                              @Param("toYmd") String toYmd);

    int insertSzm0fd(Szze170Dto dto);

    int updateSzm0fd(Szze170Dto dto);

    int deleteSzm0fd(@Param("corpGr") String corpGr,
                     @Param("fundCd") String fundCd);

    // 신규 등록 후 연관 테이블 생성 (w_szze170.srw updateend)
    int deleteSzm0gi(@Param("corpGr") String corpGr, @Param("fundCd") String fundCd);
    int insertSzm0gi(@Param("corpGr") String corpGr,
                     @Param("fundCd") String fundCd,
                     @Param("bfGyulYmd") String bfGyulYmd,
                     @Param("afGyulYmd") String afGyulYmd,
                     @Param("ilsu") int ilsu);
    int insertSzm0fdExcode(@Param("corpGr") String corpGr, @Param("fundCd") String fundCd);
    int insertSzm1fd(@Param("corpGr") String corpGr, @Param("fundCd") String fundCd);
    int insertSzm0fdJa(@Param("corpGr") String corpGr, @Param("fundCd") String fundCd);

    // 삭제 시 연관 테이블 정리 (w_szze170.srw updateend)
    int deleteCascadeTable(@Param("tableName") String tableName,
                           @Param("corpGr") String corpGr,
                           @Param("fundCd") String fundCd,
                           @Param("ymd") String ymd);

    int deleteSjm0smMcByMcCode(@Param("corpGr") String corpGr, @Param("mcCode") String mcCode);

    // fund_cd 변경 시 연관 테이블 동기화
    int updateChildFundCd(@Param("tableName") String tableName,
                          @Param("corpGr") String corpGr,
                          @Param("oldFundCd") String oldFundCd,
                          @Param("newFundCd") String newFundCd);
}
