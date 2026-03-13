package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.P;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zav;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "SignInResponseCreator")
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.h(id = 1)
    final int f97415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getConnectionResult", id = 2)
    private final ConnectionResult f97416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @P
    @SafeParcelable.c(getter = "getResolveAccountResponse", id = 3)
    private final zav f97417c;

    @SafeParcelable.b
    zak(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) ConnectionResult connectionResult, @P @SafeParcelable.e(id = 3) zav zavVar) {
        this.f97415a = i7;
        this.f97416b = connectionResult;
        this.f97417c = zavVar;
    }

    public final ConnectionResult r() {
        return this.f97416b;
    }

    @P
    public final zav t() {
        return this.f97417c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f97415a);
        C7890a.S(parcel, 2, this.f97416b, i7, false);
        C7890a.S(parcel, 3, this.f97417c, i7, false);
        C7890a.b(parcel, iA);
    }
}
