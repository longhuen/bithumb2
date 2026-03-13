package com.ahnlab.v3mobileplus.interfaces;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface d extends IInterface {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f33369g = "com.ahnlab.v3mobileplus.interfaces.IV3MobileRemoteCallBack";

    public static class a implements d {
        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void A1(String str, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void N1(String str, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void O0(int i7) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void W(String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void b1(String str) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void i0(int i7, String str, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void l1(String str, int i7, int i8, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void p1(String str, int i7, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void p3(String str, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void q3(List<DetectedMalwareInfo> list) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void t3(String str, int i7, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void w0(String str, String str2) throws RemoteException {
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.d
        public void z1(String str, int i7, int i8, String str2) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f33370l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f33371m = 2;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f33372n = 3;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f33373o = 4;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f33374p = 5;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f33375q = 6;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f33376r = 7;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final int f33377s = 8;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final int f33378t = 9;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final int f33379u = 10;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final int f33380v = 11;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final int f33381w = 12;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final int f33382x = 13;

        private static class a implements d {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private IBinder f33383l;

            a(IBinder iBinder) {
                this.f33383l = iBinder;
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void A1(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void N1(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void O0(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeInt(i7);
                    this.f33383l.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void W(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    this.f33383l.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f33383l;
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void b1(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    this.f33383l.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void i0(int i7, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void l1(String str, int i7, int i8, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void p1(String str, int i7, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void p3(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String q() {
                return d.f33369g;
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void q3(List<DetectedMalwareInfo> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    c.c(parcelObtain, list, 0);
                    this.f33383l.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void t3(String str, int i7, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void w0(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.ahnlab.v3mobileplus.interfaces.d
            public void z1(String str, int i7, int i8, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(d.f33369g);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeString(str2);
                    this.f33383l.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, d.f33369g);
        }

        public static d q(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(d.f33369g);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new a(iBinder) : (d) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface(d.f33369g);
            }
            if (i7 == 1598968902) {
                parcel2.writeString(d.f33369g);
                return true;
            }
            switch (i7) {
                case 1:
                    O0(parcel.readInt());
                    return true;
                case 2:
                    q3(parcel.createTypedArrayList(DetectedMalwareInfo.CREATOR));
                    return true;
                case 3:
                    b1(parcel.readString());
                    return true;
                case 4:
                    w0(parcel.readString(), parcel.readString());
                    return true;
                case 5:
                    z1(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
                    return true;
                case 6:
                    i0(parcel.readInt(), parcel.readString(), parcel.readString());
                    return true;
                case 7:
                    W(parcel.readString());
                    return true;
                case 8:
                    N1(parcel.readString(), parcel.readString());
                    return true;
                case 9:
                    A1(parcel.readString(), parcel.readString());
                    return true;
                case 10:
                    p3(parcel.readString(), parcel.readString());
                    return true;
                case 11:
                    t3(parcel.readString(), parcel.readInt(), parcel.readString());
                    return true;
                case 12:
                    p1(parcel.readString(), parcel.readInt(), parcel.readString());
                    return true;
                case 13:
                    l1(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }
    }

    public static class c {
        private static <T> T b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void c(Parcel parcel, List<T> list, int i7) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                d(parcel, list.get(i8), i7);
            }
        }

        private static <T extends Parcelable> void d(Parcel parcel, T t7, int i7) {
            if (t7 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t7.writeToParcel(parcel, i7);
            }
        }
    }

    void A1(String str, String str2) throws RemoteException;

    void N1(String str, String str2) throws RemoteException;

    void O0(int i7) throws RemoteException;

    void W(String str) throws RemoteException;

    void b1(String str) throws RemoteException;

    void i0(int i7, String str, String str2) throws RemoteException;

    void l1(String str, int i7, int i8, String str2) throws RemoteException;

    void p1(String str, int i7, String str2) throws RemoteException;

    void p3(String str, String str2) throws RemoteException;

    void q3(List<DetectedMalwareInfo> list) throws RemoteException;

    void t3(String str, int i7, String str2) throws RemoteException;

    void w0(String str, String str2) throws RemoteException;

    void z1(String str, int i7, int i8, String str2) throws RemoteException;
}
