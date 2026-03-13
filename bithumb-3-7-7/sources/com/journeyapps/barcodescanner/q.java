package com.journeyapps.barcodescanner;

import android.os.Looper;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class q {
    public static void a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException(dc.m985(-85919084));
        }
    }
}
