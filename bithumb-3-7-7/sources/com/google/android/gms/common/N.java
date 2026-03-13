package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class N extends M {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final byte[] f94271m;

    N(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f94271m = bArr;
    }

    @Override // com.google.android.gms.common.M
    final byte[] T2() {
        return this.f94271m;
    }
}
