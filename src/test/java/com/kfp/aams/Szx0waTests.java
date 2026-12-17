package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Szx0waDto;
import com.kfp.aams.domain.codemanagement.service.Szx0waService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Szx0waTests {

    @Autowired
    private Szx0waService szx0waService;

    @Test
    @DisplayName("국가코드 목록(d_szx0wa) MyBatis 조회 검증")
    void testSelectList() {
        List<Szx0waDto> list = szx0waService.getList();
        assertThat(list).isNotNull();
    }
}
