package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Syx2mmDto;
import com.kfp.aams.domain.codemanagement.service.Syx2mmService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Syx2mmTests {

    @Autowired
    private Syx2mmService syx2mmService;

    @Test
    @DisplayName("Zero-Default: 회사그룹 누락 시 빈 목록 반환")
    void testNoDefaultFallback() {
        assertThat(syx2mmService.getList(null)).isEmpty();
        assertThat(syx2mmService.getList("")).isEmpty();
    }

    @Test
    @DisplayName("해외보관처 목록(d_syx2mm) MyBatis 조회 검증")
    void testSelectList() {
        List<Syx2mmDto> list = syx2mmService.getList("2402");
        assertThat(list).isNotNull();
    }
}
