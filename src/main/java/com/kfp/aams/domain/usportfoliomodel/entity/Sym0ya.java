package com.kfp.aams.domain.usportfoliomodel.entity;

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

@Entity
@Table(name = "\"SYM0YA\"")
@IdClass(Sym0yaId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sym0ya {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "JM_CD", length = 30, nullable = false)
    private String jmCd;

    @Id
    @Column(name = "JASAN_GB", length = 4, nullable = false)
    private String jasanGb;

    @Column(name = "JM_NM", length = 120)
    private String jmNm;

    @Column(name = "CURRENCY", length = 10)
    private String currency;

    @Column(name = "HANGSA_GA", precision = 20, scale = 6)
    private BigDecimal hangsaGa;

    @Column(name = "UNIT_AEK", precision = 20, scale = 6)
    private BigDecimal unitAek;

    @Column(name = "GYULJE_JM", length = 20)
    private String gyuljeJm;
}
