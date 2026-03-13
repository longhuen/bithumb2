package com.bithumb.bithumbchart.indicator.upper;

import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private int[][] f43863d;

    public i(int i7, int i8, int i9) {
        this.f43860a = i7;
        this.f43861b = i8;
        this.f43862c = i9;
        int[][] iArr = new int[i7][];
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = this.f43861b;
            int[] iArr2 = new int[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                iArr2[i12] = this.f43862c;
            }
            iArr[i10] = iArr2;
        }
        this.f43863d = iArr;
    }

    public static /* synthetic */ i e(i iVar, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = iVar.f43860a;
        }
        if ((i10 & 2) != 0) {
            i8 = iVar.f43861b;
        }
        if ((i10 & 4) != 0) {
            i9 = iVar.f43862c;
        }
        return iVar.d(i7, i8, i9);
    }

    public final int a() {
        return this.f43860a;
    }

    public final int b() {
        return this.f43861b;
    }

    public final int c() {
        return this.f43862c;
    }

    @NotNull
    public final i d(int i7, int i8, int i9) {
        return new i(i7, i8, i9);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f43860a == iVar.f43860a && this.f43861b == iVar.f43861b && this.f43862c == iVar.f43862c;
    }

    public final int f(int i7, int i8) {
        if (i7 < 0 || i7 >= this.f43860a || i8 < 0 || i8 >= this.f43861b) {
            return 0;
        }
        return this.f43863d[i7][i8];
    }

    public final int g() {
        return this.f43861b;
    }

    public final int h() {
        return this.f43862c;
    }

    public int hashCode() {
        return (((this.f43860a * 31) + this.f43861b) * 31) + this.f43862c;
    }

    public final int i() {
        return this.f43860a;
    }

    public final void j() {
        int i7 = this.f43860a;
        int[][] iArr = new int[i7][];
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = this.f43861b;
            int[] iArr2 = new int[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                iArr2[i10] = 0;
            }
            iArr[i8] = iArr2;
        }
        this.f43863d = iArr;
    }

    public final void k(int i7, int i8, int i9) {
        if (i7 < 0 || i7 >= this.f43860a || i8 < 0 || i8 >= this.f43861b) {
            return;
        }
        this.f43863d[i7][i8] = i9;
    }

    @NotNull
    public String toString() {
        return dc.m992(-874588973) + this.f43860a + dc.m997(-721079747) + this.f43861b + dc.m991(-622233306) + this.f43862c + ")";
    }
}
