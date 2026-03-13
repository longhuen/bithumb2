package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iI0 = SafeParcelReader.i0(parcel);
        String strG = null;
        IBinder iBinderY = null;
        boolean zP = false;
        boolean zP2 = false;
        boolean zP3 = false;
        boolean zP4 = false;
        while (parcel.dataPosition() < iI0) {
            int iX = SafeParcelReader.X(parcel);
            switch (SafeParcelReader.O(iX)) {
                case 1:
                    strG = SafeParcelReader.G(parcel, iX);
                    break;
                case 2:
                    zP = SafeParcelReader.P(parcel, iX);
                    break;
                case 3:
                    zP2 = SafeParcelReader.P(parcel, iX);
                    break;
                case 4:
                    iBinderY = SafeParcelReader.Y(parcel, iX);
                    break;
                case 5:
                    zP3 = SafeParcelReader.P(parcel, iX);
                    break;
                case 6:
                    zP4 = SafeParcelReader.P(parcel, iX);
                    break;
                default:
                    SafeParcelReader.h0(parcel, iX);
                    break;
            }
        }
        SafeParcelReader.N(parcel, iI0);
        return new zzo(strG, zP, zP2, iBinderY, zP3, zP4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzo[i7];
    }
}
