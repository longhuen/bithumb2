package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.P;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "AuthAccountResultCreator")
public final class zaa extends AbstractSafeParcelable implements q {
    public static final Parcelable.Creator<zaa> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.h(id = 1)
    final int f97408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getConnectionResultCode", id = 2)
    private int f97409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @P
    @SafeParcelable.c(getter = "getRawAuthResolutionIntent", id = 3)
    private Intent f97410c;

    public zaa() {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.q
    public final Status getStatus() {
        return this.f97409b == 0 ? Status.f94322f : Status.f94326j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f97408a);
        C7890a.F(parcel, 2, this.f97409b);
        C7890a.S(parcel, 3, this.f97410c, i7, false);
        C7890a.b(parcel, iA);
    }

    @SafeParcelable.b
    zaa(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) int i8, @P @SafeParcelable.e(id = 3) Intent intent) {
        this.f97408a = i7;
        this.f97409b = i8;
        this.f97410c = intent;
    }
}
