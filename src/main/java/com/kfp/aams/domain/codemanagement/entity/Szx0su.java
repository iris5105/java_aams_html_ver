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
@Table(name = "\"SZX0SU\"")
@IdClass(Szx0suId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0su {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "TR_CO_CD", length = 5, nullable = false)
    private String trCoCd;

    @Id
    @Column(name = "FROM_CHGYL_GA", nullable = false)
    private BigDecimal fromChgylGa;

    @Id
    @Column(name = "TO_CHGYL_GA", nullable = false)
    private BigDecimal toChgylGa;

    @Column(name = "SUSU_SANG_GA")
    private BigDecimal susuSangGa;

    @Column(name = "SUSU_RT")
    private BigDecimal susuRt;
}
