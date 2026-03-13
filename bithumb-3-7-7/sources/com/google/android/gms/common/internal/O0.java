package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.C5881a;

/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends C5881a implements InterfaceC5841n {
    O0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC5841n
    public final Account zzb() throws RemoteException {
        Parcel parcelQ = q(2, T2());
        Account account = (Account) com.google.android.gms.internal.common.o.a(parcelQ, Account.CREATOR);
        parcelQ.recycle();
        return account;
    }
}
