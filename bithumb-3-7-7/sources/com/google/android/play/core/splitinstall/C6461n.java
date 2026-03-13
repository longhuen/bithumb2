package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.play.core.internal.t0;
import java.io.File;

/* JADX INFO: renamed from: com.google.android.play.core.splitinstall.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6461n implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f101299a;

    public C6461n(t0 t0Var) {
        this.f101299a = t0Var;
    }

    @Override // com.google.android.play.core.internal.t0
    @androidx.annotation.P
    public final /* bridge */ /* synthetic */ Object zza() {
        String string;
        Context contextA = ((C6459l) this.f101299a).a();
        try {
            Bundle bundle = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(contextA.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
