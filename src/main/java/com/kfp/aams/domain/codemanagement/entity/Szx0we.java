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
@Table(name = "\"SZX0WE\"")
@IdClass(Szx0weId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0we {

    @Id
    @Column(name = "PGM_ID", length = 50, nullable = false)
    private String pgmId;

    @Id
    @Column(name = "SEQ_NO", nullable = false)
    private BigDecimal seqNo;

    @Id
    @Column(name = "GWAMOK", length = 5, nullable = false)
    private String gwamok;

    @Column(name = "DESC_NM", length = 120)
    private String descNm;

    @Column(name = "YONSAN")
    private BigDecimal yonsan;
}
