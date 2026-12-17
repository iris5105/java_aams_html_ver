package com.kfp.aams.domain.usportfoliomodel.entity;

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
@Table(name = "API_FRGNCODE")
@IdClass(ApiFrgncodeId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiFrgncode {

    @Id
    @Column(name = "FRID", length = 10, nullable = false)
    private String frid;

    @Id
    @Column(name = "FRGN", length = 30, nullable = false)
    private String frgn;

    @Column(name = "ENAM", length = 120)
    private String enam;

    @Column(name = "KNAM", length = 120)
    private String knam;

    @Column(name = "SYMB", length = 30)
    private String symb;

    @Column(name = "EXID", length = 20)
    private String exid;

    @Column(name = "MKCD", length = 20)
    private String mkcd;

    @Column(name = "MKID", length = 20)
    private String mkid;
}
