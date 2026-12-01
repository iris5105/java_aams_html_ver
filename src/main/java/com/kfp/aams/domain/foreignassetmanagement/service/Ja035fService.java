package com.kfp.aams.domain.foreignassetmanagement.service;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035fDto;
import com.kfp.aams.domain.foreignassetmanagement.mapper.Ja035fMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA035F 해외주식 종목변경 등록 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja035fService {

    private final Ja035fMapper mapper;

    @Transactional(readOnly = true)
    public List<Ja035fDto> getList(String corpGr, String ymd, String trCd, String rcd, String currency) {
        List<Ja035fDto> list = mapper.selectList(corpGr, ymd, trCd);

        // w_ja035f.srw dw_list::retrieveend: 변경전종목(rcd)이 선택되어 있으면 SYM0YZ 보유내역을 생성하여 추가
        if (rcd != null && !rcd.isBlank()) {
            List<Ja035fDto> symList = mapper.selectSym0yzForChange(corpGr, ymd, rcd.trim(), currency);
            long seq = 0L;
            for (Ja035fDto row : list) {
                if (row.getTrSeq() != null && row.getTrSeq() > seq) {
                    seq = row.getTrSeq();
                }
            }
            for (Ja035fDto item : symList) {
                seq++;
                item.setCorpGr(corpGr);
                item.setPVisible(1);
                item.setTrYmd(ymd);
                item.setTrCd(trCd);
                item.setTrSeq(seq);
                item.setHwakjYmd(ymd);
                item.setPyungaJoin(mapper.selectNextPyungaJoin(ymd));
                item.setEndTrCd(trCd);
                item.setBsType(0L);
                item.setIsNew(true);
                item.setRowStatus("C");
                list.add(item);
            }
        }
        return list;
    }

    @Transactional(readOnly = true)
    public List<String> getHighlightDates(String corpGr) {
        return mapper.selectHighlightDates(corpGr);
    }

    @Transactional(readOnly = true)
    public List<String> getPastTrCds(String corpGr, String ymd) {
        return mapper.selectPastTrCds(corpGr, ymd);
    }

    @Transactional(readOnly = true)
    public String nextPyungaJoin(String ymd) {
        return mapper.selectNextPyungaJoin(ymd);
    }

    @Transactional
    public int save(String corpGr, String ymd, String trCd, List<Ja035fDto> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }

        int changed = 0;
        Long maxSeq = mapper.selectMaxTrSeq(corpGr, ymd, trCd);
        if (maxSeq == null) {
            maxSeq = 0L;
        }

        for (Ja035fDto row : rows) {
            if (row == null) continue;
            row.setCorpGr(corpGr);
            if (row.getTrYmd() == null || row.getTrYmd().isBlank()) {
                row.setTrYmd(ymd);
            }
            if (row.getTrCd() == null || row.getTrCd().isBlank()) {
                row.setTrCd(trCd);
            }

            boolean isDeleted = Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus());
            boolean isNew = Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus());
            boolean isUpdated = Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus());

            if (isDeleted) {
                if (!isNew) {
                    changed += mapper.deleteSyt0yg(row);
                }
            } else if (isNew) {
                if (row.getTrSeq() == null || row.getTrSeq() <= 0) {
                    maxSeq++;
                    row.setTrSeq(maxSeq);
                } else if (row.getTrSeq() > maxSeq) {
                    maxSeq = row.getTrSeq();
                }
                if (row.getPyungaJoin() == null || row.getPyungaJoin().isBlank()) {
                    row.setPyungaJoin(mapper.selectNextPyungaJoin(row.getTrYmd()));
                }
                if (row.getBsType() == null) {
                    row.setBsType(0L);
                }
                if (row.getEndTrCd() == null || row.getEndTrCd().isBlank()) {
                    row.setEndTrCd(trCd);
                }
                changed += mapper.insertSyt0yg(row);
            } else if (isUpdated) {
                changed += mapper.updateSyt0yg(row);
            }
        }
        return changed;
    }
}
