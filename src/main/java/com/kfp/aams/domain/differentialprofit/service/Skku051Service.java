package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.Skku051Dto;
import com.kfp.aams.domain.differentialprofit.dto.Skku051SaveRequestDto;
import com.kfp.aams.domain.differentialprofit.mapper.Skku051Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_SKKU051 손익차등 종목별 상세현황 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Skku051Service {

    private final Skku051Mapper mapper;
    private final WorkDateService workDateService;

    public List<Skku051Dto> getList(String corpGr, String mcCode) {
        return mapper.selectList(corpGr, mcCode);
    }

    @Transactional
    public boolean save(Skku051SaveRequestDto req, String corpGr) {
        if (req == null) {
            return false;
        }
        String mcCode = req.getMcCode();
        if (req.getRows() != null) {
            for (Skku051Dto row : req.getRows()) {
                if (row == null) continue;
                boolean isUpdated = Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus());
                if (isUpdated) {
                    row.setCorpGr(corpGr);
                    if (row.getMcCode() == null || row.getMcCode().isBlank()) {
                        row.setMcCode(mcCode);
                    }
                    mapper.updateRow(row);
                }
            }
        }

        if (mcCode == null || mcCode.isBlank()) {
            return false;
        }

        // w_skku051.srw wue_update: 조건 충족 행에 대해 SR_SKKP010_950_COM_JM 호출
        String workDate8 = digitsOnly(workDateService.getWorkDateOrDefault(corpGr));
        List<Skku051Dto> currentRows = mapper.selectList(corpGr, mcCode);
        boolean called = false;
        for (Skku051Dto row : currentRows) {
            String ymd8 = digitsOnly(row.getYmd());
            String medo8 = digitsOnly(row.getMedoYmd());
            String inchul8 = digitsOnly(row.getInchulYmd());
            if (ymd8.length() == 8 && medo8.length() == 8 && inchul8.length() == 8 && workDate8.length() == 8) {
                if (workDate8.compareTo(medo8) >= 0 && workDate8.compareTo(inchul8) <= 0
                        && ymd8.compareTo(medo8) >= 0 && ymd8.compareTo(inchul8) <= 0) {
                    Map<String, Object> spParams = new HashMap<>();
                    spParams.put("corpGr", corpGr);
                    spParams.put("ymd", ymd8);
                    spParams.put("mcCode", row.getMcCode());
                    spParams.put("currency", "KRW");
                    spParams.put("overPer", 999);
                    spParams.put("medoYmd", medo8);
                    spParams.put("retMsg", null);
                    mapper.callComJmProcedure(spParams);
                    called = true;
                }
            }
        }
        return called;
    }

    private String digitsOnly(String val) {
        return val != null ? val.replaceAll("[^0-9]", "") : "";
    }
}
