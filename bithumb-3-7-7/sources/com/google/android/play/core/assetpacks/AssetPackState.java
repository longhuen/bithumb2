package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AssetPackState {
    public static AssetPackState h(@NonNull String str, @M3.b int i7, @M3.a int i8, long j7, long j8, double d7, int i9, String str2, String str3) {
        return new Y(str, i7, i8, j7, j8, (int) Math.rint(100.0d * d7), i9, str2, str3);
    }

    static AssetPackState i(Bundle bundle, String str, A0 a02, C6352p1 c6352p1, O o7) {
        int iA = o7.a(bundle.getInt(M3.e.a("status", str)), str);
        int i7 = bundle.getInt(M3.e.a("error_code", str));
        long j7 = bundle.getLong(M3.e.a("bytes_downloaded", str));
        long j8 = bundle.getLong(M3.e.a("total_bytes_to_download", str));
        double dA = a02.a(str);
        long j9 = bundle.getLong(M3.e.a("pack_version", str));
        long j10 = bundle.getLong(M3.e.a("pack_base_version", str));
        int i8 = 1;
        int i9 = 4;
        if (iA != 4) {
            i9 = iA;
        } else if (j10 != 0 && j10 != j9) {
            i8 = 2;
        }
        return h(str, i9, i7, j7, j8, dA, i8, bundle.getString(M3.e.a("pack_version_tag", str), String.valueOf(bundle.getInt("app_version_code"))), c6352p1.a(str));
    }

    public abstract long a();

    @M3.a
    public abstract int b();

    public abstract String c();

    @M3.b
    public abstract int d();

    public abstract long e();

    public abstract int f();

    public abstract int g();

    public abstract String j();

    public abstract String k();
}
