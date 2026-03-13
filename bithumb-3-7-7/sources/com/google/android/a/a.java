package com.google.android.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IBinder f92977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f92978m = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    protected a(IBinder iBinder) {
        this.f92977l = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f92977l;
    }

    protected final Parcel q() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f92978m);
        return parcelObtain;
    }

    protected final Parcel y(Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f92977l.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e7) {
                parcelObtain.recycle();
                throw e7;
            }
        } finally {
            parcel.recycle();
        }
    }
}
