package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.multiprocess.c;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static class a implements b {
        @Override // androidx.work.multiprocess.b
        public void R2(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void T1(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void a2(byte[] request, c callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.b
        public void h0(String name, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void m1(String id, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void n0(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void q0(c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void w3(String tag, c callback) throws RemoteException {
        }
    }

    /* JADX INFO: renamed from: androidx.work.multiprocess.b$b, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0260b extends Binder implements b {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31256l = "androidx.work.multiprocess.IWorkManagerImpl";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f31257m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f31258n = 2;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f31259o = 3;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f31260p = 4;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f31261q = 5;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f31262r = 6;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final int f31263s = 7;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final int f31264t = 8;

        /* JADX INFO: renamed from: androidx.work.multiprocess.b$b$a */
        private static class a implements b {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static b f31265m;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f31266l;

            a(IBinder remote) {
                this.f31266l = remote;
            }

            @Override // androidx.work.multiprocess.b
            public void R2(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(7, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().R2(request, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.work.multiprocess.b
            public void T1(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(8, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().T1(request, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.work.multiprocess.b
            public void a2(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(2, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().a2(request, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f31266l;
            }

            @Override // androidx.work.multiprocess.b
            public void h0(String name, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeString(name);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(5, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().h0(name, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.work.multiprocess.b
            public void m1(String id, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeString(id);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(3, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().m1(id, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.work.multiprocess.b
            public void n0(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(1, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().n0(request, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String q() {
                return AbstractBinderC0260b.f31256l;
            }

            @Override // androidx.work.multiprocess.b
            public void q0(c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(6, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().q0(callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.work.multiprocess.b
            public void w3(String tag, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0260b.f31256l);
                    parcelObtain.writeString(tag);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.f31266l.transact(4, parcelObtain, null, 1) || AbstractBinderC0260b.y() == null) {
                        parcelObtain.recycle();
                    } else {
                        AbstractBinderC0260b.y().w3(tag, callback);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public AbstractBinderC0260b() {
            attachInterface(this, f31256l);
        }

        public static boolean Q(b impl) {
            if (a.f31265m != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            a.f31265m = impl;
            return true;
        }

        public static b q(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(f31256l);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(obj) : (b) iInterfaceQueryLocalInterface;
        }

        public static b y() {
            return a.f31265m;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1598968902) {
                reply.writeString(f31256l);
                return true;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(f31256l);
                    n0(data.createByteArray(), c.b.q(data.readStrongBinder()));
                    return true;
                case 2:
                    data.enforceInterface(f31256l);
                    a2(data.createByteArray(), c.b.q(data.readStrongBinder()));
                    return true;
                case 3:
                    data.enforceInterface(f31256l);
                    m1(data.readString(), c.b.q(data.readStrongBinder()));
                    return true;
                case 4:
                    data.enforceInterface(f31256l);
                    w3(data.readString(), c.b.q(data.readStrongBinder()));
                    return true;
                case 5:
                    data.enforceInterface(f31256l);
                    h0(data.readString(), c.b.q(data.readStrongBinder()));
                    return true;
                case 6:
                    data.enforceInterface(f31256l);
                    q0(c.b.q(data.readStrongBinder()));
                    return true;
                case 7:
                    data.enforceInterface(f31256l);
                    R2(data.createByteArray(), c.b.q(data.readStrongBinder()));
                    return true;
                case 8:
                    data.enforceInterface(f31256l);
                    T1(data.createByteArray(), c.b.q(data.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void R2(byte[] request, c callback) throws RemoteException;

    void T1(byte[] request, c callback) throws RemoteException;

    void a2(byte[] request, c callback) throws RemoteException;

    void h0(String name, c callback) throws RemoteException;

    void m1(String id, c callback) throws RemoteException;

    void n0(byte[] request, c callback) throws RemoteException;

    void q0(c callback) throws RemoteException;

    void w3(String tag, c callback) throws RemoteException;
}
