package org.jsoup.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static String a(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static String b(String str) {
        return a(str).trim();
    }

    public static String c(String str, boolean z7) {
        return z7 ? a(str) : b(str);
    }
}
