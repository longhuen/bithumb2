package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;

/* JADX INFO: renamed from: com.google.android.gms.internal.common.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public final class C5890j {
    @V3.a
    static Object[] a(Object[] objArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            if (objArr[i8] == null) {
                throw new NullPointerException("at index " + i8);
            }
        }
        return objArr;
    }
}
