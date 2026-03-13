package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes6.dex */
public class AlertLevel {
    public static final short fatal = 2;
    public static final short warning = 1;

    public static String getName(short s7) {
        return s7 != 1 ? s7 != 2 ? "UNKNOWN" : "fatal" : "warning";
    }

    public static String getText(short s7) {
        return getName(s7) + "(" + ((int) s7) + ")";
    }
}
