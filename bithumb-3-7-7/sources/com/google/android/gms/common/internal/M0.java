package com.google.android.gms.common.internal;

import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f94923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f94924b;

    static {
        Uri uri = Uri.parse("https://plus.google.com/");
        f94923a = uri;
        f94924b = uri.buildUpon().appendPath("circles").appendPath("find").build();
    }
}
