package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.multiprocess.c;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: androidx.work.multiprocess.a$a, reason: collision with other inner class name */
    public static class C0258a implements a {
        @Override // androidx.work.multiprocess.a
        public void F0(byte[] request, c callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.a
        public void h3(byte[] request, c callback) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31251l = "androidx.work.multiprocess.IListenableWorkerImpl";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f31252m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f31253n = 2;

        /* JADX INFO: renamed from: androidx.work.multiprocess.a$b$a, reason: collision with other inner class name */
        private static class C0259a implements a {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static a f31254m;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f31255l;

            C0259a(IBinder remote) {
                this.f31255l = remote;
            }

            @Override // androidx.work.multiprocess.a
            public void F0(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f31251l);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31255l.transact(1, parcelObtain, null, 1) || b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        b.y().F0(request, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f31255l;
            }

            @Override // androidx.work.multiprocess.a
            public void h3(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f31251l);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31255l.transact(2, parcelObtain, null, 1) || b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        b.y().h3(request, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String q() {
                return b.f31251l;
            }
        }

        public b() {
            attachInterface(this, f31251l);
        }

        public static boolean Q(a impl) {
            if (C0259a.f31254m != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            C0259a.f31254m = impl;
            return true;
        }

        public static a q(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(f31251l);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0259a(obj) : (a) iInterfaceQueryLocalInterface;
        }

        public static a y() {
            return C0259a.f31254m;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                data.enforceInterface(f31251l);
                F0(data.createByteArray(), c.b.q(data.readStrongBinder()));
                return true;
            }
            if (code == 2) {
                data.enforceInterface(f31251l);
                h3(data.createByteArray(), c.b.q(data.readStrongBinder()));
                return true;
            }
            if (code != 1598968902) {
                return super.onTransact(code, data, reply, flags);
            }
            reply.writeString(f31251l);
            return true;
        }
    }

    void F0(byte[] request, c callback) throws RemoteException;

    void h3(byte[] request, c callback) throws RemoteException;
}
