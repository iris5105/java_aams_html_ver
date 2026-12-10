package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja990bAddDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bMasterDto;
import com.kfp.aams.domain.codemanagement.service.Ja990bService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja990bTests {

    @Autowired
    private Ja990bService ja990bService;

    @Test
    @DisplayName("Zero-Default: 회사그룹 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        assertThat(ja990bService.getMasterList(null)).isEmpty();
        assertThat(ja990bService.getMasterList("")).isEmpty();
        assertThat(ja990bService.getDetailList("2402", "")).isEmpty();
        assertThat(ja990bService.getAddCandidates("")).isEmpty();
    }

    @Test
    @DisplayName("매매처 마스터, 수수료 구간 디테일, 추가정보 후보 조회 검증")
    void testQueries() {
        List<Ja990bMasterDto> masters = ja990bService.getMasterList("2402");
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String ksdCd = masters.get(0).getKsdCd();
            List<Ja990bDetailDto> details = ja990bService.getDetailList("2402", ksdCd);
            assertThat(details).isNotNull();
        }
        List<Ja990bAddDto> candidates = ja990bService.getAddCandidates("2402");
        assertThat(candidates).isNotNull();
    }
}
