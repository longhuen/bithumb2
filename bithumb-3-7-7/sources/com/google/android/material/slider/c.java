package com.google.android.material.slider;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f99351d = 1000000000000L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f99352e = 1000000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f99353f = 1000000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f99354g = 1000;

    @Override // com.google.android.material.slider.d
    @NonNull
    public String a(float f7) {
        return f7 >= 1.0E12f ? String.format(Locale.US, "%.1fT", Float.valueOf(f7 / 1.0E12f)) : f7 >= 1.0E9f ? String.format(Locale.US, "%.1fB", Float.valueOf(f7 / 1.0E9f)) : f7 >= 1000000.0f ? String.format(Locale.US, "%.1fM", Float.valueOf(f7 / 1000000.0f)) : f7 >= 1000.0f ? String.format(Locale.US, "%.1fK", Float.valueOf(f7 / 1000.0f)) : String.format(Locale.US, "%.0f", Float.valueOf(f7));
    }
}
