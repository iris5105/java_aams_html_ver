package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja990kDto;
import com.kfp.aams.domain.codemanagement.service.Ja990kService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja990kTests {

    @Autowired
    private Ja990kService ja990kService;

    @Test
    @DisplayName("Zero-Default: 필수 파라미터 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        assertThat(ja990kService.getList(null)).isEmpty();
        assertThat(ja990kService.getList("")).isEmpty();
    }

    @Test
    @DisplayName("d_ja990k1 MyBatis 마스터 조회 검증")
    void testSelectList() {
        List<Ja990kDto> list = ja990kService.getList("2402");
        assertThat(list).isNotNull();
    }

    @Test
    @DisplayName("선물/옵션 메타 자동계산 검증")
    void testResolveMeta() {
        Map<String, Object> meta = ja990kService.resolveMeta(
                "2402",
                "lsyYmd",
                "1",
                "01",
                LocalDate.of(2026, 12, 10),
                null,
                BigDecimal.valueOf(250000L),
                null
        );
        assertThat(meta).isNotEmpty();
        assertThat(meta.get("unitAek")).isEqualTo(BigDecimal.valueOf(250000L));
    }
}
