package com.google.android.play.core.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public class A0 implements IInterface {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IBinder f101084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f101085m;

    protected A0(IBinder iBinder, String str) {
        this.f101084l = iBinder;
        this.f101085m = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f101084l;
    }

    protected final Parcel q() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f101085m);
        return parcelObtain;
    }

    protected final void y(int i7, Parcel parcel) throws RemoteException {
        try {
            this.f101084l.transact(i7, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
