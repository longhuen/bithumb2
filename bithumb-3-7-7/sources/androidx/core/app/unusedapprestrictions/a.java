package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.b0;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public interface a extends IInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f17958d = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace('$', k.f151057a);

    /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.a$a, reason: collision with other inner class name */
    public static class C0112a implements a {
        @Override // androidx.core.app.unusedapprestrictions.a
        public void E1(boolean z7, boolean z8) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class b extends Binder implements a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f17959l = 1;

        /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.a$b$a, reason: collision with other inner class name */
        private static class C0113a implements a {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f17960l;

            C0113a(IBinder iBinder) {
                this.f17960l = iBinder;
            }

            @Override // androidx.core.app.unusedapprestrictions.a
            public void E1(boolean z7, boolean z8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f17958d);
                    parcelObtain.writeInt(z7 ? 1 : 0);
                    parcelObtain.writeInt(z8 ? 1 : 0);
                    this.f17960l.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f17960l;
            }

            public String q() {
                return a.f17958d;
            }
        }

        public b() {
            attachInterface(this, a.f17958d);
        }

        public static a q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f17958d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0113a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            String str = a.f17958d;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i7 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i7 != 1) {
                return super.onTransact(i7, parcel, parcel2, i8);
            }
            E1(parcel.readInt() != 0, parcel.readInt() != 0);
            return true;
        }
    }

    void E1(boolean z7, boolean z8) throws RemoteException;
}
