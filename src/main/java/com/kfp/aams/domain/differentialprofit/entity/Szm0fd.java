package com.kfp.aams.domain.differentialprofit.entity;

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
@Table(name = "\"SZM0FD\"", schema = "AAMS")
@IdClass(Szm0fdId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szm0fd {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "FUND_CD", length = 12, nullable = false)
    private String fundCd;

    @Column(name = "MC_CODE", length = 12)
    private String mcCode;

    @Column(name = "FUND_NM", length = 120)
    private String fundNm;

    @Column(name = "FUND_ENM", length = 120)
    private String fundEnm;
}
