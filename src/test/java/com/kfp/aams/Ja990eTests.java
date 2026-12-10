package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja990eT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT3Dto;
import com.kfp.aams.domain.codemanagement.service.Ja990eService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja990eTests {

    @Autowired
    private Ja990eService ja990eService;

    @Test
    @DisplayName("Tab1(계정관리) 마스터, 디테일 및 합계계정 재구성 조회 검증")
    void testT1MasterDetailAndRebuildSum() {
        List<Ja990eT1MasterDto> masters = ja990eService.getT1MasterList();
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String gwamok = masters.get(0).getGwamok();
            List<Ja990eT1DetailDto> details = ja990eService.getT1DetailList(gwamok);
            assertThat(details).isNotNull();
        }

        List<Ja990eT1DetailDto> rebuildB0101 = ja990eService.buildRebuildSumList("B0101");
        assertThat(rebuildB0101).isNotNull();
        List<Ja990eT1DetailDto> rebuildD0101 = ja990eService.buildRebuildSumList("D0101");
        assertThat(rebuildD0101).isNotNull();
    }

    @Test
    @DisplayName("Tab2(보고서별 계정과목) 마스터 및 디테일 조회 검증")
    void testT2MasterAndDetail() {
        List<Ja990eT2MasterDto> masters = ja990eService.getT2MasterList();
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String pgmId = masters.get(0).getPgmId();
            List<Ja990eT2DetailDto> details = ja990eService.getT2DetailList(pgmId);
            assertThat(details).isNotNull();
        }
    }

    @Test
    @DisplayName("Tab3(분개유형용계정그룹) 목록 조회 및 빈 파라미터 방어 검증")
    void testT3AndEmptyParam() {
        List<Ja990eT3Dto> list = ja990eService.getT3List();
        assertThat(list).isNotNull();
        assertThat(ja990eService.getT1DetailList("")).isEmpty();
        assertThat(ja990eService.getT2DetailList(null)).isEmpty();
        assertThat(ja990eService.buildRebuildSumList("")).isEmpty();
    }
}
