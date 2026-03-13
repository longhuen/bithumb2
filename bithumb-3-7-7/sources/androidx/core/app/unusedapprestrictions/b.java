package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.b0;
import androidx.core.app.unusedapprestrictions.a;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public interface b extends IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f17961e = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace('$', k.f151057a);

    public static class a implements b {
        @Override // androidx.core.app.unusedapprestrictions.b
        public void D2(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.b$b, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0114b extends Binder implements b {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f17962l = 1;

        /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.b$b$a */
        private static class a implements b {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f17963l;

            a(IBinder iBinder) {
                this.f17963l = iBinder;
            }

            @Override // androidx.core.app.unusedapprestrictions.b
            public void D2(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f17961e);
                    parcelObtain.writeStrongInterface(aVar);
                    this.f17963l.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f17963l;
            }

            public String q() {
                return b.f17961e;
            }
        }

        public AbstractBinderC0114b() {
            attachInterface(this, b.f17961e);
        }

        public static b q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b.f17961e);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            String str = b.f17961e;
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
            D2(a.b.q(parcel.readStrongBinder()));
            return true;
        }
    }

    void D2(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException;
}
