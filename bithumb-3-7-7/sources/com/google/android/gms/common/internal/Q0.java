package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.internal.common.C5881a;

/* JADX INFO: loaded from: classes4.dex */
public final class Q0 extends C5881a implements InterfaceC5832i0 {
    Q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC5832i0
    public final com.google.android.gms.dynamic.d b() throws RemoteException {
        Parcel parcelQ = q(1, T2());
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC5832i0
    public final int zzc() throws RemoteException {
        Parcel parcelQ = q(2, T2());
        int i7 = parcelQ.readInt();
        parcelQ.recycle();
        return i7;
    }
}
