package com.google.zxing.aztec.encoder;

import kotlin.text.S;

/* JADX INFO: loaded from: classes4.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f103493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f103494d;

    e(g gVar, int i7, int i8) {
        super(gVar);
        this.f103493c = (short) i7;
        this.f103494d = (short) i8;
    }

    @Override // com.google.zxing.aztec.encoder.g
    void c(com.google.zxing.common.a aVar, byte[] bArr) {
        aVar.c(this.f103493c, this.f103494d);
    }

    public String toString() {
        short s7 = this.f103493c;
        short s8 = this.f103494d;
        return "<" + Integer.toBinaryString((s7 & ((1 << s8) - 1)) | (1 << s8) | (1 << this.f103494d)).substring(1) + S.f144677f;
    }
}
