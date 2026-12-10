package com.kfp.aams.domain.codemanagement.mapper;

import com.kfp.aams.domain.codemanagement.dto.Ja990eT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT3Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface Ja990eMapper {

    List<Ja990eT1MasterDto> selectT1MasterList();

    List<Ja990eT1DetailDto> selectT1DetailList(@Param("gwamok") String gwamok);

    List<Ja990eT2MasterDto> selectT2MasterList();

    List<Ja990eT2DetailDto> selectT2DetailList(@Param("pgmId") String pgmId);

    List<Ja990eT3Dto> selectT3List();

    // 합산계정 재생성용 조회
    List<Map<String, Object>> selectRebuildTargetsCase1();
    List<Map<String, Object>> selectRebuildTargetsB0421();
    List<Map<String, Object>> selectRebuildTargetsB0422Part1();
    List<Map<String, Object>> selectRebuildTargetsB0422Part2();

    // 계정과목 코드 변경 시 연쇄 업데이트 (u_ja990e_t1::updateend)
    int updateSkt5bgGwamok(@Param("oldGwamok") String oldGwamok, @Param("newGwamok") String newGwamok);
    int updateSzx0bzGwamok(@Param("oldGwamok") String oldGwamok, @Param("newGwamok") String newGwamok);
    int updateSzx0ccHabGwamok(@Param("oldGwamok") String oldGwamok, @Param("newGwamok") String newGwamok);
    int updateSzx0ckGwamok(@Param("oldGwamok") String oldGwamok, @Param("newGwamok") String newGwamok);
    int updateSzx0gaGwamok(@Param("oldGwamok") String oldGwamok, @Param("newGwamok") String newGwamok);
    int updateSzx0weGwamok(@Param("oldGwamok") String oldGwamok, @Param("newGwamok") String newGwamok);
}
