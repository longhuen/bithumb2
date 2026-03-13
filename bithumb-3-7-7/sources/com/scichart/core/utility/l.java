package com.scichart.core.utility;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class l implements h {
    @Override // com.scichart.core.utility.h
    public void a(String str, String str2, Object... objArr) {
        Log.i(str, String.format(str2, objArr));
    }

    @Override // com.scichart.core.utility.h
    public void b(String str, String str2, Object... objArr) {
        Log.w(str, String.format(str2, objArr));
    }

    @Override // com.scichart.core.utility.h
    public void c(String str, Exception exc) {
        Log.e(str, exc.getMessage(), exc);
    }

    @Override // com.scichart.core.utility.h
    public void d(String str, String str2, Object... objArr) {
        Log.e(str, String.format(str2, objArr));
    }
}
