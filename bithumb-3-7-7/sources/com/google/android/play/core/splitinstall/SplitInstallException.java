package com.google.android.play.core.splitinstall;

import com.google.android.play.core.tasks.zzj;

/* JADX INFO: loaded from: classes4.dex */
public class SplitInstallException extends zzj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @T3.a
    private final int f101231a;

    public SplitInstallException(@T3.a int i7) {
        super(String.format("Split Install Error(%d): %s", Integer.valueOf(i7), T3.c.b(i7)));
        if (i7 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
        this.f101231a = i7;
    }

    @Override // com.google.android.play.core.tasks.zzj
    @T3.a
    public int a() {
        return this.f101231a;
    }
}
