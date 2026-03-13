package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C5853v;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "AppMetadataCreator")
@SafeParcelable.g({1, 17, 20})
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new e5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 2)
    public final String f97352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 3)
    public final String f97353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 4)
    public final String f97354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 5)
    public final String f97355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SafeParcelable.c(id = 6)
    public final long f97356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SafeParcelable.c(id = 7)
    public final long f97357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 8)
    public final String f97358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "true", id = 9)
    public final boolean f97359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SafeParcelable.c(id = 10)
    public final boolean f97360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SafeParcelable.c(defaultValueUnchecked = "Integer.MIN_VALUE", id = 11)
    public final long f97361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 12)
    public final String f97362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SafeParcelable.c(id = 13)
    @Deprecated
    public final long f97363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SafeParcelable.c(id = 14)
    public final long f97364m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SafeParcelable.c(id = 15)
    public final int f97365n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "true", id = 16)
    public final boolean f97366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @SafeParcelable.c(id = 18)
    public final boolean f97367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 19)
    public final String f97368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 21)
    public final Boolean f97369r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @SafeParcelable.c(id = 22)
    public final long f97370s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 23)
    public final List f97371t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 24)
    public final String f97372u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "", id = 25)
    public final String f97373v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "", id = 26)
    public final String f97374w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 27)
    public final String f97375x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "false", id = 28)
    public final boolean f97376y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @SafeParcelable.c(id = 29)
    public final long f97377z;

    zzq(@androidx.annotation.P String str, @androidx.annotation.P String str2, @androidx.annotation.P String str3, long j7, @androidx.annotation.P String str4, long j8, long j9, @androidx.annotation.P String str5, boolean z7, boolean z8, @androidx.annotation.P String str6, long j10, long j11, int i7, boolean z9, boolean z10, @androidx.annotation.P String str7, @androidx.annotation.P Boolean bool, long j12, @androidx.annotation.P List list, @androidx.annotation.P String str8, String str9, String str10, @androidx.annotation.P String str11, boolean z11, long j13) {
        C5853v.l(str);
        this.f97352a = str;
        this.f97353b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f97354c = str3;
        this.f97361j = j7;
        this.f97355d = str4;
        this.f97356e = j8;
        this.f97357f = j9;
        this.f97358g = str5;
        this.f97359h = z7;
        this.f97360i = z8;
        this.f97362k = str6;
        this.f97363l = 0L;
        this.f97364m = j11;
        this.f97365n = i7;
        this.f97366o = z9;
        this.f97367p = z10;
        this.f97368q = str7;
        this.f97369r = bool;
        this.f97370s = j12;
        this.f97371t = list;
        this.f97372u = null;
        this.f97373v = str9;
        this.f97374w = str10;
        this.f97375x = str11;
        this.f97376y = z11;
        this.f97377z = j13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.Y(parcel, 2, this.f97352a, false);
        C7890a.Y(parcel, 3, this.f97353b, false);
        C7890a.Y(parcel, 4, this.f97354c, false);
        C7890a.Y(parcel, 5, this.f97355d, false);
        C7890a.K(parcel, 6, this.f97356e);
        C7890a.K(parcel, 7, this.f97357f);
        C7890a.Y(parcel, 8, this.f97358g, false);
        C7890a.g(parcel, 9, this.f97359h);
        C7890a.g(parcel, 10, this.f97360i);
        C7890a.K(parcel, 11, this.f97361j);
        C7890a.Y(parcel, 12, this.f97362k, false);
        C7890a.K(parcel, 13, this.f97363l);
        C7890a.K(parcel, 14, this.f97364m);
        C7890a.F(parcel, 15, this.f97365n);
        C7890a.g(parcel, 16, this.f97366o);
        C7890a.g(parcel, 18, this.f97367p);
        C7890a.Y(parcel, 19, this.f97368q, false);
        C7890a.j(parcel, 21, this.f97369r, false);
        C7890a.K(parcel, 22, this.f97370s);
        C7890a.a0(parcel, 23, this.f97371t, false);
        C7890a.Y(parcel, 24, this.f97372u, false);
        C7890a.Y(parcel, 25, this.f97373v, false);
        C7890a.Y(parcel, 26, this.f97374w, false);
        C7890a.Y(parcel, 27, this.f97375x, false);
        C7890a.g(parcel, 28, this.f97376y);
        C7890a.K(parcel, 29, this.f97377z);
        C7890a.b(parcel, iA);
    }

    @SafeParcelable.b
    zzq(@androidx.annotation.P @SafeParcelable.e(id = 2) String str, @androidx.annotation.P @SafeParcelable.e(id = 3) String str2, @androidx.annotation.P @SafeParcelable.e(id = 4) String str3, @androidx.annotation.P @SafeParcelable.e(id = 5) String str4, @SafeParcelable.e(id = 6) long j7, @SafeParcelable.e(id = 7) long j8, @androidx.annotation.P @SafeParcelable.e(id = 8) String str5, @SafeParcelable.e(id = 9) boolean z7, @SafeParcelable.e(id = 10) boolean z8, @SafeParcelable.e(id = 11) long j9, @androidx.annotation.P @SafeParcelable.e(id = 12) String str6, @SafeParcelable.e(id = 13) long j10, @SafeParcelable.e(id = 14) long j11, @SafeParcelable.e(id = 15) int i7, @SafeParcelable.e(id = 16) boolean z9, @SafeParcelable.e(id = 18) boolean z10, @androidx.annotation.P @SafeParcelable.e(id = 19) String str7, @androidx.annotation.P @SafeParcelable.e(id = 21) Boolean bool, @SafeParcelable.e(id = 22) long j12, @androidx.annotation.P @SafeParcelable.e(id = 23) List list, @androidx.annotation.P @SafeParcelable.e(id = 24) String str8, @SafeParcelable.e(id = 25) String str9, @SafeParcelable.e(id = 26) String str10, @SafeParcelable.e(id = 27) String str11, @SafeParcelable.e(id = 28) boolean z11, @SafeParcelable.e(id = 29) long j13) {
        this.f97352a = str;
        this.f97353b = str2;
        this.f97354c = str3;
        this.f97361j = j9;
        this.f97355d = str4;
        this.f97356e = j7;
        this.f97357f = j8;
        this.f97358g = str5;
        this.f97359h = z7;
        this.f97360i = z8;
        this.f97362k = str6;
        this.f97363l = j10;
        this.f97364m = j11;
        this.f97365n = i7;
        this.f97366o = z9;
        this.f97367p = z10;
        this.f97368q = str7;
        this.f97369r = bool;
        this.f97370s = j12;
        this.f97371t = list;
        this.f97372u = str8;
        this.f97373v = str9;
        this.f97374w = str10;
        this.f97375x = str11;
        this.f97376y = z11;
        this.f97377z = j13;
    }
}
