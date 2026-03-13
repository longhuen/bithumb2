package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class L0 extends B0 implements M0 {
    public L0() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetModuleServiceCallback");
    }

    @Override // com.google.android.play.core.internal.B0
    protected final boolean q(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        switch (i7) {
            case 2:
                y3(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 3:
                c(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 4:
                R1(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 5:
                d0(parcel.createTypedArrayList(Bundle.CREATOR));
                return true;
            case 6:
                Parcelable.Creator creator = Bundle.CREATOR;
                b2((Bundle) C0.a(parcel, creator), (Bundle) C0.a(parcel, creator));
                return true;
            case 7:
                d((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 8:
                Parcelable.Creator creator2 = Bundle.CREATOR;
                j1((Bundle) C0.a(parcel, creator2), (Bundle) C0.a(parcel, creator2));
                return true;
            case 9:
            default:
                return false;
            case 10:
                Parcelable.Creator creator3 = Bundle.CREATOR;
                v1((Bundle) C0.a(parcel, creator3), (Bundle) C0.a(parcel, creator3));
                return true;
            case 11:
                Parcelable.Creator creator4 = Bundle.CREATOR;
                K1((Bundle) C0.a(parcel, creator4), (Bundle) C0.a(parcel, creator4));
                return true;
            case 12:
                Parcelable.Creator creator5 = Bundle.CREATOR;
                d2((Bundle) C0.a(parcel, creator5), (Bundle) C0.a(parcel, creator5));
                return true;
            case 13:
                Parcelable.Creator creator6 = Bundle.CREATOR;
                J0((Bundle) C0.a(parcel, creator6), (Bundle) C0.a(parcel, creator6));
                return true;
            case 14:
                Parcelable.Creator creator7 = Bundle.CREATOR;
                z0((Bundle) C0.a(parcel, creator7), (Bundle) C0.a(parcel, creator7));
                return true;
            case 15:
                e((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
        }
    }
}
