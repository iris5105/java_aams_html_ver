package com.kfp.aams.domain.foreignassetmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * W_JA036I 외국납부세액 환급신청 대상 계좌 DTO (d_ja036i.srd).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ja036iDto {

    private String fundCd;
    private String xxFundCd;
    private String fundNm;
    private String mgCd;
    private String fstSeoljYmd;
    private String bfGyulYmd;
    private String afGyulYmd;
    private String haejiYmd;
    private Long fundColor;
    private String fundCurrency;

    public String getXxFundCd() {
        return xxFundCd != null ? xxFundCd : fundNm;
    }

    public void setXxFundCd(String xxFundCd) {
        this.xxFundCd = xxFundCd;
        if (fundNm == null) {
            fundNm = xxFundCd;
        }
    }

    public String getFundNm() {
        return fundNm != null ? fundNm : xxFundCd;
    }

    public void setFundNm(String fundNm) {
        this.fundNm = fundNm;
        if (xxFundCd == null) {
            xxFundCd = fundNm;
        }
    }
}
