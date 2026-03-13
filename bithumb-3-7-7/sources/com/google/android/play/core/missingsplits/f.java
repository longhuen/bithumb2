package com.google.android.play.core.missingsplits;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import com.google.android.play.core.internal.C6421h;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class f implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6421h f101164e = new C6421h("MissingSplitsManagerImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f101165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runtime f101166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f101167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f101168d;

    f(Context context, Runtime runtime, d dVar, AtomicReference atomicReference) {
        this.f101165a = context;
        this.f101166b = runtime;
        this.f101167c = dVar;
        this.f101168d = atomicReference;
    }

    @TargetApi(21)
    private final List c() {
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) this.f101165a.getSystemService("activity")).getAppTasks();
        return appTasks != null ? appTasks : Collections.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    @Override // com.google.android.play.core.missingsplits.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.missingsplits.f.a():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    @Override // com.google.android.play.core.missingsplits.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            java.util.concurrent.atomic.AtomicReference r2 = r7.f101168d
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicReference r3 = r7.f101168d     // Catch: java.lang.Throwable -> L56
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L56
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L56
            if (r3 != 0) goto L9d
            java.util.concurrent.atomic.AtomicReference r3 = r7.f101168d     // Catch: java.lang.Throwable -> L56
            android.content.Context r4 = r7.f101165a     // Catch: java.lang.Throwable -> L56
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L56
            android.content.Context r5 = r7.f101165a     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            r6 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r5, r6)     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            if (r4 == 0) goto L82
            android.os.Bundle r4 = r4.metaData     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            if (r4 == 0) goto L82
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            java.lang.String r6 = "com.android.vending.splits.required"
            java.lang.Object r4 = r4.get(r6)     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            boolean r4 = r5.equals(r4)     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L84
            if (r4 == 0) goto L82
            android.content.Context r4 = r7.f101165a     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            android.content.Context r5 = r7.f101165a     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r1)     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            java.util.HashSet r5 = new java.util.HashSet     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            r5.<init>()     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            if (r4 == 0) goto L6d
            java.lang.String[] r4 = r4.splitNames     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            if (r4 == 0) goto L6d
            java.util.Collections.addAll(r5, r4)     // Catch: java.lang.Throwable -> L56 android.content.pm.PackageManager.NameNotFoundException -> L58
            goto L6d
        L56:
            r0 = move-exception
            goto Lab
        L58:
            com.google.android.play.core.internal.h r4 = com.google.android.play.core.missingsplits.f.f101164e     // Catch: java.lang.Throwable -> L56
            android.content.Context r5 = r7.f101165a     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L56
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L56
            r6[r1] = r5     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = "App '%s' is not found in PackageManager"
            r4.e(r5, r6)     // Catch: java.lang.Throwable -> L56
            java.util.Set r5 = java.util.Collections.emptySet()     // Catch: java.lang.Throwable -> L56
        L6d:
            boolean r4 = r5.isEmpty()     // Catch: java.lang.Throwable -> L56
            if (r4 != 0) goto L96
            int r4 = r5.size()     // Catch: java.lang.Throwable -> L56
            if (r4 != r0) goto L82
            java.lang.String r4 = ""
            boolean r4 = r5.contains(r4)     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L82
            goto L96
        L82:
            r0 = 0
            goto L96
        L84:
            com.google.android.play.core.internal.h r4 = com.google.android.play.core.missingsplits.f.f101164e     // Catch: java.lang.Throwable -> L56
            android.content.Context r5 = r7.f101165a     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L56
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L56
            r0[r1] = r5     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = "App '%s' is not found in the PackageManager"
            r4.e(r5, r0)     // Catch: java.lang.Throwable -> L56
            goto L82
        L96:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L56
            r3.set(r0)     // Catch: java.lang.Throwable -> L56
        L9d:
            java.util.concurrent.atomic.AtomicReference r0 = r7.f101168d     // Catch: java.lang.Throwable -> L56
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L56
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L56
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r0
        Lab:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.missingsplits.f.b():boolean");
    }
}
