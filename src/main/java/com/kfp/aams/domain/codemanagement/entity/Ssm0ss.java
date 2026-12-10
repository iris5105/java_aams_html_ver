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

@Entity
@Table(name = "\"SSM0SS\"")
@IdClass(Ssm0ssId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ssm0ss {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "TR_CO_CD", length = 5, nullable = false)
    private String trCoCd;

    @Id
    @Column(name = "FROM_GUGAN_AEK", nullable = false)
    private BigDecimal fromGuganAek;

    @Id
    @Column(name = "TO_GUGAN_AEK", nullable = false)
    private BigDecimal toGuganAek;

    @Column(name = "SUSU_BASE_AEK")
    private BigDecimal susuBaseAek;

    @Column(name = "SUSU_RT")
    private BigDecimal susuRt;
}
