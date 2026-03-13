package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6309b0 extends H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f100682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f100683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f100684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f100685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f100686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f100687f;

    C6309b0(@androidx.annotation.P String str, long j7, int i7, boolean z7, boolean z8, @androidx.annotation.P byte[] bArr) {
        this.f100682a = str;
        this.f100683b = j7;
        this.f100684c = i7;
        this.f100685d = z7;
        this.f100686e = z8;
        this.f100687f = bArr;
    }

    @Override // com.google.android.play.core.assetpacks.H1
    final int a() {
        return this.f100684c;
    }

    @Override // com.google.android.play.core.assetpacks.H1
    final long b() {
        return this.f100683b;
    }

    @Override // com.google.android.play.core.assetpacks.H1
    @androidx.annotation.P
    final String c() {
        return this.f100682a;
    }

    @Override // com.google.android.play.core.assetpacks.H1
    final boolean d() {
        return this.f100686e;
    }

    @Override // com.google.android.play.core.assetpacks.H1
    final boolean e() {
        return this.f100685d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof H1) {
            H1 h12 = (H1) obj;
            String str = this.f100682a;
            if (str != null ? str.equals(h12.c()) : h12.c() == null) {
                if (this.f100683b == h12.b() && this.f100684c == h12.a() && this.f100685d == h12.e() && this.f100686e == h12.d()) {
                    if (Arrays.equals(this.f100687f, h12 instanceof C6309b0 ? ((C6309b0) h12).f100687f : h12.f())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.H1
    @androidx.annotation.P
    final byte[] f() {
        return this.f100687f;
    }

    public final int hashCode() {
        String str = this.f100682a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j7 = this.f100683b;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f100684c) * 1000003) ^ (true != this.f100685d ? 1237 : 1231)) * 1000003) ^ (true != this.f100686e ? 1237 : 1231)) * 1000003) ^ Arrays.hashCode(this.f100687f);
    }

    public final String toString() {
        String str = this.f100682a;
        long j7 = this.f100683b;
        int i7 = this.f100684c;
        boolean z7 = this.f100685d;
        boolean z8 = this.f100686e;
        String string = Arrays.toString(this.f100687f);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 126 + String.valueOf(string).length());
        sb.append("ZipEntry{name=");
        sb.append(str);
        sb.append(", size=");
        sb.append(j7);
        sb.append(", compressionMethod=");
        sb.append(i7);
        sb.append(", isPartial=");
        sb.append(z7);
        sb.append(", isEndOfArchive=");
        sb.append(z8);
        sb.append(", headerBytes=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
