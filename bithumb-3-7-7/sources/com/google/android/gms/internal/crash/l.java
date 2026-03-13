package com.google.android.gms.internal.crash;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface l extends IInterface {
    void A0(boolean z7) throws RemoteException;

    void J2(List<String> list) throws RemoteException;

    void R0(com.google.android.gms.dynamic.d dVar) throws RemoteException;

    void S1(com.google.android.gms.dynamic.d dVar, zzk zzkVar) throws RemoteException;

    boolean b() throws RemoteException;

    void m3(boolean z7) throws RemoteException;

    void o3(String str, long j7, Bundle bundle) throws RemoteException;

    void s(String str) throws RemoteException;

    void v(String str) throws RemoteException;

    void x1(com.google.android.gms.dynamic.d dVar) throws RemoteException;
}
