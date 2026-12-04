package com.kfp.aams.domain.foreignassetmanagement.entity;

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
@Table(name = "\"SZX0YM\"")
@IdClass(Szx0ymId.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Szx0ym {

    @Id
    @Column(name = "YMD_GB", length = 10, nullable = false)
    private String ymdGb;

    @Id
    @Column(name = "YMD_ID", length = 10, nullable = false)
    private String ymdId;

    @Column(name = "ID_DAE_CD", length = 10)
    private String idDaeCd;
}
