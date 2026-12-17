package com.kfp.aams.domain.codemanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "\"SZX0GM\"")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0gm {

    @Id
    @Column(name = "GWAMOK", length = 5, nullable = false)
    private String gwamok;

    @Column(name = "GWAMOK_FNM", length = 120)
    private String gwamokFnm;

    @Column(name = "GWAMOK_NM", length = 80)
    private String gwamokNm;

    @Column(name = "GWAMOK_ENM", length = 120)
    private String gwamokEnm;

    @Column(name = "GWAMOK_GB", length = 1)
    private String gwamokGb;

    @Column(name = "TAX_GB", length = 1)
    private String taxGb;

    @Column(name = "INP_GB", length = 1)
    private String inpGb;

    @Column(name = "KRW_FORMAT", length = 20)
    private String krwFormat;

    @Column(name = "NUM_FORMAT", length = 20)
    private String numFormat;

    @Column(name = "GWAMOK_GG", length = 5)
    private String gwamokGg;

    @Column(name = "JASAN", length = 10)
    private String jasan;
}
