package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes4.dex */
final class x extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f95485a;

    x(char c7) {
        this.f95485a = c7;
    }

    @Override // com.google.android.gms.internal.common.A
    public final boolean a(char c7) {
        return c7 == this.f95485a;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i7 = this.f95485a;
        for (int i8 = 0; i8 < 4; i8++) {
            cArr[5 - i8] = "0123456789ABCDEF".charAt(i7 & 15);
            i7 >>= 4;
        }
        return "CharMatcher.is('" + String.copyValueOf(cArr) + "')";
    }
}
