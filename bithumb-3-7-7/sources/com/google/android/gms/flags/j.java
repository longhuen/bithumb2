package com.google.android.gms.flags;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.gms.internal.flags.a implements h {
    j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.flags.IFlagProvider");
    }

    @Override // com.google.android.gms.flags.h
    public final boolean getBooleanFlagValue(String str, boolean z7, int i7) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        com.google.android.gms.internal.flags.c.a(parcelQ, z7);
        parcelQ.writeInt(i7);
        Parcel parcelY = y(2, parcelQ);
        boolean zC = com.google.android.gms.internal.flags.c.c(parcelY);
        parcelY.recycle();
        return zC;
    }

    @Override // com.google.android.gms.flags.h
    public final int getIntFlagValue(String str, int i7, int i8) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeInt(i7);
        parcelQ.writeInt(i8);
        Parcel parcelY = y(3, parcelQ);
        int i9 = parcelY.readInt();
        parcelY.recycle();
        return i9;
    }

    @Override // com.google.android.gms.flags.h
    public final long getLongFlagValue(String str, long j7, int i7) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeLong(j7);
        parcelQ.writeInt(i7);
        Parcel parcelY = y(4, parcelQ);
        long j8 = parcelY.readLong();
        parcelY.recycle();
        return j8;
    }

    @Override // com.google.android.gms.flags.h
    public final String getStringFlagValue(String str, String str2, int i7) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeString(str2);
        parcelQ.writeInt(i7);
        Parcel parcelY = y(5, parcelQ);
        String string = parcelY.readString();
        parcelY.recycle();
        return string;
    }

    @Override // com.google.android.gms.flags.h
    public final void init(com.google.android.gms.dynamic.d dVar) throws RemoteException {
        Parcel parcelQ = q();
        com.google.android.gms.internal.flags.c.b(parcelQ, dVar);
        Q(1, parcelQ);
    }
}
