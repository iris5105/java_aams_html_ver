package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja030gDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja030gMasterDto;
import com.kfp.aams.domain.codemanagement.service.Ja030gService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja030gTests {

    @Autowired
    private Ja030gService ja030gService;

    @Test
    @DisplayName("Zero-Default: 필수 파라미터 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        List<Ja030gMasterDto> master = ja030gService.getMasterList(null, null, null);
        assertThat(master).isEmpty();

        List<Ja030gDetailDto> detail = ja030gService.getDetailList(null, null, null);
        assertThat(detail).isEmpty();
    }

    @Test
    @DisplayName("d_ja030g1 MyBatis 마스터 조회 검증")
    void testMasterQuery() {
        List<Ja030gMasterDto> list = ja030gService.getMasterList("2402", "%", LocalDate.of(2026, 1, 1));
        assertThat(list).isNotNull();
    }

    @Test
    @DisplayName("d_shj0ig QueryDSL 상세 조회 검증")
    void testDetailQuery() {
        List<Ja030gDetailDto> list = ja030gService.getDetailList("2402", "NON_EXIST_JM", BigDecimal.ONE);
        assertThat(list).isNotNull();
    }
}
