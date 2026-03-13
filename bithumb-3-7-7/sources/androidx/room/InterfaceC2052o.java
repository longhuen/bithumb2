package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2052o extends IInterface {

    /* JADX INFO: renamed from: androidx.room.o$a */
    public static abstract class a extends Binder implements InterfaceC2052o {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f27141l = "androidx.room.IMultiInstanceInvalidationCallback";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f27142m = 1;

        /* JADX INFO: renamed from: androidx.room.o$a$a, reason: collision with other inner class name */
        private static class C0224a implements InterfaceC2052o {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f27143l;

            C0224a(IBinder iBinder) {
                this.f27143l = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27143l;
            }

            @Override // androidx.room.InterfaceC2052o
            public void p0(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f27141l);
                    parcelObtain.writeStringArray(strArr);
                    this.f27143l.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String q() {
                return a.f27141l;
            }
        }

        public a() {
            attachInterface(this, f27141l);
        }

        public static InterfaceC2052o q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f27141l);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2052o)) ? new C0224a(iBinder) : (InterfaceC2052o) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1) {
                parcel.enforceInterface(f27141l);
                p0(parcel.createStringArray());
                return true;
            }
            if (i7 != 1598968902) {
                return super.onTransact(i7, parcel, parcel2, i8);
            }
            parcel2.writeString(f27141l);
            return true;
        }
    }

    void p0(String[] strArr) throws RemoteException;
}
