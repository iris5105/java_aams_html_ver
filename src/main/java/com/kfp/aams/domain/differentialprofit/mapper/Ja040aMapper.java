package com.kfp.aams.domain.differentialprofit.mapper;

import com.kfp.aams.domain.differentialprofit.dto.Ja040aAbovePopupDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040aDetailDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040aMasterDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040aPrepanDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA040A 손익차등 우선배당율 관리 MyBatis 매퍼
 */
@Mapper
public interface Ja040aMapper {

    List<Ja040aMasterDto> selectMasterList(@Param("corpGr") String corpGr);

    List<Ja040aDetailDto> selectDetailList(@Param("corpGr") String corpGr,
                                           @Param("mcCode") String mcCode);

    List<Ja040aPrepanDto> selectPrepanList(@Param("corpGr") String corpGr,
                                           @Param("mcCode") String mcCode);

    List<Ja040aAbovePopupDto> selectAbovePopupList(@Param("aboveGb") String aboveGb);

    int insertMaster(Ja040aMasterDto dto);

    int updateMaster(Ja040aMasterDto dto);

    int deleteMaster(@Param("corpGr") String corpGr,
                     @Param("fundCd") String fundCd,
                     @Param("mcCode") String mcCode);

    int insertDetail(Ja040aDetailDto dto);

    int updateDetail(Ja040aDetailDto dto);

    int deleteDetail(@Param("corpGr") String corpGr,
                     @Param("mcCode") String mcCode,
                     @Param("jekyoYmd") String jekyoYmd);

    int insertPrepan(Ja040aPrepanDto dto);

    int updatePrepan(Ja040aPrepanDto dto);

    int deletePrepan(@Param("corpGr") String corpGr,
                     @Param("fundCd") String fundCd,
                     @Param("mcCode") String mcCode,
                     @Param("jekyoYmd") String jekyoYmd);
}
