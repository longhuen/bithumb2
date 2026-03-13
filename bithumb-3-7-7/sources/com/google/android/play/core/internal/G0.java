package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class G0 extends B0 implements H0 {
    public G0() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // com.google.android.play.core.internal.B0
    protected final boolean q(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 2) {
            e((Bundle) C0.a(parcel, Bundle.CREATOR));
            return true;
        }
        if (i7 != 3) {
            return false;
        }
        L((Bundle) C0.a(parcel, Bundle.CREATOR));
        return true;
    }
}
