package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja990mDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990mMasterDto;
import com.kfp.aams.domain.codemanagement.service.Ja990mService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja990mTests {

    @Autowired
    private Ja990mService ja990mService;

    @Test
    @DisplayName("Zero-Default: 회사그룹 또는 매매처 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        assertThat(ja990mService.getMasterList(null)).isEmpty();
        assertThat(ja990mService.getMasterList("")).isEmpty();
        assertThat(ja990mService.getDetailList("2402", "")).isEmpty();
    }

    @Test
    @DisplayName("선물/옵션 매매처 마스터 및 수수료율 구간 디테일 조회 검증")
    void testMasterAndDetail() {
        List<Ja990mMasterDto> masters = ja990mService.getMasterList("2402");
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String trCoCd = masters.get(0).getTrCoCd();
            List<Ja990mDetailDto> details = ja990mService.getDetailList("2402", trCoCd);
            assertThat(details).isNotNull();
        }
    }
}
