package com.kfp.aams.domain.codemanagement.entity;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Ssm0ssId implements Serializable {
    private String corpGr;
    private String trCoCd;
    private BigDecimal fromGuganAek;
    private BigDecimal toGuganAek;
}
