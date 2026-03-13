package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface c extends IInterface {

    public static class a implements c {
        @Override // androidx.work.multiprocess.c
        public void Q2(String error) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.c
        public void r3(byte[] response) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31267l = "androidx.work.multiprocess.IWorkManagerImplCallback";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f31268m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f31269n = 2;

        private static class a implements c {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static c f31270m;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f31271l;

            a(IBinder remote) {
                this.f31271l = remote;
            }

            @Override // androidx.work.multiprocess.c
            public void Q2(String error) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f31267l);
                    parcelObtain.writeString(error);
                    if (this.f31271l.transact(2, parcelObtain, null, 1) || b.y() == null) {
                        return;
                    }
                    b.y().Q2(error);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f31271l;
            }

            public String q() {
                return b.f31267l;
            }

            @Override // androidx.work.multiprocess.c
            public void r3(byte[] response) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f31267l);
                    parcelObtain.writeByteArray(response);
                    if (this.f31271l.transact(1, parcelObtain, null, 1) || b.y() == null) {
                        return;
                    }
                    b.y().r3(response);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, f31267l);
        }

        public static boolean Q(c impl) {
            if (a.f31270m != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            a.f31270m = impl;
            return true;
        }

        public static c q(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(f31267l);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new a(obj) : (c) iInterfaceQueryLocalInterface;
        }

        public static c y() {
            return a.f31270m;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                data.enforceInterface(f31267l);
                r3(data.createByteArray());
                return true;
            }
            if (code == 2) {
                data.enforceInterface(f31267l);
                Q2(data.readString());
                return true;
            }
            if (code != 1598968902) {
                return super.onTransact(code, data, reply, flags);
            }
            reply.writeString(f31267l);
            return true;
        }
    }

    void Q2(String error) throws RemoteException;

    void r3(byte[] response) throws RemoteException;
}
