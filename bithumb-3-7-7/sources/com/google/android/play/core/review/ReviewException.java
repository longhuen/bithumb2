package com.google.android.play.core.review;

import com.google.android.play.core.tasks.zzj;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class ReviewException extends zzj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f101169a;

    public ReviewException(int i7) {
        super(String.format(Locale.getDefault(), "Review Error(%d): %s", Integer.valueOf(i7), R3.b.a(i7)));
        this.f101169a = i7;
    }

    @Override // com.google.android.play.core.tasks.zzj
    public int a() {
        return this.f101169a;
    }
}
