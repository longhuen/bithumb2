package com.google.android.gms.common;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.android.gms.common.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@V3.b
public class C5865q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f95139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @y5.h
    private final String f95140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @y5.h
    private final Throwable f95141d;

    private C5865q(String str, int i7, boolean z7, @y5.h String str2, @y5.h Throwable th) {
        this.f95138a = str;
        this.f95139b = z7;
        this.f95140c = str2;
        this.f95141d = th;
    }

    @NonNull
    public static C5865q a(@NonNull String str, @NonNull String str2, @y5.h Throwable th) {
        return new C5865q(str, 1, false, str2, th);
    }

    @NonNull
    public static C5865q d(@NonNull String str, int i7) {
        return new C5865q(str, i7, true, null, null);
    }

    public final void b() {
        if (this.f95139b) {
            return;
        }
        String str = this.f95140c;
        Throwable th = this.f95141d;
        String strConcat = "PackageVerificationRslt: ".concat(String.valueOf(str));
        if (th == null) {
            throw new SecurityException(strConcat);
        }
        throw new SecurityException(strConcat, th);
    }

    public final boolean c() {
        return this.f95139b;
    }
}
