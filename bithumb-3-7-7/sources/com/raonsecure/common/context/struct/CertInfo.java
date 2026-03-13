package com.raonsecure.common.context.struct;

/* JADX INFO: loaded from: classes4.dex */
public class CertInfo {
    private String aaid;
    private String issueType;
    private String issuerDn;
    private String keyId;
    private String notAfter;
    private String oid;
    private String serialNumber;
    private String subjectDn;

    public static String m(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 't');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'q');
        }
        return new String(cArr);
    }

    public String getAaid() {
        return this.aaid;
    }

    public String getIssueType() {
        return this.issueType;
    }

    public String getIssuerDn() {
        return this.issuerDn;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getNotAfter() {
        return this.notAfter;
    }

    public String getOid() {
        return this.oid;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public String getSubjectDn() {
        return this.subjectDn;
    }

    public void setAaid(String str) {
        this.aaid = str;
    }

    public void setIssueType(String str) {
        this.issueType = str;
    }

    public void setIssuerDn(String str) {
        this.issuerDn = str;
    }

    public void setKeyId(String str) {
        this.keyId = str;
    }

    public void setNotAfter(String str) {
        this.notAfter = str;
    }

    public void setOid(String str) {
        this.oid = str;
    }

    public void setSerialNumber(String str) {
        this.serialNumber = str;
    }

    public void setSubjectDn(String str) {
        this.subjectDn = str;
    }
}
