package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.f
    public final boolean b() throws RemoteException {
        Parcel parcelY = y(6, q());
        boolean zB = c.b(parcelY);
        parcelY.recycle();
        return zB;
    }

    @Override // com.google.android.gms.internal.ads_identifier.f
    public final boolean r0(boolean z7) throws RemoteException {
        Parcel parcelQ = q();
        c.a(parcelQ, true);
        Parcel parcelY = y(2, parcelQ);
        boolean zB = c.b(parcelY);
        parcelY.recycle();
        return zB;
    }

    @Override // com.google.android.gms.internal.ads_identifier.f
    public final String zzc() throws RemoteException {
        Parcel parcelY = y(1, q());
        String string = parcelY.readString();
        parcelY.recycle();
        return string;
    }
}
