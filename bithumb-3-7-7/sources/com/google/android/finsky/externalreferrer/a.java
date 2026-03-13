package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.a.b;
import com.google.android.a.c;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: com.google.android.finsky.externalreferrer.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0848a extends b implements a {

        /* JADX INFO: renamed from: com.google.android.finsky.externalreferrer.a$a$a, reason: collision with other inner class name */
        public static class C0849a extends com.google.android.a.a implements a {
            C0849a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // com.google.android.finsky.externalreferrer.a
            public final Bundle m(Bundle bundle) throws RemoteException {
                Parcel parcelQ = q();
                c.b(parcelQ, bundle);
                Parcel parcelY = y(parcelQ);
                Bundle bundle2 = (Bundle) c.a(parcelY, Bundle.CREATOR);
                parcelY.recycle();
                return bundle2;
            }
        }

        public static a y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0849a(iBinder);
        }

        @Override // com.google.android.a.b
        protected final boolean q(int i7, Parcel parcel, Parcel parcel2) throws RemoteException {
            if (i7 != 1) {
                return false;
            }
            Bundle bundleM = m((Bundle) c.a(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            c.c(parcel2, bundleM);
            return true;
        }
    }

    Bundle m(Bundle bundle) throws RemoteException;
}
