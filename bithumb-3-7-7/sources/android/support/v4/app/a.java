package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.b0;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public interface a extends IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7844a = "android$support$v4$app$INotificationSideChannel".replace('$', k.f151057a);

    /* JADX INFO: renamed from: android.support.v4.app.a$a, reason: collision with other inner class name */
    public static class C0061a implements a {
        @Override // android.support.v4.app.a
        public void B2(String str) throws RemoteException {
        }

        @Override // android.support.v4.app.a
        public void B3(String str, int i7, String str2, Notification notification) throws RemoteException {
        }

        @Override // android.support.v4.app.a
        public void Z0(String str, int i7, String str2) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class b extends Binder implements a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f7845l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f7846m = 2;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f7847n = 3;

        /* JADX INFO: renamed from: android.support.v4.app.a$b$a, reason: collision with other inner class name */
        private static class C0062a implements a {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f7848l;

            C0062a(IBinder iBinder) {
                this.f7848l = iBinder;
            }

            @Override // android.support.v4.app.a
            public void B2(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f7844a);
                    parcelObtain.writeString(str);
                    this.f7848l.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.app.a
            public void B3(String str, int i7, String str2, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f7844a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str2);
                    c.d(parcelObtain, notification, 0);
                    this.f7848l.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.app.a
            public void Z0(String str, int i7, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f7844a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str2);
                    this.f7848l.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7848l;
            }

            public String q() {
                return a.f7844a;
            }
        }

        public b() {
            attachInterface(this, a.f7844a);
        }

        public static a q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f7844a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0062a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            String str = a.f7844a;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i7 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i7 == 1) {
                B3(parcel.readString(), parcel.readInt(), parcel.readString(), (Notification) c.c(parcel, Notification.CREATOR));
            } else if (i7 == 2) {
                Z0(parcel.readString(), parcel.readInt(), parcel.readString());
            } else {
                if (i7 != 3) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                B2(parcel.readString());
            }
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

    void B2(String str) throws RemoteException;

    void B3(String str, int i7, String str2, Notification notification) throws RemoteException;

    void Z0(String str, int i7, String str2) throws RemoteException;
}
