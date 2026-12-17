package com.kfp.aams.domain.assetmanagement.entity;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Sst0wcId implements Serializable {
    private String corpGr;
    private LocalDate trYmd;
    private String trCd;
    private String fundCd;
    private Integer trSeqNo;
    private String currency;
}
