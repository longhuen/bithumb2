package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f92373c = 128;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final File f92374d = new File("/proc/self/fd");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f92375e = 50;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f92376f = 700;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile v f92377g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile int f92378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f92379b = true;

    private v() {
    }

    static v a() {
        if (f92377g == null) {
            synchronized (v.class) {
                try {
                    if (f92377g == null) {
                        f92377g = new v();
                    }
                } finally {
                }
            }
        }
        return f92377g;
    }

    private synchronized boolean b() {
        try {
            boolean z7 = true;
            int i7 = this.f92378a + 1;
            this.f92378a = i7;
            if (i7 >= 50) {
                this.f92378a = 0;
                int length = f92374d.list().length;
                if (length >= 700) {
                    z7 = false;
                }
                this.f92379b = z7;
                if (!this.f92379b && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit 700");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f92379b;
    }

    @TargetApi(26)
    boolean c(int i7, int i8, BitmapFactory.Options options, com.bumptech.glide.load.b bVar, boolean z7, boolean z8) {
        if (!z7 || Build.VERSION.SDK_INT < 26 || z8) {
            return false;
        }
        boolean z9 = i7 >= 128 && i8 >= 128 && b();
        if (z9) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return z9;
    }
}
