package com.kakao.ad.e;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f106556a = "KakaoAdTracker";

    @Override // com.kakao.ad.e.a
    public void a(int i7, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.o(message, "message");
        if (i7 == 2) {
            Log.e(this.f106556a, message, th);
            return;
        }
        if (i7 == 4) {
            Log.w(this.f106556a, message, th);
            return;
        }
        if (i7 == 8) {
            Log.i(this.f106556a, message, th);
        } else if (i7 == 16) {
            Log.d(this.f106556a, message, th);
        } else {
            if (i7 != 32) {
                return;
            }
            Log.v(this.f106556a, message, th);
        }
    }
}
