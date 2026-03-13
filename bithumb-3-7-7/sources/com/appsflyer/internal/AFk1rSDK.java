package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1rSDK {
    static long[] AFAdRevenueData(int i7, int i8) {
        long[] jArr = new long[4];
        jArr[0] = (((long) i8) & 4294967295L) | ((((long) i7) & 4294967295L) << 32);
        for (int i9 = 1; i9 < 4; i9++) {
            long j7 = jArr[i9 - 1];
            jArr[i9] = ((j7 ^ (j7 >> 30)) * 1812433253) + ((long) i9);
        }
        return jArr;
    }
}
