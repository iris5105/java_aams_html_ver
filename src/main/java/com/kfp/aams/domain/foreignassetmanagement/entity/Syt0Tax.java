package com.kfp.aams.domain.foreignassetmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Entity
@NoArgsConstructor
@Table(name = "\"SYT0TAX\"")
public class Syt0Tax {
    @EmbeddedId private Syt0TaxId id;
    @Column(name = "REQUEST_YMD") private LocalDate requestYmd;
    @Column(name = "REQUEST_AEK") private BigDecimal requestAek;
    @Column(name = "RETURN_YMD") private LocalDate returnYmd;
    @Column(name = "RETURN_AEK") private BigDecimal returnAek;

    public void applyRefund(LocalDate requestYmd, BigDecimal requestAek, LocalDate returnYmd, BigDecimal returnAek) {
        this.requestYmd = requestYmd;
        this.requestAek = requestAek;
        this.returnYmd = returnYmd;
        this.returnAek = returnAek;
    }
}
