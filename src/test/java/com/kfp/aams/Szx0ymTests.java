package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.Szx0ymDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Szx0ymMasterDto;
import com.kfp.aams.domain.codemanagement.service.Szx0ymService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class Szx0ymTests {

    @Autowired
    private Szx0ymService szx0ymService;

    @Test
    @DisplayName("년월관리 마스터 및 디테일 조회 검증")
    void testMasterAndDetail() {
        List<Szx0ymMasterDto> masters = szx0ymService.getMasterList();
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String ymdGb = masters.get(0).getYmdGb();
            List<Szx0ymDetailDto> details = szx0ymService.getDetailList(ymdGb);
            assertThat(details).isNotNull();
        }
        assertThat(szx0ymService.getDetailList("")).isEmpty();
        assertThat(szx0ymService.getDetailList(null)).isEmpty();
    }
}
