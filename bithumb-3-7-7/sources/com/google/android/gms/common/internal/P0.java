package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.common.C5881a;

/* JADX INFO: loaded from: classes4.dex */
public final class P0 extends C5881a implements InterfaceC5843o {
    P0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICancelToken");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC5843o
    public final void cancel() throws RemoteException {
        Q(2, T2());
    }
}
