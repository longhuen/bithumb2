package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5843o extends IInterface {

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.o$a */
    public static abstract class a extends com.google.android.gms.internal.common.n implements InterfaceC5843o {
        public a() {
            super("com.google.android.gms.common.internal.ICancelToken");
        }

        @NonNull
        public static InterfaceC5843o y(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            return iInterfaceQueryLocalInterface instanceof InterfaceC5843o ? (InterfaceC5843o) iInterfaceQueryLocalInterface : new P0(iBinder);
        }

        @Override // com.google.android.gms.internal.common.n
        protected final boolean q(int i7, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i8) throws RemoteException {
            if (i7 != 2) {
                return false;
            }
            cancel();
            return true;
        }
    }

    void cancel() throws RemoteException;
}
