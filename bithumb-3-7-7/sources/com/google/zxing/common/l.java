package com.google.zxing.common;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f103825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f103826b = "SJIS";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f103827c = "GB2312";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f103828d = "EUC_JP";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f103829e = "UTF8";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f103830f = "ISO8859_1";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f103831g;

    static {
        String strName = Charset.defaultCharset().name();
        f103825a = strName;
        f103831g = f103826b.equalsIgnoreCase(strName) || f103828d.equalsIgnoreCase(strName);
    }

    private l() {
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte[] r21, java.util.Map<com.google.zxing.d, ?> r22) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.l.a(byte[], java.util.Map):java.lang.String");
    }
}
