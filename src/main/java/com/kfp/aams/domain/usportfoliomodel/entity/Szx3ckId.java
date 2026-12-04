package com.kfp.aams.domain.usportfoliomodel.entity;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Szx3ckId implements Serializable {
    private String corpGr;
    private String errMsg;
    private Integer color;
}
