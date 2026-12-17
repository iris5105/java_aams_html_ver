package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Ja990hBondDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hBondTypeDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hPeriodDto;
import com.kfp.aams.domain.codemanagement.service.Ja990hService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Ja990hTests {

    @Autowired
    private Ja990hService ja990hService;

    @Test
    @DisplayName("Zero-Default: 필수 파라미터 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        assertThat(ja990hService.getBondList(null, null)).isEmpty();
        assertThat(ja990hService.getPeriodList(null, null, null)).isEmpty();
        assertThat(ja990hService.getBondTypes(null)).isEmpty();
    }

    @Test
    @DisplayName("d_ja990h_t1a 채권종목 마스터 조회 검증")
    void testBondListQuery() {
        List<Ja990hBondDto> list = ja990hService.getBondList("2402", "1");
        assertThat(list).isNotNull();
    }

    @Test
    @DisplayName("d_scj0ig 이자구간 상세 조회 검증")
    void testPeriodListQuery() {
        List<Ja990hPeriodDto> list = ja990hService.getPeriodList("2402", "NON_EXIST_JM", BigDecimal.ONE);
        assertThat(list).isNotNull();
    }

    @Test
    @DisplayName("d_ja990h_t2 채권종류 조회 검증")
    void testBondTypesQuery() {
        List<Ja990hBondTypeDto> list = ja990hService.getBondTypes("1");
        assertThat(list).isNotNull();
    }

    @Test
    @DisplayName("AAMS.SR_BOND_CALC 단가 시뮬레이션 호출 검증")
    void testCalcBondDanga() {
        var res = ja990hService.calcBondDanga(
                "2402",
                java.time.LocalDate.of(2026, 12, 10),
                "KR6462021D64",
                BigDecimal.valueOf(100000000L),
                BigDecimal.valueOf(10000L),
                BigDecimal.valueOf(100000000L)
        );
        assertThat(res).isNotNull();
        System.out.println("Danga Result: " + res);
    }
}
