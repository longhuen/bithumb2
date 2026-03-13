package com.google.android.material.internal;

import android.os.Build;
import androidx.annotation.b0;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@b0({b0.a.LIBRARY_GROUP})
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f98684a = "lge";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f98685b = "samsung";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f98686c = "meizu";

    private g() {
    }

    public static boolean a() {
        return b() || d();
    }

    public static boolean b() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals(f98684a);
    }

    public static boolean c() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals(f98686c);
    }

    public static boolean d() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals(f98685b);
    }
}
