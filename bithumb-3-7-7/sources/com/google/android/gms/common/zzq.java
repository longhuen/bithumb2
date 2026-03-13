package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "GoogleCertificatesLookupResponseCreator")
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new T();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "getResult", id = 1)
    private final boolean f95324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @y5.h
    @SafeParcelable.c(getter = "getErrorMessage", id = 2)
    private final String f95325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(getter = "getStatusValue", id = 3)
    private final int f95326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SafeParcelable.c(getter = "getFirstPartyStatusValue", id = 4)
    private final int f95327d;

    @SafeParcelable.b
    zzq(@SafeParcelable.e(id = 1) boolean z7, @SafeParcelable.e(id = 2) String str, @SafeParcelable.e(id = 3) int i7, @SafeParcelable.e(id = 4) int i8) {
        this.f95324a = z7;
        this.f95325b = str;
        this.f95326c = Z.a(i7) - 1;
        this.f95327d = G.a(i8) - 1;
    }

    public final int F() {
        return Z.a(this.f95326c);
    }

    @y5.h
    public final String r() {
        return this.f95325b;
    }

    public final boolean t() {
        return this.f95324a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.g(parcel, 1, this.f95324a);
        C7890a.Y(parcel, 2, this.f95325b, false);
        C7890a.F(parcel, 3, this.f95326c);
        C7890a.F(parcel, 4, this.f95327d);
        C7890a.b(parcel, iA);
    }

    public final int y() {
        return G.a(this.f95327d);
    }
}
