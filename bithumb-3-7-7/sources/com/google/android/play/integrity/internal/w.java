package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends o implements x {
    public w() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }

    @Override // com.google.android.play.integrity.internal.o
    protected final boolean q(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 2) {
            Bundle bundle = (Bundle) p.a(parcel, Bundle.CREATOR);
            p.b(parcel);
            e3(bundle);
            return true;
        }
        if (i7 == 3) {
            Bundle bundle2 = (Bundle) p.a(parcel, Bundle.CREATOR);
            p.b(parcel);
            m(bundle2);
            return true;
        }
        if (i7 == 4) {
            Bundle bundle3 = (Bundle) p.a(parcel, Bundle.CREATOR);
            p.b(parcel);
            n3(bundle3);
            return true;
        }
        if (i7 != 5) {
            return false;
        }
        Bundle bundle4 = (Bundle) p.a(parcel, Bundle.CREATOR);
        p.b(parcel);
        a(bundle4);
        return true;
    }
}
