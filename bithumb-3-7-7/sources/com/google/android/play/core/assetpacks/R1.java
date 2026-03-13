package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f100608a;

    public R1(Context context) {
        this.f100608a = context;
    }

    @androidx.annotation.P
    static String b(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                return null;
            }
            return bundle.getString("local_testing_dir");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    final Context a() {
        return this.f100608a;
    }
}
