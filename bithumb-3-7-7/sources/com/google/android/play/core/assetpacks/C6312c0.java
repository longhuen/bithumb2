package com.google.android.play.core.assetpacks;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6312c0 {
    static int a(byte[] bArr, int i7) {
        return ((bArr[i7 + 1] & kotlin.w0.f144910d) << 8) | (bArr[i7] & kotlin.w0.f144910d);
    }

    static int b(byte[] bArr, int i7) {
        return (bArr[i7 + 3] & kotlin.w0.f144910d) | ((bArr[i7] & kotlin.w0.f144910d) << 24) | ((bArr[i7 + 1] & kotlin.w0.f144910d) << 16) | ((bArr[i7 + 2] & kotlin.w0.f144910d) << 8);
    }

    static long c(byte[] bArr, int i7) {
        return ((long) ((a(bArr, i7 + 2) << 16) | a(bArr, i7))) & 4294967295L;
    }
}
