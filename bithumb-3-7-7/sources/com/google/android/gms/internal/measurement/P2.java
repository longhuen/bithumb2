package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class P2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.collection.m f95863a;

    P2(androidx.collection.m mVar) {
        this.f95863a = mVar;
    }

    @y5.h
    public final String a(@y5.h Uri uri, @y5.h String str, @y5.h String str2, String str3) {
        androidx.collection.m mVar;
        if (uri != null) {
            mVar = (androidx.collection.m) this.f95863a.get(uri.toString());
        } else {
            mVar = null;
        }
        if (mVar == null) {
            return null;
        }
        return (String) mVar.get("".concat(str3));
    }
}
