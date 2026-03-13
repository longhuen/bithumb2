package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6399s extends IntegrityTokenResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f101055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f101056b;

    C6399s(String str, u0 u0Var) {
        this.f101055a = str;
        this.f101056b = u0Var;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final Task<Integer> a(Activity activity, int i7) {
        return this.f101056b.a(activity, i7);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String b() {
        return this.f101055a;
    }
}
