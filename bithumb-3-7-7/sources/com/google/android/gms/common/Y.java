package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@V3.b
class Y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Y f94284e = new Y(true, 3, 1, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f94285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @y5.h
    final String f94286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @y5.h
    final Throwable f94287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f94288d;

    private Y(boolean z7, int i7, int i8, @y5.h String str, @y5.h Throwable th) {
        this.f94285a = z7;
        this.f94288d = i7;
        this.f94286b = str;
        this.f94287c = th;
    }

    @Deprecated
    static Y b() {
        return f94284e;
    }

    static Y c(@NonNull String str) {
        return new Y(false, 1, 5, str, null);
    }

    static Y d(@NonNull String str, @NonNull Throwable th) {
        return new Y(false, 1, 5, str, th);
    }

    static Y f(int i7) {
        return new Y(true, i7, 1, null, null);
    }

    static Y g(int i7, int i8, @NonNull String str, @y5.h Throwable th) {
        return new Y(false, i7, i8, str, th);
    }

    @y5.h
    String a() {
        return this.f94286b;
    }

    final void e() {
        if (this.f94285a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f94287c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.f94287c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
