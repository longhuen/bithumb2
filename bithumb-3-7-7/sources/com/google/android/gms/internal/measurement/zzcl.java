package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "InitializationParamsCreator")
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new C6029p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(id = 1)
    public final long f96365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(id = 2)
    public final long f96366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(id = 3)
    public final boolean f96367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 4)
    public final String f96368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 5)
    public final String f96369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 6)
    public final String f96370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 7)
    public final Bundle f96371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 8)
    public final String f96372h;

    @SafeParcelable.b
    public zzcl(@SafeParcelable.e(id = 1) long j7, @SafeParcelable.e(id = 2) long j8, @SafeParcelable.e(id = 3) boolean z7, @androidx.annotation.P @SafeParcelable.e(id = 4) String str, @androidx.annotation.P @SafeParcelable.e(id = 5) String str2, @androidx.annotation.P @SafeParcelable.e(id = 6) String str3, @androidx.annotation.P @SafeParcelable.e(id = 7) Bundle bundle, @androidx.annotation.P @SafeParcelable.e(id = 8) String str4) {
        this.f96365a = j7;
        this.f96366b = j8;
        this.f96367c = z7;
        this.f96368d = str;
        this.f96369e = str2;
        this.f96370f = str3;
        this.f96371g = bundle;
        this.f96372h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.K(parcel, 1, this.f96365a);
        C7890a.K(parcel, 2, this.f96366b);
        C7890a.g(parcel, 3, this.f96367c);
        C7890a.Y(parcel, 4, this.f96368d, false);
        C7890a.Y(parcel, 5, this.f96369e, false);
        C7890a.Y(parcel, 6, this.f96370f, false);
        C7890a.k(parcel, 7, this.f96371g, false);
        C7890a.Y(parcel, 8, this.f96372h, false);
        C7890a.b(parcel, iA);
    }
}
