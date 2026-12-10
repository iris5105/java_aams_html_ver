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
@Table(name = "\"SZX0UJ\"")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0uj {

    @Id
    @Column(name = "UPJ_CD", length = 3, nullable = false)
    private String upjCd;

    @Column(name = "UPJ_FNM", length = 40)
    private String upjFnm;

    @Column(name = "UPJ_NM", length = 20)
    private String upjNm;

    @Column(name = "LG_UPJ_CD", length = 3)
    private String lgUpjCd;

    @Column(name = "UPJ_GB", length = 1)
    private String upjGb;
}
