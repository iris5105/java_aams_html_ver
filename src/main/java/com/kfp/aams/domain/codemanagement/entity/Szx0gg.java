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
@Table(name = "\"SZX0GG\"")
@IdClass(Szx0ggId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0gg {

    @Id
    @Column(name = "GWAMOK_GG", length = 5, nullable = false)
    private String gwamokGg;

    @Id
    @Column(name = "GR_CD", length = 2, nullable = false)
    private String grCd;

    @Column(name = "GG_NM", length = 120)
    private String ggNm;

    @Column(name = "CPOS", length = 4)
    private String cpos;
}
