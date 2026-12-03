package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * W_JA050 자가진단 및 결과조회 MyBatis Mapper
 */
@Mapper
public interface Ja050Mapper {

    List<Ja050MasterDto> selectMasterList(@Param("ymd") String ymd);

    List<Ja050MasterDto> selectCompletedCorps(@Param("ymd") String ymd);

    List<Ja050MasterDto> selectPendingCorps(@Param("ymd") String ymd);

    List<Map<String, Object>> selectErrList(@Param("corpGr") String corpGr);

    List<Map<String, Object>> selectGwamokList(@Param("corpGr") String corpGr);

    List<Ja050DetailDto> selectDetailList(@Param("corpGr") String corpGr,
                                          @Param("fundCd") String fundCd);

    List<Ja050DetailSubDto> selectDetailSubList(@Param("corpGr") String corpGr,
                                                @Param("fundCd") String fundCd,
                                                @Param("gwamok") String gwamok);

    List<Ja050SummaryDto> selectSummaryList(@Param("ymd") String ymd);

    String selectCorpHyunYmd(@Param("corpGr") String corpGr);

    List<Ja050PopupLedgerDto> selectPopupLedgerList(@Param("corpGr") String corpGr,
                                                    @Param("ymd") String ymd,
                                                    @Param("fundCd") String fundCd,
                                                    @Param("gwamok") String gwamok);

    void callSrAcPopup(Map<String, Object> params);

    List<Ja050PopupJournalDto> selectPopupJournalList(@Param("rtKey") String rtKey,
                                                      @Param("gwamok") String gwamok);

    List<Map<String, Object>> selectDiagnoseTargets(@Param("ymd") String ymd);

    void callSrJa050(Map<String, Object> params);

    int countCorpErrors(@Param("corpGr") String corpGr);
}
