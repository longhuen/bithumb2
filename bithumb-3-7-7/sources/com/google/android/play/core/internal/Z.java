package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Z extends A0 implements InterfaceC6412c0 {
    Z(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void D3(String str, List list, Bundle bundle, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6416e0);
        y(2, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void I0(String str, List list, Bundle bundle, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6416e0);
        y(14, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void X1(String str, int i7, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeInt(i7);
        C0.c(parcelQ, interfaceC6416e0);
        y(5, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void d1(String str, int i7, Bundle bundle, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeInt(i7);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6416e0);
        y(4, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void f3(String str, List list, Bundle bundle, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6416e0);
        y(7, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void k2(String str, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.c(parcelQ, interfaceC6416e0);
        y(6, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void t0(String str, List list, Bundle bundle, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6416e0);
        y(8, parcelQ);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6412c0
    public final void x0(String str, List list, Bundle bundle, InterfaceC6416e0 interfaceC6416e0) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        parcelQ.writeTypedList(list);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6416e0);
        y(13, parcelQ);
    }
}
