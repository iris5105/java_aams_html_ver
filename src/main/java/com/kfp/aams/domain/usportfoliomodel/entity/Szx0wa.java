package com.kfp.aams.domain.usportfoliomodel.entity;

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
@Table(name = "\"SZX0WA\"")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0wa {

    @Id
    @Column(name = "NATION_CD", length = 10, nullable = false)
    private String nationCd;

    @Column(name = "CURRENCY", length = 10)
    private String currency;
}
