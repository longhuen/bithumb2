package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class D0 extends A0 implements F0 {
    D0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    @Override // com.google.android.play.core.internal.F0
    public final void d3(String str, Bundle bundle, H0 h02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, h02);
        y(2, parcelQ);
    }

    @Override // com.google.android.play.core.internal.F0
    public final void x3(String str, Bundle bundle, H0 h02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, h02);
        y(3, parcelQ);
    }
}
