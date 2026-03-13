package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6029p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iI0 = SafeParcelReader.i0(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        Bundle bundleG = null;
        String strG4 = null;
        long jC0 = 0;
        long jC02 = 0;
        boolean zP = false;
        while (parcel.dataPosition() < iI0) {
            int iX = SafeParcelReader.X(parcel);
            switch (SafeParcelReader.O(iX)) {
                case 1:
                    jC0 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 2:
                    jC02 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 3:
                    zP = SafeParcelReader.P(parcel, iX);
                    break;
                case 4:
                    strG = SafeParcelReader.G(parcel, iX);
                    break;
                case 5:
                    strG2 = SafeParcelReader.G(parcel, iX);
                    break;
                case 6:
                    strG3 = SafeParcelReader.G(parcel, iX);
                    break;
                case 7:
                    bundleG = SafeParcelReader.g(parcel, iX);
                    break;
                case 8:
                    strG4 = SafeParcelReader.G(parcel, iX);
                    break;
                default:
                    SafeParcelReader.h0(parcel, iX);
                    break;
            }
        }
        SafeParcelReader.N(parcel, iI0);
        return new zzcl(jC0, jC02, zP, strG, strG2, strG3, bundleG, strG4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzcl[i7];
    }
}
