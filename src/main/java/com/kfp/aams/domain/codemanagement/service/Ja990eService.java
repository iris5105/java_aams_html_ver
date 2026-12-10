package com.kfp.aams.domain.codemanagement.service;

import com.kfp.aams.domain.codemanagement.dto.Ja990eSaveRequestDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT3Dto;
import com.kfp.aams.domain.codemanagement.entity.Szx0cc;
import com.kfp.aams.domain.codemanagement.entity.Szx0ccId;
import com.kfp.aams.domain.codemanagement.entity.Szx0gg;
import com.kfp.aams.domain.codemanagement.entity.Szx0ggId;
import com.kfp.aams.domain.codemanagement.entity.Szx0gm;
import com.kfp.aams.domain.codemanagement.entity.Szx0we;
import com.kfp.aams.domain.codemanagement.entity.Szx0weId;
import com.kfp.aams.domain.codemanagement.mapper.Ja990eMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * W_JA990E (계정과목 및 보고서별 계정 등록) 서비스
 */
@Service
@RequiredArgsConstructor
public class Ja990eService {

    private static final Set<String> REBUILD_GROUP1 = Set.of("B0101", "D0101", "D0204", "D0205", "D0206");

    private final Ja990eMapper ja990eMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Ja990eT1MasterDto> getT1MasterList() {
        return ja990eMapper.selectT1MasterList();
    }

    @Transactional(readOnly = true)
    public List<Ja990eT1DetailDto> getT1DetailList(String gwamok) {
        if (!StringUtils.hasText(gwamok)) {
            return List.of();
        }
        return ja990eMapper.selectT1DetailList(gwamok.trim());
    }

    @Transactional(readOnly = true)
    public List<Ja990eT2MasterDto> getT2MasterList() {
        return ja990eMapper.selectT2MasterList();
    }

    @Transactional(readOnly = true)
    public List<Ja990eT2DetailDto> getT2DetailList(String pgmId) {
        if (!StringUtils.hasText(pgmId)) {
            return List.of();
        }
        return ja990eMapper.selectT2DetailList(pgmId.trim());
    }

    @Transactional(readOnly = true)
    public List<Ja990eT3Dto> getT3List() {
        return ja990eMapper.selectT3List();
    }

    /**
     * u_ja990e_t1::doubleclicked - 합산계정 재생성 목록 계산
     */
    @Transactional(readOnly = true)
    public List<Ja990eT1DetailDto> buildRebuildSumList(String targetGwamok) {
        if (!StringUtils.hasText(targetGwamok)) {
            return List.of();
        }
        String g = targetGwamok.trim().toUpperCase();
        List<Ja990eT1DetailDto> result = new ArrayList<>();

        if (REBUILD_GROUP1.contains(g)) {
            List<Map<String, Object>> rows = ja990eMapper.selectRebuildTargetsCase1();
            for (Map<String, Object> row : rows) {
                String c1 = str(row.get("GWAMOK"), row.get("gwamok"));
                String nm = str(row.get("GWAMOKFNM"), row.get("gwamokFnm"));
                String gb = str(row.get("GWAMOKGB"), row.get("gwamokGb"));
                String tax = str(row.get("TAXGB"), row.get("taxGb"));

                if ("B0101".equals(g) || "D0101".equals(g)) {
                    if ("9".equals(gb) && ("1".equals(tax) || "2".equals(tax))
                            && !"A0251".equals(c1) && !"A02C4".equals(c1)) {
                        result.add(newSumItem(g, c1, nm, 1));
                    }
                } else if (("D0204".equals(g) || "D0206".equals(g)) && "1".equals(tax)
                        || ("D0205".equals(g) && "2".equals(tax))) {
                    result.add(newSumItem(g, c1, nm, "4".equals(gb) ? -1 : 1));
                }
            }
            if ("B0101".equals(g) || "D0101".equals(g)) {
                result.add(newSumItem(g, "10000", null, 1));
                result.add(newSumItem(g, "20000", null, -1));
            } else if ("D0205".equals(g)) {
                result.add(newSumItem(g, "A0251", null, -1));
                result.add(newSumItem(g, "A02C4", null, -1));
            } else if ("D0206".equals(g)) {
                result.add(newSumItem(g, "D0211", null, 1));
            }
        } else if ("B0421".equals(g)) {
            for (Map<String, Object> row : ja990eMapper.selectRebuildTargetsB0421()) {
                String c1 = str(row.get("GWAMOK"), row.get("gwamok"));
                String nm = str(row.get("GWAMOKFNM"), row.get("gwamokFnm"));
                String gb = str(row.get("GWAMOKGB"), row.get("gwamokGb"));
                result.add(newSumItem(g, c1, nm, "4".equals(gb) ? -1 : 1));
            }
        } else if ("B0422".equals(g)) {
            for (Map<String, Object> row : ja990eMapper.selectRebuildTargetsB0422Part1()) {
                String c1 = str(row.get("GWAMOK"), row.get("gwamok"));
                String nm = str(row.get("GWAMOKFNM"), row.get("gwamokFnm"));
                String gb = str(row.get("GWAMOKGB"), row.get("gwamokGb"));
                result.add(newSumItem(g, c1, nm, "4".equals(gb) ? -1 : 1));
            }
            for (Map<String, Object> row : ja990eMapper.selectRebuildTargetsB0422Part2()) {
                String c1 = str(row.get("GWAMOK"), row.get("gwamok"));
                String nm = str(row.get("GWAMOKFNM"), row.get("gwamokFnm"));
                result.add(newSumItem(g, c1, nm, 1));
            }
        }
        return result;
    }

    private Ja990eT1DetailDto newSumItem(String parentGwamok, String habGwamok, String xxGwamok, int yonsan) {
        Ja990eT1DetailDto dto = new Ja990eT1DetailDto();
        dto.setSzx0gmGwamok(parentGwamok);
        dto.setGwamok(habGwamok);
        dto.setXxGwamok(xxGwamok);
        dto.setYonsan(BigDecimal.valueOf(yonsan));
        dto.setIsNew(true);
        dto.setRowStatus("C");
        return dto;
    }

    @Transactional
    public int save(Ja990eSaveRequestDto req) {
        if (req == null || !StringUtils.hasText(req.getTabType())) {
            return 0;
        }
        int count = 0;
        switch (req.getTabType().trim().toUpperCase()) {
            case "T1" -> {
                count += saveT1Masters(req.getT1Masters());
                count += saveT1Details(req.getT1Details());
            }
            case "T2" -> count += saveT2Details(req.getT2Details());
            case "T3" -> count += saveT3Rows(req.getT3Rows());
            default -> throw new IllegalArgumentException("지원하지 않는 탭 구분입니다: " + req.getTabType());
        }
        em.flush();
        return count;
    }

    private int saveT1Masters(List<Ja990eT1MasterDto> rows) {
        if (rows == null || rows.isEmpty()) return 0;
        int count = 0;

        for (Ja990eT1MasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String target = firstNonBlank(dto.getOrigGwamok(), dto.getGwamok());
                if (StringUtils.hasText(target)) {
                    Szx0gm existing = em.find(Szx0gm.class, target.trim());
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990eT1MasterDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) continue;
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) continue;

            String gwamok = trimOrNull(dto.getGwamok());
            if (!StringUtils.hasText(gwamok)) {
                throw new IllegalArgumentException("계정과목은 필수입니다.");
            }
            gwamok = gwamok.toUpperCase();

            String orig = trimOrNull(dto.getOrigGwamok());
            if (!isNew && StringUtils.hasText(orig) && !orig.equalsIgnoreCase(gwamok)) {
                Szx0gm oldEntity = em.find(Szx0gm.class, orig);
                if (oldEntity != null) {
                    em.remove(oldEntity);
                }
                ja990eMapper.updateSkt5bgGwamok(orig, gwamok);
                ja990eMapper.updateSzx0bzGwamok(orig, gwamok);
                ja990eMapper.updateSzx0ccHabGwamok(orig, gwamok);
                ja990eMapper.updateSzx0ckGwamok(orig, gwamok);
                ja990eMapper.updateSzx0gaGwamok(orig, gwamok);
                ja990eMapper.updateSzx0weGwamok(orig, gwamok);
            }

            Szx0gm entity = em.find(Szx0gm.class, gwamok);
            if (entity == null) {
                entity = new Szx0gm();
                entity.setGwamok(gwamok);
                applyT1MasterFields(entity, dto);
                em.persist(entity);
            } else {
                applyT1MasterFields(entity, dto);
            }
            count++;
        }
        return count;
    }

    private void applyT1MasterFields(Szx0gm entity, Ja990eT1MasterDto dto) {
        entity.setGwamokFnm(trimToNull(dto.getGwamokFnm()));
        entity.setGwamokNm(trimToNull(dto.getGwamokNm()));
        entity.setGwamokEnm(trimToNull(dto.getGwamokEnm()));
        entity.setGwamokGb(trimToNull(dto.getGwamokGb()));
        entity.setTaxGb(trimToNull(dto.getTaxGb()));
        entity.setInpGb(trimToNull(dto.getInpGb()));
        entity.setKrwFormat(StringUtils.hasText(dto.getKrwFormat()) ? dto.getKrwFormat().trim() : "#,###");
        entity.setNumFormat(StringUtils.hasText(dto.getNumFormat()) ? dto.getNumFormat().trim() : "#,###.##");
        entity.setGwamokGg(trimToNull(dto.getGwamokGg()));
        entity.setJasan(StringUtils.hasText(dto.getJasan()) ? dto.getJasan().trim().toUpperCase() : null);
    }

    private int saveT1Details(List<Ja990eT1DetailDto> rows) {
        if (rows == null || rows.isEmpty()) return 0;
        int count = 0;

        for (Ja990eT1DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String g = firstNonBlank(dto.getOrigSzx0gmGwamok(), dto.getSzx0gmGwamok());
                String h = firstNonBlank(dto.getOrigGwamok(), dto.getGwamok());
                if (StringUtils.hasText(g) && StringUtils.hasText(h)) {
                    Szx0cc existing = em.find(Szx0cc.class, new Szx0ccId(g.trim(), h.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990eT1DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) continue;
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) continue;

            String parentG = trimOrNull(dto.getSzx0gmGwamok());
            String habG = trimOrNull(dto.getGwamok());
            if (!StringUtils.hasText(parentG) || !StringUtils.hasText(habG)) {
                throw new IllegalArgumentException("계정과목과 합산계정은 필수입니다.");
            }
            parentG = parentG.toUpperCase();
            habG = habG.toUpperCase();

            String origG = trimOrNull(dto.getOrigSzx0gmGwamok());
            String origH = trimOrNull(dto.getOrigGwamok());
            if (!isNew && StringUtils.hasText(origG) && StringUtils.hasText(origH)
                    && (!origG.equalsIgnoreCase(parentG) || !origH.equalsIgnoreCase(habG))) {
                Szx0cc oldEntity = em.find(Szx0cc.class, new Szx0ccId(origG, origH));
                if (oldEntity != null) em.remove(oldEntity);
            }

            Szx0ccId pk = new Szx0ccId(parentG, habG);
            Szx0cc entity = em.find(Szx0cc.class, pk);
            BigDecimal yonsan = dto.getYonsan() != null ? dto.getYonsan() : BigDecimal.ONE;
            if (entity == null) {
                entity = new Szx0cc(parentG, habG, yonsan);
                em.persist(entity);
            } else {
                entity.setYonsan(yonsan);
            }
            count++;
        }
        return count;
    }

    private int saveT2Details(List<Ja990eT2DetailDto> rows) {
        if (rows == null || rows.isEmpty()) return 0;
        int count = 0;

        for (Ja990eT2DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String p = firstNonBlank(dto.getOrigPgmId(), dto.getPgmId());
                BigDecimal s = dto.getOrigSeqNo() != null ? dto.getOrigSeqNo() : dto.getSeqNo();
                String g = firstNonBlank(dto.getOrigGwamok(), dto.getGwamok());
                if (StringUtils.hasText(p) && s != null && StringUtils.hasText(g)) {
                    Szx0we existing = em.find(Szx0we.class, new Szx0weId(p.trim(), s, g.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990eT2DetailDto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) continue;
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) continue;

            String pgmId = trimOrNull(dto.getPgmId());
            BigDecimal seqNo = dto.getSeqNo();
            String gwamok = trimOrNull(dto.getGwamok());
            if (!StringUtils.hasText(pgmId) || seqNo == null || !StringUtils.hasText(gwamok)) {
                throw new IllegalArgumentException("프로그램, No, 계정과목은 필수입니다.");
            }
            gwamok = gwamok.toUpperCase();

            String origP = trimOrNull(dto.getOrigPgmId());
            BigDecimal origS = dto.getOrigSeqNo();
            String origG = trimOrNull(dto.getOrigGwamok());
            if (!isNew && StringUtils.hasText(origP) && origS != null && StringUtils.hasText(origG)
                    && (!origP.equals(pgmId) || origS.compareTo(seqNo) != 0 || !origG.equalsIgnoreCase(gwamok))) {
                Szx0we oldEntity = em.find(Szx0we.class, new Szx0weId(origP, origS, origG));
                if (oldEntity != null) em.remove(oldEntity);
            }

            Szx0weId pk = new Szx0weId(pgmId, seqNo, gwamok);
            Szx0we entity = em.find(Szx0we.class, pk);
            if (entity == null) {
                entity = new Szx0we();
                entity.setPgmId(pgmId);
                entity.setSeqNo(seqNo);
                entity.setGwamok(gwamok);
                entity.setDescNm(trimToNull(dto.getDescNm()));
                entity.setYonsan(dto.getYonsan() != null ? dto.getYonsan() : BigDecimal.ONE);
                em.persist(entity);
            } else {
                entity.setDescNm(trimToNull(dto.getDescNm()));
                entity.setYonsan(dto.getYonsan() != null ? dto.getYonsan() : BigDecimal.ONE);
            }
            count++;
        }
        return count;
    }

    private int saveT3Rows(List<Ja990eT3Dto> rows) {
        if (rows == null || rows.isEmpty()) return 0;
        int count = 0;

        for (Ja990eT3Dto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) {
                String gg = firstNonBlank(dto.getOrigGwamokGg(), dto.getGwamokGg());
                String gr = firstNonBlank(dto.getOrigGrCd(), dto.getGrCd());
                if (StringUtils.hasText(gg) && StringUtils.hasText(gr)) {
                    Szx0gg existing = em.find(Szx0gg.class, new Szx0ggId(gg.trim(), gr.trim()));
                    if (existing != null) {
                        em.remove(existing);
                        count++;
                    }
                }
            }
        }

        for (Ja990eT3Dto dto : rows) {
            if (isDeleted(dto.getIsDeleted(), dto.getRowStatus())) continue;
            boolean isNew = isNewRow(dto.getIsNew(), dto.getRowStatus());
            boolean isUpdated = isUpdatedRow(dto.getIsUpdated(), dto.getRowStatus());
            if (!isNew && !isUpdated) continue;

            String gg = trimOrNull(dto.getGwamokGg());
            String gr = trimOrNull(dto.getGrCd());
            if (!StringUtils.hasText(gg) || !StringUtils.hasText(gr)) {
                throw new IllegalArgumentException("계정그룹과 자산분류(유형)는 필수입니다.");
            }
            gg = gg.toUpperCase();
            gr = gr.toUpperCase();

            String origGg = trimOrNull(dto.getOrigGwamokGg());
            String origGr = trimOrNull(dto.getOrigGrCd());
            if (!isNew && StringUtils.hasText(origGg) && StringUtils.hasText(origGr)
                    && (!origGg.equalsIgnoreCase(gg) || !origGr.equalsIgnoreCase(gr))) {
                Szx0gg oldEntity = em.find(Szx0gg.class, new Szx0ggId(origGg, origGr));
                if (oldEntity != null) em.remove(oldEntity);
            }

            Szx0ggId pk = new Szx0ggId(gg, gr);
            Szx0gg entity = em.find(Szx0gg.class, pk);
            if (entity == null) {
                entity = new Szx0gg();
                entity.setGwamokGg(gg);
                entity.setGrCd(gr);
                entity.setGgNm(trimToNull(dto.getGgNm()));
                entity.setCpos(trimToNull(dto.getCpos()));
                em.persist(entity);
            } else {
                entity.setGgNm(trimToNull(dto.getGgNm()));
                entity.setCpos(trimToNull(dto.getCpos()));
            }
            count++;
        }
        return count;
    }

    private static String str(Object a, Object b) {
        if (a != null) return a.toString().trim();
        return b != null ? b.toString().trim() : "";
    }

    private static boolean isDeleted(Boolean isDeleted, String rowStatus) {
        return Boolean.TRUE.equals(isDeleted) || "D".equalsIgnoreCase(rowStatus);
    }

    private static boolean isNewRow(Boolean isNew, String rowStatus) {
        return Boolean.TRUE.equals(isNew) || "C".equalsIgnoreCase(rowStatus);
    }

    private static boolean isUpdatedRow(Boolean isUpdated, String rowStatus) {
        return Boolean.TRUE.equals(isUpdated) || "U".equalsIgnoreCase(rowStatus);
    }

    private static String firstNonBlank(String a, String b) {
        if (StringUtils.hasText(a)) return a;
        return StringUtils.hasText(b) ? b : null;
    }

    private static String trimOrNull(String val) {
        return val != null ? val.trim() : null;
    }

    private static String trimToNull(String val) {
        if (val == null) return null;
        String t = val.trim();
        return t.isEmpty() ? null : t;
    }
}
