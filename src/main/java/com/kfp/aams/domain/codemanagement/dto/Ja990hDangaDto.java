package com.kfp.aams.domain.codemanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * W_JA990H 채권 단가 시뮬레이션 DTO (d_danga.srd)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja990hDangaDto {

    private String rtKey;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate d0;
    private BigDecimal yuhyoRt;
    private BigDecimal danga;
    private BigDecimal ssonik;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate d1;
    private BigDecimal yuhyoRt1;
    private BigDecimal danga1;
    private BigDecimal ssonik1;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate d2;
    private BigDecimal yuhyoRt2;
    private BigDecimal danga2;
    private BigDecimal ssonik2;

    private String jmCd;
    private BigDecimal aekm;
    private BigDecimal aek;
    private BigDecimal sDanga;
}
