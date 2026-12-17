package com.kfp.aams.domain.usportfoliomodel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "\"SZX0WA\"")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0wa {

    @Id
    @Column(name = "NATION_CD", length = 10, nullable = false)
    private String nationCd;

    @Column(name = "CURRENCY", length = 10)
    private String currency;

    @Column(name = "NATION_HNM", length = 80)
    private String nationHnm;

    @Column(name = "NATION_ENM", length = 40)
    private String nationEnm;

    @Column(name = "CURRENCY_GB", length = 1)
    private String currencyGb;

    @Column(name = "SJX0JB", length = 1)
    private String sjx0jb;

    @Column(name = "CURRENCY_NM", length = 40)
    private String currencyNm;

    @Column(name = "CURRENCY_ENM", length = 80)
    private String currencyEnm;

    @Column(name = "GROUP_NM", length = 60)
    private String groupNm;

    @Column(name = "API_ID", length = 3)
    private String apiId;

    @Column(name = "UNIT_AEK")
    private java.math.BigDecimal unitAek;
}
