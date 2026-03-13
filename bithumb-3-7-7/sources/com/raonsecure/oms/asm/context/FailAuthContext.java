package com.raonsecure.oms.asm.context;

import com.raonsecure.oms.asm.utility.oms_yc;

/* JADX INFO: loaded from: classes5.dex */
public class FailAuthContext {
    private String aaid;
    private String deviceMac;
    private String job;
    private String packageNm;
    private String reflectFlag;
    private int resultCode;
    private String resultMsg;
    private String trId;
    private final String COMMAND_FAILAUTH = "reportLocalAuthFail";
    private String command = "reportLocalAuthFail";

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 27);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'F');
        }
        return new String(cArr);
    }

    public String getAaid() {
        return this.aaid;
    }

    public String getCommand() {
        return this.command;
    }

    public String getDeviceMac() {
        return this.deviceMac;
    }

    public String getJob() {
        return this.job;
    }

    public String getPackageNm() {
        return this.packageNm;
    }

    public String getReflectFlag() {
        return this.reflectFlag;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public String getTrId() {
        return this.trId;
    }

    public void setAaid(String str) {
        this.aaid = str;
    }

    public void setDeviceMac(String str) {
        this.deviceMac = str;
    }

    public void setJob(String str) {
        this.job = str;
    }

    public void setPackageNm(String str) {
        this.packageNm = str;
    }

    public void setReflectFlag(String str) {
        this.reflectFlag = str;
    }

    public void setResultCode(int i7) {
        this.resultCode = i7;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public void setTrId(String str) {
        this.trId = str;
    }

    public String toJSON() {
        return oms_yc.f122375u.toJson(this);
    }
}
