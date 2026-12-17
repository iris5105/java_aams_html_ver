package com.kfp.aams.domain.differentialprofit.service;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.Szze170Dto;
import com.kfp.aams.domain.differentialprofit.mapper.Szze170Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * W_SZZE170 펀드기본정보 등록 서비스
 */
@Service
@RequiredArgsConstructor
public class Szze170Service {

    private static final List<String> DELETE_CASCADE_TABLES = List.of(
            "SZM0GI", "SKT0BN", "SKT5BN", "SZX0BS", "SKM0BT", "SKM5BT",
            "SZT0FD", "SZM0FD_EXCODE", "SZM1FD", "SZM0FD_JA", "SAT0BN", "SJM0SM_MC", "SJX0PF"
    );

    private static final List<String> FUND_CD_UPDATE_TABLES = List.of(
            "SZM0GI", "SZM0FD_EXCODE", "SZM1FD", "SZM0FD_JA", "SZX0BS",
            "SKM5BT", "SKM0BT", "SKT5BN", "SKT0BN", "SJM0SM_MC"
    );

    private final Szze170Mapper mapper;
    private final WorkDateService workDateService;

    @Transactional(readOnly = true)
    public List<Szze170Dto> getList(String corpGr) {
        String workDate = workDateService.getWorkDateOrDefault(corpGr);
        return mapper.selectList(corpGr, workDate);
    }

    @Transactional(readOnly = true)
    public Szze170Dto getNewRowDefaults(String corpGr, String seriesGb) {
        String workDate = workDateService.getWorkDateOrDefault(corpGr);
        LocalDate workDt = parseDate(workDate);
        long minCode = (long) (workDt.getYear() % 100) * 10000L;
        Long nextFundNum = mapper.selectMaxFundCdNum(corpGr, minCode);
        String nextFundCd = String.valueOf(nextFundNum != null ? nextFundNum : minCode + 10L);

        Integer sintakGigan = null;
        String bosuGb = "";
        Integer bosuGigan = null;

        if (seriesGb != null && !seriesGb.isBlank()) {
            Map<String, Object> seriesMap = mapper.selectSeriesDefaults(corpGr, seriesGb.trim());
            if (seriesMap != null) {
                Object sg = seriesMap.get("SINTAKGIGAN") != null ? seriesMap.get("SINTAKGIGAN") : seriesMap.get("sintakGigan");
                Object bg = seriesMap.get("BOSUGB") != null ? seriesMap.get("BOSUGB") : seriesMap.get("bosuGb");
                Object bg1 = seriesMap.get("BOSUGIGAN") != null ? seriesMap.get("BOSUGIGAN") : seriesMap.get("bosuGigan");
                if (sg instanceof Number n) sintakGigan = n.intValue();
                if (bg != null) bosuGb = String.valueOf(bg);
                if (bg1 instanceof Number n) bosuGigan = n.intValue();
            }
        }

        LocalDate bfGyul = workDt.minusDays(1);
        LocalDate afBosu = (bosuGigan != null && bosuGigan > 0) ? workDt.plusMonths(bosuGigan) : null;
        LocalDate afGyul = (sintakGigan != null && sintakGigan > 0) ? bfGyul.plusMonths(sintakGigan) : null;

        Szze170Dto dto = new Szze170Dto();
        dto.setCorpGr(corpGr);
        dto.setSeriesGb(seriesGb != null ? seriesGb : "");
        dto.setSintakGigan(sintakGigan);
        dto.setBosuGb(bosuGb);
        dto.setBosuGigan1(bosuGigan);
        dto.setFundCd(nextFundCd);
        dto.setOrigFundCd(nextFundCd);
        dto.setFstSeoljYmd(workDt.toString());
        dto.setBfBosuYmd1(workDt.toString());
        dto.setBfGyulYmd(bfGyul.toString());
        dto.setAfBosuYmd1(afBosu != null ? afBosu.toString() : null);
        dto.setAfGyulYmd(afGyul != null ? afGyul.toString() : null);
        dto.setGyulGi(1);
        dto.setUnitGb("1");
        dto.setMojaGb("1");
        dto.setKukjeGb("1");
        dto.setSangjGb("B");
        dto.setWitakGb("1");
        dto.setBosuinchulGb("2");
        dto.setFundSigaGb("Y");
        dto.setLowApply("2");
        dto.setSeoljG("1");
        dto.setSeoljT("1");
        dto.setHaejiG("1");
        dto.setHaejiT("1");
        dto.setHaejiG3("1");
        dto.setHaejiT3("1");
        dto.setSamuCd("80005");
        dto.setFundCurrency("KRW");
        dto.setRowProtect(0);
        dto.setPVisible(1);
        dto.setIsNew(true);
        dto.setRowStatus("C");
        return dto;
    }

    @Transactional(readOnly = true)
    public String getNextMcFundCd(String corpGr, String mcCode) {
        if (mcCode == null || mcCode.isBlank()) {
            return "";
        }
        String trimmed = mcCode.trim();
        Integer ascii = mapper.selectNextMcFundSuffixAscii(corpGr, trimmed);
        int code = (ascii == null || ascii == 48 || ascii == 0) ? 65 : ascii + 1;
        return trimmed.substring(0, trimmed.length() - 1) + (char) code;
    }

    @Transactional
    public int save(String corpGr, List<Szze170Dto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        String workDate = workDateService.getWorkDateOrDefault(corpGr);
        int changed = 0;

        for (Szze170Dto row : rows) {
            if (row == null) continue;
            row.setCorpGr(corpGr);

            boolean isDeleted = Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus());
            boolean isNew = Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus());
            boolean isUpdated = Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus());

            if (isDeleted) {
                if (!isNew) {
                    String targetFundCd = (row.getOrigFundCd() != null && !row.getOrigFundCd().isBlank())
                            ? row.getOrigFundCd() : row.getFundCd();
                    changed += mapper.deleteSzm0fd(corpGr, targetFundCd);
                    for (String table : DELETE_CASCADE_TABLES) {
                        mapper.deleteCascadeTable(table, corpGr, targetFundCd, workDate);
                    }
                    mapper.deleteSjm0smMcByMcCode(corpGr, targetFundCd);
                }
            } else if (isNew) {
                changed += mapper.insertSzm0fd(row);
                int ilsu = 0;
                if (row.getBfGyulYmd() != null && !row.getBfGyulYmd().isBlank()
                        && row.getAfGyulYmd() != null && !row.getAfGyulYmd().isBlank()) {
                    Integer days = mapper.selectDaysBetween(row.getBfGyulYmd(), row.getAfGyulYmd());
                    ilsu = days != null ? days : 0;
                }
                mapper.deleteSzm0gi(corpGr, row.getFundCd());
                if (row.getBfGyulYmd() != null && row.getAfGyulYmd() != null) {
                    mapper.insertSzm0gi(corpGr, row.getFundCd(), row.getBfGyulYmd(), row.getAfGyulYmd(), ilsu);
                }
                mapper.insertSzm0fdExcode(corpGr, row.getFundCd());
                mapper.insertSzm1fd(corpGr, row.getFundCd());
                mapper.insertSzm0fdJa(corpGr, row.getFundCd());
            } else if (isUpdated) {
                changed += mapper.updateSzm0fd(row);
                String oldCd = row.getOrigFundCd();
                String newCd = row.getFundCd();
                if (oldCd != null && newCd != null && !oldCd.equals(newCd)) {
                    for (String table : FUND_CD_UPDATE_TABLES) {
                        mapper.updateChildFundCd(table, corpGr, oldCd, newCd);
                    }
                }
            }
        }
        return changed;
    }

    private LocalDate parseDate(String value) {
        if (value == null || value.isBlank()) {
            return LocalDate.now();
        }
        String digits = value.replaceAll("[^0-9]", "");
        if (digits.length() >= 8) {
            return LocalDate.of(
                    Integer.parseInt(digits.substring(0, 4)),
                    Integer.parseInt(digits.substring(4, 6)),
                    Integer.parseInt(digits.substring(6, 8))
            );
        }
        return LocalDate.now();
    }
}
