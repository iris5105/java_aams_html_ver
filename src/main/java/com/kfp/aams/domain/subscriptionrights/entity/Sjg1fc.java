package com.kfp.aams.domain.subscriptionrights.entity;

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
@Table(name = "\"SJG1FC\"")
@IdClass(Sjg1fcId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sjg1fc {

    @Id
    @Column(name = "CORP_GR", length = 8, nullable = false)
    private String corpGr;

    @Id
    @Column(name = "JC_JOIN", length = 20, nullable = false)
    private String jcJoin;

    @Id
    @Column(name = "JG_TR_CO_CD", length = 20, nullable = false)
    private String jgTrCoCd;

    @Id
    @Column(name = "FUND_CD", length = 12, nullable = false)
    private String fundCd;
}
