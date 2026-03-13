package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.C6292l;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
abstract class u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f101073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f101074c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.B("dialogShownLock")
    private boolean f101076e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.F f101072a = new com.google.android.play.integrity.internal.F("IntegrityDialogWrapper");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f101075d = new Object();

    u0(String str, long j7) {
        this.f101073b = str;
        this.f101074c = j7;
    }

    public final Task a(Activity activity, int i7) {
        synchronized (this.f101075d) {
            try {
                if (this.f101076e) {
                    return C6292l.g(0);
                }
                this.f101076e = true;
                this.f101072a.a("checkAndShowDialog(%s)", Integer.valueOf(i7));
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i7);
                bundle.putString("package.name", this.f101073b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 3);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f101074c);
                return b(activity, bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    abstract Task b(Activity activity, Bundle bundle);
}
