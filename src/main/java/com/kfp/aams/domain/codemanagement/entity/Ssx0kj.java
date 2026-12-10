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
@Table(name = "\"SSX0KJ\"")
@IdClass(Ssx0kjId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ssx0kj {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "SJ_CD", length = 12, nullable = false)
    private String sjCd;

    @Column(name = "SJ_NM", length = 160)
    private String sjNm;

    @Column(name = "LSY_YMD")
    private LocalDate lsyYmd;

    @Column(name = "UNIT_AEK")
    private BigDecimal unitAek;

    @Column(name = "SJ_GB", length = 1)
    private String sjGb;

    @Column(name = "HANGSA_GA")
    private BigDecimal hangsaGa;

    @Column(name = "JASAN", length = 3)
    private String jasan;

    @Column(name = "KSD_SJ_CD", length = 14)
    private String ksdSjCd;

    @Column(name = "KOSCOM_CD", length = 12)
    private String koscomCd;

    @Column(name = "GYUL_GIGAN", length = 1)
    private String gyulGigan;
}
