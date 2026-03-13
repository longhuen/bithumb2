package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.b0;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public interface b extends IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7888b = "android$support$v4$os$IResultReceiver2".replace('$', k.f151057a);

    public static class a implements b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.os.b
        public void r(int i7, Bundle bundle) throws RemoteException {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.b$b, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0065b extends Binder implements b {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f7889l = 1;

        /* JADX INFO: renamed from: android.support.v4.os.b$b$a */
        private static class a implements b {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f7890l;

            a(IBinder iBinder) {
                this.f7890l = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7890l;
            }

            public String q() {
                return b.f7888b;
            }

            @Override // android.support.v4.os.b
            public void r(int i7, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f7888b);
                    parcelObtain.writeInt(i7);
                    c.d(parcelObtain, bundle, 0);
                    this.f7890l.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0065b() {
            attachInterface(this, b.f7888b);
        }

        public static b q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b.f7888b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            String str = b.f7888b;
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
            r(parcel.readInt(), (Bundle) c.c(parcel, Bundle.CREATOR));
            return true;
        }
    }

    public static class c {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t7, int i7) {
            if (t7 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t7.writeToParcel(parcel, i7);
            }
        }
    }

    void r(int i7, Bundle bundle) throws RemoteException;
}
