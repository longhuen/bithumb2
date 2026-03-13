package com.scichart.charting.numerics.labelProviders;

import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DecimalFormat f124020a;

    public z() {
        this.f124020a = new DecimalFormat();
    }

    public final void a(String str) {
        synchronized (this.f124020a) {
            this.f124020a.applyPattern(str);
        }
    }

    public final String b(double d7) {
        String str;
        synchronized (this.f124020a) {
            str = this.f124020a.format(d7);
        }
        return str;
    }

    public z(String str) {
        this.f124020a = new DecimalFormat(str);
    }
}
