package com.kfp.aams;

import com.kfp.aams.domain.codemanagement.dto.KsdcodeDetailDto;
import com.kfp.aams.domain.codemanagement.dto.KsdcodeMasterDto;
import com.kfp.aams.domain.codemanagement.service.KsdcodeService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class KsdcodeTests {

    @Autowired
    private KsdcodeService ksdcodeService;

    @Test
    @DisplayName("예탁원 코드 마스터 및 디테일 조회 검증")
    void testMasterAndDetail() {
        List<KsdcodeMasterDto> masters = ksdcodeService.getMasterList();
        assertThat(masters).isNotNull();
        if (!masters.isEmpty()) {
            String grCd = masters.get(0).getGrCd();
            List<KsdcodeDetailDto> details = ksdcodeService.getDetailList(grCd);
            assertThat(details).isNotNull();
        }
    }

    @Test
    @DisplayName("K01(차입상대방 포함) 디테일 조회 및 빈 파라미터 방어 검증")
    void testK01AndEmptyParam() {
        List<KsdcodeDetailDto> k01Details = ksdcodeService.getDetailList("K01");
        assertThat(k01Details).isNotNull();
        assertThat(ksdcodeService.getDetailList("")).isEmpty();
        assertThat(ksdcodeService.getDetailList(null)).isEmpty();
    }
}
