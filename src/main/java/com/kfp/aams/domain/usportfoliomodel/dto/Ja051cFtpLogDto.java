package com.kfp.aams.domain.usportfoliomodel.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * W_FTP_QLOG 핀케치 주문자료 SFTP 전송 LOG DTO (d_ftp_qlog.srd 1:1 매핑)
 */
@Data
public class Ja051cFtpLogDto {

    private String qkey;
    private String corpGr;
    private String ymd;
    private String sendGb;
    private String sendIp;
    private String sendUser;
    private String title;
    private String fname;
    private String objId;
    private String objNm;
    private String sendPc;
    private String sftpIp;
    private String sftpUser;
    private String localDir;
    private String remoteDir;
    private String status;
    private String result;
    private BigDecimal fsizeKb;
}
