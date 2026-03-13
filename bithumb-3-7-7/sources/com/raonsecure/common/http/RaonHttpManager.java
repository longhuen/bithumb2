package com.raonsecure.common.http;

import java.util.HashMap;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class RaonHttpManager {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f122108e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f122109f = 30;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static SSLSocketFactory f122110r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static byte[] f122111t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static HashMap<String, String> f122112x;

    public static byte[] getCertificationCA() {
        return f122111t;
    }

    public static int getConnectionTimeoutSec() {
        return f122108e;
    }

    public static int getReadTimeoutSec() {
        return f122109f;
    }

    public static HashMap<String, String> getRequestProperty() {
        return f122112x;
    }

    public static SSLSocketFactory getSSLSocketFactory() {
        return f122110r;
    }

    public static void setCertificationCA(byte[] bArr) {
        f122111t = f122111t;
    }

    public static void setConnectionTimeoutSec(int i7) {
        f122108e = i7;
    }

    public static void setReadTimeoutSec(int i7) {
        f122109f = i7;
    }

    public static void setRequestProperty(String str, String str2) {
        if (f122112x == null) {
            f122112x = new HashMap<>();
        }
        f122112x.put(str, str2);
    }

    public static void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        f122110r = sSLSocketFactory;
    }
}
