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

import java.math.BigDecimal;

@Entity
@Table(name = "SRS_CD")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SrsCd {

    @Id
    @Column(name = "SRS_CD", length = 30, nullable = false)
    private String srsCd;

    @Column(name = "STKPRC", precision = 20, scale = 6)
    private BigDecimal stkprc;

    @Column(name = "BLBG_TCKR", length = 30)
    private String blbgTckr;

    @Column(name = "ISIN_CD", length = 30)
    private String isinCd;

    @Column(name = "EXCH_CD", length = 20)
    private String exchCd;

    @Column(name = "CRC_CD", length = 10)
    private String crcCd;

    @Column(name = "EXPR_DATE", length = 8)
    private String exprDate;

    @Column(name = "GIJUN_STKPRC_YN", length = 1)
    private String gijunStkprcYn;

    @Column(name = "WEEK", length = 20)
    private String week;
}
