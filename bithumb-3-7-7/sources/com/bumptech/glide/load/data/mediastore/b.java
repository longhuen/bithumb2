package com.bumptech.glide.load.data.mediastore;

import android.net.Uri;
import com.xshield.dc;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f91701a = 512;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f91702b = 384;

    private b() {
    }

    public static boolean a(Uri uri) {
        return b(uri) && !e(uri);
    }

    public static boolean b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && dc.m996(-61892070).equals(uri.getAuthority());
    }

    public static boolean c(Uri uri) {
        return b(uri) && e(uri);
    }

    public static boolean d(int i7, int i8) {
        return i7 != Integer.MIN_VALUE && i8 != Integer.MIN_VALUE && i7 <= 512 && i8 <= f91702b;
    }

    private static boolean e(Uri uri) {
        return uri.getPathSegments().contains(dc.m986(1246737264));
    }
}
