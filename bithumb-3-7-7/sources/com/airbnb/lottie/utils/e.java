package com.airbnb.lottie.utils;

import android.util.Log;
import com.airbnb.lottie.C2176e;
import com.airbnb.lottie.Q;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f36350a = new HashSet();

    @Override // com.airbnb.lottie.Q
    public void a(String str) {
        d(str, null);
    }

    @Override // com.airbnb.lottie.Q
    public void b(String str, Throwable th) {
        if (C2176e.f35803a) {
            Log.d(C2176e.f35804b, str, th);
        }
    }

    @Override // com.airbnb.lottie.Q
    public void c(String str) {
        e(str, null);
    }

    @Override // com.airbnb.lottie.Q
    public void d(String str, Throwable th) {
        Set<String> set = f36350a;
        if (set.contains(str)) {
            return;
        }
        Log.w(C2176e.f35804b, str, th);
        set.add(str);
    }

    @Override // com.airbnb.lottie.Q
    public void e(String str, Throwable th) {
        if (C2176e.f35803a) {
            Log.d(C2176e.f35804b, str, th);
        }
    }
}
