package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IntegrityTokenResponse {
    public abstract Task<Integer> a(Activity activity, int i7);

    public abstract String b();
}
