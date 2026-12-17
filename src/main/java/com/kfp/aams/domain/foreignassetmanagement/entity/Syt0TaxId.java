package com.kfp.aams.domain.foreignassetmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Embeddable
public class Syt0TaxId implements Serializable {
    @Column(name = "CORP_GR") private String corpGr;
    @Column(name = "YMD") private LocalDate ymd;
    @Column(name = "TR_YMD") private LocalDate trYmd;
    @Column(name = "TR_CD") private String trCd;
    @Column(name = "FUND_CD") private String fundCd;
    @Column(name = "TR_SEQ") private BigDecimal trSeq;
    @Column(name = "TR_CO_CD") private String trCoCd;
}
