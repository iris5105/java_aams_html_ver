package com.kfp.aams.domain.foreignassetmanagement.entity;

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
import java.time.LocalDateTime;

@Entity
@Table(name = "SYT0MG_LOAD")
@IdClass(Syt0mgLoadId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Syt0mgLoad {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "TR_YMD", nullable = false)
    private LocalDate trYmd;

    @Id
    @Column(name = "TR_SEQ", nullable = false)
    private Long trSeq;

    @Column(name = "FUND_CD", length = 12)
    private String fundCd;

    @Column(name = "JM_CD", length = 30)
    private String jmCd;

    @Column(name = "JM_NM", length = 120)
    private String jmNm;

    @Column(name = "CURRENCY", length = 10)
    private String currency;

    @Column(name = "STOCK_NM", length = 100)
    private String stockNm;

    @Column(name = "TR_NM", length = 100)
    private String trNm;

    @Column(name = "MEME_YMD", length = 20)
    private String memeYmd;

    @Column(name = "GYUL_YMD", length = 20)
    private String gyulYmd;

    @Column(name = "TR_JUSU", precision = 20, scale = 4)
    private BigDecimal trJusu;

    @Column(name = "TR_DANGA", precision = 20, scale = 6)
    private BigDecimal trDanga;

    @Column(name = "TR_SUSU", precision = 20, scale = 4)
    private BigDecimal trSusu;

    @Column(name = "TR_TAX", precision = 20, scale = 4)
    private BigDecimal trTax;

    @Column(name = "TR_AEK", precision = 20, scale = 4)
    private BigDecimal trAek;

    @Column(name = "MEME_GIJUN_RT", precision = 20, scale = 6)
    private BigDecimal memeGijunRt;

    @Column(name = "GYUL_GIJUN_RT", precision = 20, scale = 6)
    private BigDecimal gyulGijunRt;

    @Column(name = "LOAD_DT")
    private LocalDateTime loadDt;
}
