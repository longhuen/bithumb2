package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6233s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iI0 = SafeParcelReader.i0(parcel);
        Bundle bundleG = null;
        while (parcel.dataPosition() < iI0) {
            int iX = SafeParcelReader.X(parcel);
            if (SafeParcelReader.O(iX) != 2) {
                SafeParcelReader.h0(parcel, iX);
            } else {
                bundleG = SafeParcelReader.g(parcel, iX);
            }
        }
        SafeParcelReader.N(parcel, iI0);
        return new zzas(bundleG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzas[i7];
    }
}
