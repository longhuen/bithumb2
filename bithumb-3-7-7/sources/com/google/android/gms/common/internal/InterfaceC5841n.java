package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5841n extends IInterface {

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.n$a */
    public static abstract class a extends com.google.android.gms.internal.common.n implements InterfaceC5841n {
        public a() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        @NonNull
        public static InterfaceC5841n y(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC5841n ? (InterfaceC5841n) iInterfaceQueryLocalInterface : new O0(iBinder);
        }

        @Override // com.google.android.gms.internal.common.n
        protected final boolean q(int i7, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i8) throws RemoteException {
            if (i7 != 2) {
                return false;
            }
            Account accountZzb = zzb();
            parcel2.writeNoException();
            com.google.android.gms.internal.common.o.d(parcel2, accountZzb);
            return true;
        }
    }

    @NonNull
    Account zzb() throws RemoteException;
}
