package com.kfp.aams.domain.codemanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "\"SCM0CJ\"")
@IdClass(Scm0cjId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Scm0cj {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "JM_CD", length = 12, nullable = false)
    private String jmCd;

    @Column(name = "CJ_FNM", length = 160)
    private String cjFnm;

    @Column(name = "CJ_NM", length = 120)
    private String cjNm;

    @Column(name = "CJ_ENM", length = 160)
    private String cjEnm;

    @Column(name = "BOND_ATTR", length = 1)
    private String bondAttr;

    @Column(name = "BOND_CD", length = 3)
    private String bondCd;

    @Column(name = "BALH_SEQ", length = 3)
    private String balhSeq;

    @Column(name = "BALH_AEK")
    private BigDecimal balhAek;

    @Column(name = "BALH_GA")
    private BigDecimal balhGa;

    @Column(name = "BALH_YMD")
    private LocalDate balhYmd;

    @Column(name = "MEDO_YMD")
    private LocalDate medoYmd;

    @Column(name = "SANGHW_YMD")
    private LocalDate sanghwYmd;

    @Column(name = "BUNHAL_GB", length = 1)
    private String bunhalGb;

    @Column(name = "YDONG_GB", length = 1)
    private String ydongGb;

    @Column(name = "SANGJ_GB", length = 1)
    private String sangjGb;

    @Column(name = "SUNHU_GB", length = 1)
    private String sunhuGb;

    @Column(name = "HALIN_GB", length = 1)
    private String halinGb;

    @Column(name = "IJA_JIGUB_GB", length = 1)
    private String ijaJigubGb;

    @Column(name = "IJA_YY_SU")
    private BigDecimal ijaYySu;

    @Column(name = "YY_IJA_HOISU")
    private BigDecimal yyIjaHoisu;

    @Column(name = "TOT_IJA_HOICHA")
    private BigDecimal totIjaHoicha;

    @Column(name = "PYOM_IYUL", precision = 20, scale = 10)
    private BigDecimal pyomIyul;

    @Column(name = "HALIN_IYUL", precision = 20, scale = 10)
    private BigDecimal halinIyul;

    @Column(name = "MANGI_IYUL", precision = 20, scale = 10)
    private BigDecimal mangiIyul;

    @Column(name = "MANGI_SANGHW_PER")
    private BigDecimal mangiSanghwPer;

    @Column(name = "NOW_GUGAN_NO")
    private BigDecimal nowGuganNo;

    @Column(name = "SUNME_IJA_YMD")
    private LocalDate sunmeIjaYmd;

    @Column(name = "BF_IJA_YMD")
    private LocalDate bfIjaYmd;

    @Column(name = "AF_IJA_YMD")
    private LocalDate afIjaYmd;

    @Column(name = "BUDO_YMD")
    private LocalDate budoYmd;

    @Column(name = "BOJNG_CO", length = 5)
    private String bojngCo;

    @Column(name = "JACH_CD", length = 3)
    private String jachCd;

    @Column(name = "BALH_CO", length = 5)
    private String balhCo;

    @Column(name = "HALJ_IYUL", precision = 20, scale = 10)
    private BigDecimal haljIyul;

    @Column(name = "JM_CRE_DT")
    private LocalDate jmCreDt;

    @Column(name = "AS_CJ_CD", length = 12)
    private String asCjCd;

    @Column(name = "MOJIB_GB", length = 1)
    private String mojibGb;

    @Column(name = "SUN_TAX_NAPBU_GB", length = 1)
    private String sunTaxNapbuGb;

    @Column(name = "HOLI_IJA_SU", length = 1)
    private String holiIjaSu;

    @Column(name = "SANGHW_IJA_GB1", length = 1)
    private String sanghwIjaGb1;

    @Column(name = "SANGHW_IJA_GB2", length = 1)
    private String sanghwIjaGb2;

    @Column(name = "SANGHW_IJA_IYUL", precision = 20, scale = 10)
    private BigDecimal sanghwIjaIyul;

    @Column(name = "SANGHW_AEKM_GB1", length = 1)
    private String sanghwAekmGb1;

    @Column(name = "SANGHW_AEKM_GB2", length = 1)
    private String sanghwAekmGb2;

    @Column(name = "SANGHW_AEKM_IYUL", precision = 20, scale = 10)
    private BigDecimal sanghwAekmIyul;
}
