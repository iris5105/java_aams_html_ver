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
import java.time.LocalDateTime;

@Entity
@Table(name = "\"SCJ0IG\"")
@IdClass(Scj0igId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Scj0ig {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "JM_CD", length = 12, nullable = false)
    private String jmCd;

    @Id
    @Column(name = "IJA_GB", length = 1, nullable = false)
    private String ijaGb;

    @Id
    @Column(name = "GUGAN_NO", nullable = false)
    private BigDecimal guganNo;

    @Column(name = "GUGAN_ILSU")
    private BigDecimal guganIlsu;

    @Column(name = "GUGAN_IJA")
    private BigDecimal guganIja;

    @Column(name = "GUGAN_IYUL")
    private BigDecimal guganIyul;

    @Column(name = "BF_IJA_YMD")
    private LocalDate bfIjaYmd;

    @Column(name = "AF_IJA_YMD")
    private LocalDate afIjaYmd;

    @Column(name = "IP_USER", length = 10)
    private String ipUser;

    @Column(name = "IP_YMD")
    private LocalDateTime ipYmd;

    @Column(name = "COM_IJA_GB", length = 1)
    private String comIjaGb;

    @Column(name = "CHG_IJA_YMD")
    private LocalDate chgIjaYmd;

    @Column(name = "BF_GUGAN_IYUL")
    private BigDecimal bfGuganIyul;

    @Column(name = "BF_GUGAN_IJA")
    private BigDecimal bfGuganIja;
}
