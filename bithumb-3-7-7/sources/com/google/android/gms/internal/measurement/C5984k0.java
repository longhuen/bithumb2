package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5984k0 extends O implements InterfaceC6002m0 {
    C5984k0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6002m0
    public final void Z(String str, String str2, Bundle bundle, long j7) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeString(str2);
        Q.d(parcelQ, bundle);
        parcelQ.writeLong(j7);
        Q(1, parcelQ);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6002m0
    public final int b() throws RemoteException {
        Parcel parcelY = y(2, q());
        int i7 = parcelY.readInt();
        parcelY.recycle();
        return i7;
    }
}
