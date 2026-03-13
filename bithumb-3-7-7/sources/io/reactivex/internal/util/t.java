package io.reactivex.internal.util;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class t {
    private t() {
        throw new IllegalStateException(dc.m996(-59964974));
    }

    public static boolean a(int i7) {
        return (i7 & (i7 + (-1))) == 0;
    }

    public static int b(int i7) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i7 - 1));
    }
}
