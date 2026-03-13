package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.play.core.internal.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC6414d0 extends B0 implements InterfaceC6416e0 {
    public AbstractBinderC6414d0() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // com.google.android.play.core.internal.B0
    protected final boolean q(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        switch (i7) {
            case 2:
                k1(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 3:
                L0(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 4:
                c(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 5:
                F1(parcel.readInt(), (Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 6:
                a1((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 7:
                a0(parcel.createTypedArrayList(Bundle.CREATOR));
                return true;
            case 8:
                s2((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 9:
                e((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 10:
                M0((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 11:
                t1((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 12:
                d((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            case 13:
                u((Bundle) C0.a(parcel, Bundle.CREATOR));
                return true;
            default:
                return false;
        }
    }
}
