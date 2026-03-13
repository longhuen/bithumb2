package com.google.android.gms.flags;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface h extends IInterface {
    boolean getBooleanFlagValue(String str, boolean z7, int i7) throws RemoteException;

    int getIntFlagValue(String str, int i7, int i8) throws RemoteException;

    long getLongFlagValue(String str, long j7, int i7) throws RemoteException;

    String getStringFlagValue(String str, String str2, int i7) throws RemoteException;

    void init(com.google.android.gms.dynamic.d dVar) throws RemoteException;
}
