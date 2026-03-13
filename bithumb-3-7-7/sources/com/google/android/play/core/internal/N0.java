package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class N0 extends B0 implements O0 {
    public N0() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionService");
    }

    @Override // com.google.android.play.core.internal.B0
    protected final boolean q(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        P0 p02 = null;
        if (i7 == 2) {
            Bundle bundle = (Bundle) C0.a(parcel, Bundle.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
                p02 = iInterfaceQueryLocalInterface instanceof P0 ? (P0) iInterfaceQueryLocalInterface : new P0(strongBinder);
            }
            s1(bundle, p02);
            return true;
        }
        if (i7 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) C0.a(parcel, Bundle.CREATOR);
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
            p02 = iInterfaceQueryLocalInterface2 instanceof P0 ? (P0) iInterfaceQueryLocalInterface2 : new P0(strongBinder2);
        }
        f1(bundle2, p02);
        return true;
    }
}
