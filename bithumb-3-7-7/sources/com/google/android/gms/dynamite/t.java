package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.internal.common.C5881a;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends C5881a implements IInterface {
    t(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final com.google.android.gms.dynamic.d I3(com.google.android.gms.dynamic.d dVar, String str, int i7, com.google.android.gms.dynamic.d dVar2) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(i7);
        com.google.android.gms.internal.common.o.e(parcelT2, dVar2);
        Parcel parcelQ = q(2, parcelT2);
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }

    public final com.google.android.gms.dynamic.d J3(com.google.android.gms.dynamic.d dVar, String str, int i7, com.google.android.gms.dynamic.d dVar2) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(i7);
        com.google.android.gms.internal.common.o.e(parcelT2, dVar2);
        Parcel parcelQ = q(3, parcelT2);
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }
}
