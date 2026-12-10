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
@Table(name = "\"SJM0SC\"")
@IdClass(Sjm0scId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sjm0sc {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "TASA_JM_CD", length = 12, nullable = false)
    private String tasaJmCd;

    @Column(name = "FUND_NM", length = 300)
    private String fundNm;

    @Column(name = "TYPE_GB", length = 1)
    private String typeGb;

    @Column(name = "DIST_CALC", length = 1)
    private String distCalc;

    @Column(name = "SEOLJ_YMD")
    private LocalDate seoljYmd;

    @Column(name = "SINTAK_GIGAN")
    private BigDecimal sintakGigan;

    @Column(name = "TRANS_UNIT")
    private BigDecimal transUnit;

    @Column(name = "FST_GIJUN_GA")
    private BigDecimal fstGijunGa;

    @Column(name = "TASA_CD", length = 5)
    private String tasaCd;

    @Column(name = "SEQ_NO")
    private BigDecimal seqNo;

    @Column(name = "TASA_FUND_CD", length = 12)
    private String tasaFundCd;

    @Column(name = "HAEJI_GB", length = 1)
    private String haejiGb;

    @Column(name = "NAV_TARGET_YN", length = 1)
    private String navTargetYn;
}
