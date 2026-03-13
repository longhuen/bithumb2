package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5777k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Status f94664c = new Status(8, "The connection to Google Play services was lost");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final Set<BasePendingResult<?>> f94665a = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C5774j1 f94666b = new C5774j1(this);

    final void a(BasePendingResult<? extends com.google.android.gms.common.api.q> basePendingResult) {
        this.f94665a.add(basePendingResult);
        basePendingResult.v(this.f94666b);
    }

    public final void b() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f94665a.toArray(new BasePendingResult[0])) {
            basePendingResult.v(null);
            if (basePendingResult.u()) {
                this.f94665a.remove(basePendingResult);
            }
        }
    }
}
