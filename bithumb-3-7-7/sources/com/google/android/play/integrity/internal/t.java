package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends C6474a implements v {
    t(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.v
    public final void Y2(Bundle bundle, x xVar) throws RemoteException {
        Parcel parcelQ = q();
        p.c(parcelQ, bundle);
        parcelQ.writeStrongBinder(xVar);
        y(2, parcelQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.v
    public final void k3(Bundle bundle, x xVar) throws RemoteException {
        Parcel parcelQ = q();
        p.c(parcelQ, bundle);
        parcelQ.writeStrongBinder(xVar);
        y(3, parcelQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.v
    public final void p(Bundle bundle, E e7) throws RemoteException {
        Parcel parcelQ = q();
        p.c(parcelQ, bundle);
        parcelQ.writeStrongBinder(e7);
        y(6, parcelQ);
    }
}
