/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kostease.mavenproject1;

import java.time.LocalDateTime;

/**
 *
 * @author ASUS
 */
public class logabsensi {

    public logabsensi(String logId, String uidrfid, LocalDateTime masuk, String status) {
        this.logId = logId;
        this.uidrfid = uidrfid;
        this.masuk = masuk;
        this.status = status;
    }
 
    private String logId;
    private String uidrfid;
    private LocalDateTime masuk;
    private String status;

    public String getLogId() {
        return logId;
    }

    public void setLogId(String logId) {
        this.logId = logId;
    }

    public String getUidrfid() {
        return uidrfid;
    }

    public void setUidrfid(String uidrfid) {
        this.uidrfid = uidrfid;
    }

    public LocalDateTime getMasuk() {
        return masuk;
    }

    public void setMasuk(LocalDateTime masuk) {
        this.masuk = masuk;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
}
