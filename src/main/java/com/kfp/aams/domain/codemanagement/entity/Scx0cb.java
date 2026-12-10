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
@Table(name = "\"SCX0CB\"")
@IdClass(Scx0cbId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Scx0cb {

    @Id
    @Column(name = "BOND_ATTR", length = 1, nullable = false)
    private String bondAttr;

    @Id
    @Column(name = "BOND_SEQ", length = 1, nullable = false)
    private String bondSeq;

    @Id
    @Column(name = "BOND_CD", length = 3, nullable = false)
    private String bondCd;

    @Column(name = "BOND_NM", length = 10)
    private String bondNm;

    @Column(name = "BOND_FNM", length = 20)
    private String bondFnm;

    @Column(name = "JY_SUIK_CD", length = 7)
    private String jySuikCd;
}
