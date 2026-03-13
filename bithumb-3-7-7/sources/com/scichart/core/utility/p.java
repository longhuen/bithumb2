package com.scichart.core.utility;

import android.util.Log;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p f125593b = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f125594a;

    private p() {
    }

    public static p b() {
        return f125593b;
    }

    public void a(Exception exc) {
        h hVar = this.f125594a;
        String strM996 = dc.m996(-61687574);
        if (hVar != null) {
            hVar.c(strM996, exc);
        } else {
            Log.e(strM996, null, exc);
        }
    }

    public void c(String str, String str2, Object... objArr) {
        h hVar = this.f125594a;
        if (hVar != null) {
            hVar.d(str, str2, objArr);
        } else {
            Log.e(str, String.format(str2, objArr));
        }
    }

    public void d(String str, String str2, Object... objArr) {
        h hVar = this.f125594a;
        if (hVar != null) {
            hVar.b(str, str2, objArr);
        }
    }

    public void e(h hVar) {
        f125593b.f125594a = hVar;
    }

    public void f(String str, String str2, Object... objArr) {
        h hVar = this.f125594a;
        if (hVar != null) {
            hVar.a(str, str2, objArr);
        }
    }
}
