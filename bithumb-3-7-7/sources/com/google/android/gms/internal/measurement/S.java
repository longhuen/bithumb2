package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class S extends O implements U {
    S(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final Bundle d(Bundle bundle) throws RemoteException {
        Parcel parcelQ = q();
        Q.d(parcelQ, bundle);
        Parcel parcelY = y(1, parcelQ);
        Bundle bundle2 = (Bundle) Q.a(parcelY, Bundle.CREATOR);
        parcelY.recycle();
        return bundle2;
    }
}
