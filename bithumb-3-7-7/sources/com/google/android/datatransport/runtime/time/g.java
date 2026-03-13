package com.google.android.datatransport.runtime.time;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class g implements a {
    @Override // com.google.android.datatransport.runtime.time.a
    public long Y() {
        return SystemClock.elapsedRealtime();
    }
}
