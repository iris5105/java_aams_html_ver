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
@Table(name = "\"SYX2MM\"")
@IdClass(Syx2mmId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Syx2mm {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "TRUSTEE", length = 30, nullable = false)
    private String trustee;

    @Column(name = "CURRENCY", length = 10)
    private String currency;

    @Column(name = "TAX_PER", precision = 15, scale = 6)
    private BigDecimal taxPer;

    @Column(name = "TRUSTEE_NM", length = 80)
    private String trusteeNm;

    @Column(name = "KEEP_COST")
    private BigDecimal keepCost;

    @Column(name = "USED", length = 1)
    private String used;

    @Column(name = "FUND_CURRENCY", length = 1)
    private String fundCurrency;

    @Column(name = "KEEP_COST_MON")
    private BigDecimal keepCostMon;

    @Column(name = "KEEP_CURRENCY", length = 3)
    private String keepCurrency;
}
