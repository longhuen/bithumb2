package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class e5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iI0 = SafeParcelReader.i0(parcel);
        long jC0 = 0;
        long jC02 = 0;
        long jC03 = 0;
        long jC04 = 0;
        long jC05 = 0;
        long jC06 = 0;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        Boolean boolQ = null;
        ArrayList<String> arrayListI = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = "";
        String strG11 = strG10;
        long jC07 = -2147483648L;
        boolean zP = true;
        boolean zP2 = false;
        int iZ = 0;
        boolean zP3 = true;
        boolean zP4 = false;
        boolean zP5 = false;
        while (parcel.dataPosition() < iI0) {
            int iX = SafeParcelReader.X(parcel);
            switch (SafeParcelReader.O(iX)) {
                case 2:
                    strG = SafeParcelReader.G(parcel, iX);
                    break;
                case 3:
                    strG2 = SafeParcelReader.G(parcel, iX);
                    break;
                case 4:
                    strG3 = SafeParcelReader.G(parcel, iX);
                    break;
                case 5:
                    strG4 = SafeParcelReader.G(parcel, iX);
                    break;
                case 6:
                    jC0 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 7:
                    jC02 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 8:
                    strG5 = SafeParcelReader.G(parcel, iX);
                    break;
                case 9:
                    zP = SafeParcelReader.P(parcel, iX);
                    break;
                case 10:
                    zP2 = SafeParcelReader.P(parcel, iX);
                    break;
                case 11:
                    jC07 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 12:
                    strG6 = SafeParcelReader.G(parcel, iX);
                    break;
                case 13:
                    jC03 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 14:
                    jC04 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 15:
                    iZ = SafeParcelReader.Z(parcel, iX);
                    break;
                case 16:
                    zP3 = SafeParcelReader.P(parcel, iX);
                    break;
                case 17:
                case 20:
                default:
                    SafeParcelReader.h0(parcel, iX);
                    break;
                case 18:
                    zP4 = SafeParcelReader.P(parcel, iX);
                    break;
                case 19:
                    strG7 = SafeParcelReader.G(parcel, iX);
                    break;
                case 21:
                    boolQ = SafeParcelReader.Q(parcel, iX);
                    break;
                case 22:
                    jC05 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 23:
                    arrayListI = SafeParcelReader.I(parcel, iX);
                    break;
                case 24:
                    strG8 = SafeParcelReader.G(parcel, iX);
                    break;
                case 25:
                    strG10 = SafeParcelReader.G(parcel, iX);
                    break;
                case 26:
                    strG11 = SafeParcelReader.G(parcel, iX);
                    break;
                case 27:
                    strG9 = SafeParcelReader.G(parcel, iX);
                    break;
                case 28:
                    zP5 = SafeParcelReader.P(parcel, iX);
                    break;
                case 29:
                    jC06 = SafeParcelReader.c0(parcel, iX);
                    break;
            }
        }
        SafeParcelReader.N(parcel, iI0);
        return new zzq(strG, strG2, strG3, strG4, jC0, jC02, strG5, zP, zP2, jC07, strG6, jC03, jC04, iZ, zP3, zP4, strG7, boolQ, jC05, arrayListI, strG8, strG10, strG11, strG9, zP5, jC06);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzq[i7];
    }
}
