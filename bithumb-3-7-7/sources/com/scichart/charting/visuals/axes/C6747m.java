package com.scichart.charting.visuals.axes;

import android.text.Layout;
import java.util.Objects;

/* JADX INFO: renamed from: com.scichart.charting.visuals.axes.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C6747m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f124615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f124616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f124617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f124618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f124619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f124620f;

    public C6747m(int i7, Layout.Alignment alignment, int i8, int i9, int i10, int i11) {
        this.f124615a = i7;
        this.f124616b = alignment;
        this.f124617c = i8;
        this.f124618d = i9;
        this.f124619e = i10;
        this.f124620f = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6747m.class != obj.getClass()) {
            return false;
        }
        C6747m c6747m = (C6747m) obj;
        return this.f124615a == c6747m.f124615a && this.f124617c == c6747m.f124617c && this.f124618d == c6747m.f124618d && this.f124619e == c6747m.f124619e && this.f124620f == c6747m.f124620f && this.f124616b == c6747m.f124616b;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f124615a), this.f124616b, Integer.valueOf(this.f124617c), Integer.valueOf(this.f124618d), Integer.valueOf(this.f124619e), Integer.valueOf(this.f124620f));
    }

    public C6747m(int i7, int i8, int i9, int i10, int i11) {
        this(i7, Layout.Alignment.ALIGN_NORMAL, i8, i9, i10, i11);
    }
}
