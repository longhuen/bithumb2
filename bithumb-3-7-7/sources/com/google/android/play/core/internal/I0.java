package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class I0 extends A0 implements K0 {
    I0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
    }

    @Override // com.google.android.play.core.internal.K0
    public final void G1(String str, Bundle bundle, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, m02);
        y(10, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void H1(String str, Bundle bundle, Bundle bundle2, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.b(parcelQ, bundle2);
        C0.c(parcelQ, m02);
        y(9, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void S2(String str, Bundle bundle, Bundle bundle2, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.b(parcelQ, bundle2);
        C0.c(parcelQ, m02);
        y(11, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void V1(String str, Bundle bundle, Bundle bundle2, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.b(parcelQ, bundle2);
        C0.c(parcelQ, m02);
        y(7, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void c3(String str, List list, Bundle bundle, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, m02);
        y(14, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void g1(String str, List list, Bundle bundle, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, m02);
        y(12, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void i1(String str, Bundle bundle, Bundle bundle2, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.b(parcelQ, bundle2);
        C0.c(parcelQ, m02);
        y(6, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void o0(String str, Bundle bundle, Bundle bundle2, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.b(parcelQ, bundle2);
        C0.c(parcelQ, m02);
        y(13, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void w1(String str, List list, Bundle bundle, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, m02);
        y(2, parcelQ);
    }

    @Override // com.google.android.play.core.internal.K0
    public final void w2(String str, Bundle bundle, M0 m02) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, m02);
        y(5, parcelQ);
    }
}
