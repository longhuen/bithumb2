package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class P0 extends A0 implements IInterface {
    P0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
    }

    public final void d(Bundle bundle) throws RemoteException {
        Parcel parcelQ = q();
        C0.b(parcelQ, bundle);
        y(3, parcelQ);
    }

    public final void d2(Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelQ = q();
        C0.b(parcelQ, bundle);
        C0.b(parcelQ, bundle2);
        y(2, parcelQ);
    }

    public final void e(Bundle bundle) throws RemoteException {
        Parcel parcelQ = q();
        C0.b(parcelQ, bundle);
        y(4, parcelQ);
    }
}
