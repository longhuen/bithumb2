package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.play.core.internal.C6421h;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6357r1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C6421h f100856c = new C6421h("PackageStateCache");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f100857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f100858b = -1;

    C6357r1(Context context) {
        this.f100857a = context;
    }

    public final synchronized int a() {
        if (this.f100858b == -1) {
            try {
                this.f100858b = this.f100857a.getPackageManager().getPackageInfo(this.f100857a.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                f100856c.b("The current version of the app could not be retrieved", new Object[0]);
            }
        }
        return this.f100858b;
    }
}
