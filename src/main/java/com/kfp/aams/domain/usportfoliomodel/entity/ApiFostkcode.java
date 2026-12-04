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
@Table(name = "API_FOSTKCODE")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiFostkcode {

    @Id
    @Column(name = "SRSCD", length = 32, nullable = false)
    private String srscd;
}
