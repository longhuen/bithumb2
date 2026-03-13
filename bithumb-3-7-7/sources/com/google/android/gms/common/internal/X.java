package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class X implements Parcelable.Creator<MethodInvocation> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MethodInvocation createFromParcel(Parcel parcel) {
        int iI0 = SafeParcelReader.i0(parcel);
        long jC0 = 0;
        long jC02 = 0;
        String strG = null;
        String strG2 = null;
        int iZ = 0;
        int iZ2 = 0;
        int iZ3 = 0;
        int iZ4 = 0;
        int iZ5 = -1;
        while (parcel.dataPosition() < iI0) {
            int iX = SafeParcelReader.X(parcel);
            switch (SafeParcelReader.O(iX)) {
                case 1:
                    iZ = SafeParcelReader.Z(parcel, iX);
                    break;
                case 2:
                    iZ2 = SafeParcelReader.Z(parcel, iX);
                    break;
                case 3:
                    iZ3 = SafeParcelReader.Z(parcel, iX);
                    break;
                case 4:
                    jC0 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 5:
                    jC02 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 6:
                    strG = SafeParcelReader.G(parcel, iX);
                    break;
                case 7:
                    strG2 = SafeParcelReader.G(parcel, iX);
                    break;
                case 8:
                    iZ4 = SafeParcelReader.Z(parcel, iX);
                    break;
                case 9:
                    iZ5 = SafeParcelReader.Z(parcel, iX);
                    break;
                default:
                    SafeParcelReader.h0(parcel, iX);
                    break;
            }
        }
        SafeParcelReader.N(parcel, iI0);
        return new MethodInvocation(iZ, iZ2, iZ3, jC0, jC02, strG, strG2, iZ4, iZ5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MethodInvocation[] newArray(int i7) {
        return new MethodInvocation[i7];
    }
}
