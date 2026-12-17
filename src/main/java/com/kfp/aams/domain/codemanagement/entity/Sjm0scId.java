package com.kfp.aams.domain.codemanagement.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Sjm0scId implements Serializable {
    private String corpGr;
    private String tasaJmCd;
}
