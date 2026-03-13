package com.google.android.play.core.install;

import O3.c;
import O3.f;
import com.google.android.play.core.tasks.zzj;

/* JADX INFO: loaded from: classes4.dex */
public class InstallException extends zzj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c
    private final int f100946a;

    public InstallException(@c int i7) {
        super(String.format("Install Error(%d): %s", Integer.valueOf(i7), f.a(i7)));
        if (i7 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
        this.f100946a = i7;
    }

    @Override // com.google.android.play.core.tasks.zzj
    @c
    public int a() {
        return this.f100946a;
    }
}
