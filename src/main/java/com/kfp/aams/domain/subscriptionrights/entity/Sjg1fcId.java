package com.kfp.aams.domain.subscriptionrights.entity;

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
public class Sjg1fcId implements Serializable {
    private String corpGr;
    private String jcJoin;
    private String jgTrCoCd;
    private String fundCd;
}
