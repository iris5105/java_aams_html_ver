package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Sjm0scDto;
import com.kfp.aams.domain.codemanagement.service.Sjm0scService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Sjm0scTests {

    @Autowired
    private Sjm0scService sjm0scService;

    @Test
    @DisplayName("Zero-Default: 필수 파라미터 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        assertThat(sjm0scService.getList(null)).isEmpty();
        assertThat(sjm0scService.getList("")).isEmpty();
    }

    @Test
    @DisplayName("d_sjm0sc MyBatis 마스터 조회 검증")
    void testSelectList() {
        List<Sjm0scDto> list = sjm0scService.getList("2402");
        assertThat(list).isNotNull();
    }

    @Test
    @DisplayName("타사코드별 종목코드 자동 채번 검증")
    void testGetNextCode() {
        Map<String, Object> next = sjm0scService.getNextCode("2402", "123");
        assertThat(next).containsKeys("seqNo", "tasaJmCd");
        assertThat(String.valueOf(next.get("tasaJmCd"))).startsWith("KR500123");
    }
}
