package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja990aT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT3Dto;
import com.kfp.aams.domain.codemanagement.service.Ja990aService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja990aTests {

    @Autowired
    private Ja990aService ja990aService;

    @Test
    @DisplayName("Tab1(회사별그룹코드) 마스터 및 디테일 조회 검증")
    void testT1MasterAndDetail() {
        List<Ja990aT1MasterDto> masters = ja990aService.getT1MasterList();
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String grCd = masters.get(0).getGrCd();
            List<Ja990aT1DetailDto> details = ja990aService.getT1DetailList(grCd);
            assertThat(details).isNotNull();
        }
    }

    @Test
    @DisplayName("Tab2(그룹코드) 마스터 및 디테일 조회 검증")
    void testT2MasterAndDetail() {
        List<Ja990aT2MasterDto> masters = ja990aService.getT2MasterList();
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String grCd = masters.get(0).getGrCd();
            List<Ja990aT2DetailDto> details = ja990aService.getT2DetailList(grCd);
            assertThat(details).isNotNull();
        }
    }

    @Test
    @DisplayName("Tab3(업종코드) 목록 조회 및 빈 파라미터 방어 검증")
    void testT3AndEmptyParam() {
        List<Ja990aT3Dto> list = ja990aService.getT3List();
        assertThat(list).isNotNull();
        assertThat(ja990aService.getT1DetailList("")).isEmpty();
        assertThat(ja990aService.getT2DetailList(null)).isEmpty();
    }
}
