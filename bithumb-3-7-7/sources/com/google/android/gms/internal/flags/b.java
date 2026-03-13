package com.google.android.gms.internal.flags;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public class b extends Binder implements IInterface {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static d f95529l;

    protected b(String str) {
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i7, parcel, parcel2, i8)) {
            return true;
        }
        return q(i7, parcel, parcel2, i8);
    }

    protected boolean q(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        return false;
    }
}
