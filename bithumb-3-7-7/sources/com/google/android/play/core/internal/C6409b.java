package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.play.core.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6409b extends A0 implements InterfaceC6413d {
    C6409b(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // com.google.android.play.core.internal.InterfaceC6413d
    public final void U1(String str, Bundle bundle, InterfaceC6417f interfaceC6417f) throws RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        C0.b(parcelQ, bundle);
        C0.c(parcelQ, interfaceC6417f);
        y(2, parcelQ);
    }
}
