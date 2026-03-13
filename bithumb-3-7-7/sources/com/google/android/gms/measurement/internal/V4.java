package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
public final class V4 implements Parcelable.Creator {
    static void a(zzlk zzlkVar, Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, zzlkVar.f97345a);
        C7890a.Y(parcel, 2, zzlkVar.f97346b, false);
        C7890a.K(parcel, 3, zzlkVar.f97347c);
        C7890a.N(parcel, 4, zzlkVar.f97348d, false);
        C7890a.z(parcel, 5, null, false);
        C7890a.Y(parcel, 6, zzlkVar.f97349e, false);
        C7890a.Y(parcel, 7, zzlkVar.f97350f, false);
        C7890a.u(parcel, 8, zzlkVar.f97351g, false);
        C7890a.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iI0 = SafeParcelReader.i0(parcel);
        String strG = null;
        Long lD0 = null;
        Float fW = null;
        String strG2 = null;
        String strG3 = null;
        Double dU = null;
        long jC0 = 0;
        int iZ = 0;
        while (parcel.dataPosition() < iI0) {
            int iX = SafeParcelReader.X(parcel);
            switch (SafeParcelReader.O(iX)) {
                case 1:
                    iZ = SafeParcelReader.Z(parcel, iX);
                    break;
                case 2:
                    strG = SafeParcelReader.G(parcel, iX);
                    break;
                case 3:
                    jC0 = SafeParcelReader.c0(parcel, iX);
                    break;
                case 4:
                    lD0 = SafeParcelReader.d0(parcel, iX);
                    break;
                case 5:
                    fW = SafeParcelReader.W(parcel, iX);
                    break;
                case 6:
                    strG2 = SafeParcelReader.G(parcel, iX);
                    break;
                case 7:
                    strG3 = SafeParcelReader.G(parcel, iX);
                    break;
                case 8:
                    dU = SafeParcelReader.U(parcel, iX);
                    break;
                default:
                    SafeParcelReader.h0(parcel, iX);
                    break;
            }
        }
        SafeParcelReader.N(parcel, iI0);
        return new zzlk(iZ, strG, jC0, lD0, fW, strG2, strG3, dU);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzlk[i7];
    }
}
