package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C6474a implements IInterface {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IBinder f101441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f101442m;

    protected C6474a(IBinder iBinder, String str) {
        this.f101441l = iBinder;
        this.f101442m = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f101441l;
    }

    protected final Parcel q() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f101442m);
        return parcelObtain;
    }

    protected final void y(int i7, Parcel parcel) throws RemoteException {
        try {
            this.f101441l.transact(i7, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
