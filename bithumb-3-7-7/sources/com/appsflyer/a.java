package com.appsflyer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    public static /* synthetic */ int a(double d7) {
        long jDoubleToLongBits = Double.doubleToLongBits(d7);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
