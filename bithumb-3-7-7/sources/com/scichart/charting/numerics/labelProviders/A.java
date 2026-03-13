package com.scichart.charting.numerics.labelProviders;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SimpleDateFormat f123963a;

    public A(SimpleDateFormat simpleDateFormat) {
        this.f123963a = simpleDateFormat;
    }

    public final void a(String str) {
        synchronized (this.f123963a) {
            this.f123963a.applyPattern(str);
        }
    }

    public final String b(Date date) {
        String str;
        synchronized (this.f123963a) {
            str = this.f123963a.format(date);
        }
        return str;
    }
}
