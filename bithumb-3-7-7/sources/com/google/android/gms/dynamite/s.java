package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.internal.common.C5881a;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends C5881a implements IInterface {
    s(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int I3() throws RemoteException {
        Parcel parcelQ = q(6, T2());
        int i7 = parcelQ.readInt();
        parcelQ.recycle();
        return i7;
    }

    public final int J3(com.google.android.gms.dynamic.d dVar, String str, boolean z7) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(z7 ? 1 : 0);
        Parcel parcelQ = q(3, parcelT2);
        int i7 = parcelQ.readInt();
        parcelQ.recycle();
        return i7;
    }

    public final int K3(com.google.android.gms.dynamic.d dVar, String str, boolean z7) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(z7 ? 1 : 0);
        Parcel parcelQ = q(5, parcelT2);
        int i7 = parcelQ.readInt();
        parcelQ.recycle();
        return i7;
    }

    public final com.google.android.gms.dynamic.d L3(com.google.android.gms.dynamic.d dVar, String str, int i7) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(i7);
        Parcel parcelQ = q(2, parcelT2);
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }

    public final com.google.android.gms.dynamic.d M3(com.google.android.gms.dynamic.d dVar, String str, int i7, com.google.android.gms.dynamic.d dVar2) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(i7);
        com.google.android.gms.internal.common.o.e(parcelT2, dVar2);
        Parcel parcelQ = q(8, parcelT2);
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }

    public final com.google.android.gms.dynamic.d N3(com.google.android.gms.dynamic.d dVar, String str, int i7) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(i7);
        Parcel parcelQ = q(4, parcelT2);
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }

    public final com.google.android.gms.dynamic.d O3(com.google.android.gms.dynamic.d dVar, String str, boolean z7, long j7) throws RemoteException {
        Parcel parcelT2 = T2();
        com.google.android.gms.internal.common.o.e(parcelT2, dVar);
        parcelT2.writeString(str);
        parcelT2.writeInt(z7 ? 1 : 0);
        parcelT2.writeLong(j7);
        Parcel parcelQ = q(7, parcelT2);
        com.google.android.gms.dynamic.d dVarY = d.a.y(parcelQ.readStrongBinder());
        parcelQ.recycle();
        return dVarY;
    }
}
