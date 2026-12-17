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

@Entity
@Table(name = "\"SZX0GR\"")
@IdClass(Szx0grId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0gr {

    @Id
    @Column(name = "GR_CD", length = 10, nullable = false)
    private String grCd;

    @Id
    @Column(name = "SEBU_CD", length = 20, nullable = false)
    private String sebuCd;

    @Column(name = "SEBU_CD_NM", length = 100)
    private String sebuCdNm;

    @Column(name = "SEBU_CD_EFNM", length = 100)
    private String sebuCdEfnm;

    @Column(name = "SEBU_CD_ENM", length = 100)
    private String sebuCdEnm;

    @Column(name = "SEBU_NUM")
    private java.math.BigDecimal sebuNum;
}
