package com.kfp.aams.domain.codemanagement.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Scj0igId implements Serializable {
    private String corpGr;
    private String jmCd;
    private String ijaGb;
    private BigDecimal guganNo;
}
