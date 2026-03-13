package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends C6474a implements A {
    y(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.A
    public final void g0(Bundle bundle, C c7) throws RemoteException {
        Parcel parcelQ = q();
        p.c(parcelQ, bundle);
        parcelQ.writeStrongBinder(c7);
        y(2, parcelQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.A
    public final void p(Bundle bundle, E e7) throws RemoteException {
        Parcel parcelQ = q();
        p.c(parcelQ, bundle);
        parcelQ.writeStrongBinder(e7);
        y(3, parcelQ);
    }
}
