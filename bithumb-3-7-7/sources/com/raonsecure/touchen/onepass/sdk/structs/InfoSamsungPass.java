package com.raonsecure.touchen.onepass.sdk.structs;

/* JADX INFO: loaded from: classes5.dex */
public class InfoSamsungPass implements op_b {
    String appCertHash;
    String appId;
    String certFilter;

    public InfoSamsungPass(String str, String str2, String str3) {
        this.appId = str;
        this.appCertHash = str2;
        this.certFilter = str3;
    }
}
