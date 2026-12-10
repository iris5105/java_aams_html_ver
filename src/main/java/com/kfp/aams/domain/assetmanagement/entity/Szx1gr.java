package com.kfp.aams.domain.assetmanagement.entity;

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

@Entity
@Table(name = "\"SZX1GR\"")
@IdClass(Szx1grId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx1gr {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "GR_CD", length = 10, nullable = false)
    private String grCd;

    @Id
    @Column(name = "SEBU_CD", length = 20, nullable = false)
    private String sebuCd;

    @Column(name = "SEBU_CD_NM", length = 500)
    private String sebuCdNm;

    @Column(name = "SEBU_CD_EFNM", length = 80)
    private String sebuCdEfnm;

    @Column(name = "SEBU_CD_ENM", length = 80)
    private String sebuCdEnm;

    @Column(name = "SEBU_NUM")
    private java.math.BigDecimal sebuNum;
}
