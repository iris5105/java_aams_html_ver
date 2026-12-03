package com.kfp.aams.domain.usportfoliomodel.mapper;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fDetailDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fMasterDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA050F MyBatis Mapper
 */
@Mapper
public interface Ja050fMapper {

    List<Ja050fMasterDto> selectMasterList();

    List<Ja050fDetailDto> selectDetailList(@Param("chkNo") String chkNo);

    int insertMaster(Ja050fMasterDto row);

    int updateMaster(Ja050fMasterDto row);

    int deleteMaster(Ja050fMasterDto row);

    int insertDetail(Ja050fDetailDto row);

    int updateDetail(Ja050fDetailDto row);

    int deleteDetail(Ja050fDetailDto row);
}
