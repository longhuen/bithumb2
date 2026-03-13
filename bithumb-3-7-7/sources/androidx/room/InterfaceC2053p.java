package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.InterfaceC2052o;

/* JADX INFO: renamed from: androidx.room.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2053p extends IInterface {

    /* JADX INFO: renamed from: androidx.room.p$a */
    public static abstract class a extends Binder implements InterfaceC2053p {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f27144l = "androidx.room.IMultiInstanceInvalidationService";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f27145m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f27146n = 2;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f27147o = 3;

        /* JADX INFO: renamed from: androidx.room.p$a$a, reason: collision with other inner class name */
        private static class C0225a implements InterfaceC2053p {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f27148l;

            C0225a(IBinder iBinder) {
                this.f27148l = iBinder;
            }

            @Override // androidx.room.InterfaceC2053p
            public int C2(InterfaceC2052o interfaceC2052o, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f27144l);
                    parcelObtain.writeStrongBinder(interfaceC2052o != null ? interfaceC2052o.asBinder() : null);
                    parcelObtain.writeString(str);
                    this.f27148l.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i7 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i7;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.room.InterfaceC2053p
            public void E3(InterfaceC2052o interfaceC2052o, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f27144l);
                    parcelObtain.writeStrongBinder(interfaceC2052o != null ? interfaceC2052o.asBinder() : null);
                    parcelObtain.writeInt(i7);
                    this.f27148l.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // androidx.room.InterfaceC2053p
            public void O1(int i7, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f27144l);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeStringArray(strArr);
                    this.f27148l.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27148l;
            }

            public String q() {
                return a.f27144l;
            }
        }

        public a() {
            attachInterface(this, f27144l);
        }

        public static InterfaceC2053p q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f27144l);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2053p)) ? new C0225a(iBinder) : (InterfaceC2053p) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1) {
                parcel.enforceInterface(f27144l);
                int iC2 = C2(InterfaceC2052o.a.q(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iC2);
                return true;
            }
            if (i7 == 2) {
                parcel.enforceInterface(f27144l);
                E3(InterfaceC2052o.a.q(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            if (i7 == 3) {
                parcel.enforceInterface(f27144l);
                O1(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            if (i7 != 1598968902) {
                return super.onTransact(i7, parcel, parcel2, i8);
            }
            parcel2.writeString(f27144l);
            return true;
        }
    }

    int C2(InterfaceC2052o interfaceC2052o, String str) throws RemoteException;

    void E3(InterfaceC2052o interfaceC2052o, int i7) throws RemoteException;

    void O1(int i7, String[] strArr) throws RemoteException;
}
