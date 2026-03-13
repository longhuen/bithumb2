package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5957h0 extends O implements InterfaceC5975j0 {
    C5957h0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC5975j0
    public final void u(Bundle bundle) throws RemoteException {
        Parcel parcelQ = q();
        Q.d(parcelQ, bundle);
        Q(1, parcelQ);
    }
}
