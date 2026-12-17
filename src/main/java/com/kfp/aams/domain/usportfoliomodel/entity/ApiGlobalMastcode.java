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
@Table(name = "API_GLOBAL_MASTCODE")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiGlobalMastcode {

    @Id
    @Column(name = "RSYM", length = 30, nullable = false)
    private String rsym;

    @Column(name = "SYMB", length = 30)
    private String symb;
}
