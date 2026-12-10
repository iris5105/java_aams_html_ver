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

@Entity
@Table(name = "\"SZX2MM\"")
@IdClass(Szx2mmId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx2mm {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "TR_CO_CD", length = 20, nullable = false)
    private String trCoCd;

    @Column(name = "BANK_CD", length = 20)
    private String bankCd;

    @Column(name = "TR_CO_NM", length = 80)
    private String trCoNm;

    @Column(name = "TR_GB", length = 1)
    private String trGb;

    @Column(name = "FSS_TR_CO_CD", length = 7)
    private String fssTrCoCd;

    @Column(name = "COMP_CD", length = 5)
    private String compCd;

    @Column(name = "USED", length = 1)
    private String used;

    @Column(name = "CUT_GB", length = 1)
    private String cutGb;

    @Column(name = "MAP", length = 6)
    private String map;

    @Column(name = "DIV_PRE_PER")
    private java.math.BigDecimal divPrePer;

    @Column(name = "DIV_BASIC_PER")
    private java.math.BigDecimal divBasicPer;

    @Column(name = "DIV_SUCCESS_PER")
    private java.math.BigDecimal divSuccessPer;

    @Column(name = "BIGO", length = 500)
    private String bigo;

    @Column(name = "KSD_REF", length = 4)
    private String ksdRef;

    @Column(name = "INS_USER", length = 20)
    private String insUser;
}
