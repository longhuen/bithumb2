package com.google.android.play.core.install;

import O3.c;
import O3.d;
import org.spongycastle.crypto.tls.CipherSuite;

/* JADX INFO: loaded from: classes4.dex */
final class b extends InstallState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f100947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f100948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f100949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f100950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f100951e;

    b(int i7, long j7, long j8, int i8, String str) {
        this.f100947a = i7;
        this.f100948b = j7;
        this.f100949c = j8;
        this.f100950d = i8;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f100951e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.f100948b;
    }

    @Override // com.google.android.play.core.install.InstallState
    @c
    public final int b() {
        return this.f100950d;
    }

    @Override // com.google.android.play.core.install.InstallState
    @d
    public final int c() {
        return this.f100947a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.f100951e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.f100949c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.f100947a == installState.c() && this.f100948b == installState.a() && this.f100949c == installState.e() && this.f100950d == installState.b() && this.f100951e.equals(installState.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.f100947a;
        long j7 = this.f100948b;
        long j8 = this.f100949c;
        return ((((((((i7 ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003) ^ this.f100950d) * 1000003) ^ this.f100951e.hashCode();
    }

    public final String toString() {
        int i7 = this.f100947a;
        long j7 = this.f100948b;
        long j8 = this.f100949c;
        int i8 = this.f100950d;
        String str = this.f100951e;
        StringBuilder sb = new StringBuilder(str.length() + CipherSuite.TLS_DH_DSS_WITH_AES_128_GCM_SHA256);
        sb.append("InstallState{installStatus=");
        sb.append(i7);
        sb.append(", bytesDownloaded=");
        sb.append(j7);
        sb.append(", totalBytesToDownload=");
        sb.append(j8);
        sb.append(", installErrorCode=");
        sb.append(i8);
        sb.append(", packageName=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
