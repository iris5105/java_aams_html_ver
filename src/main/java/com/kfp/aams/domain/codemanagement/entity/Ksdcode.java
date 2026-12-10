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

@Entity
@Table(name = "\"KSDCODE\"")
@IdClass(KsdcodeId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ksdcode {

    @Id
    @Column(name = "GR_CD", length = 3, nullable = false)
    private String grCd;

    @Id
    @Column(name = "SEBU_CD", length = 12, nullable = false)
    private String sebuCd;

    @Column(name = "SEBU_CD_NM", length = 200)
    private String sebuCdNm;

    @Column(name = "GRCD_F1", length = 2)
    private String grcdF1;

    @Column(name = "REF_BANK", length = 3)
    private String refBank;

    @Column(name = "REF_SAMU", length = 4)
    private String refSamu;
}
