package com.ahnlab.v3mobileplus.interfaces;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class OptionsElement implements Parcelable {
    public static final Parcelable.Creator<OptionsElement> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f33294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f33295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f33296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f33297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f33298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f33299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f33300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f33301h;

    class a implements Parcelable.Creator<OptionsElement> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OptionsElement createFromParcel(Parcel parcel) {
            return new OptionsElement(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OptionsElement[] newArray(int i7) {
            return new OptionsElement[i7];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f33302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f33303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f33305d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f33306e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f33307f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f33308g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f33309h;

        public b(Context context) {
            this.f33302a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Context i() {
            return this.f33302a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j() {
            return this.f33303b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean k() {
            return this.f33304c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean l() {
            return this.f33309h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int n() {
            return this.f33307f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int o() {
            return this.f33305d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int p() {
            return this.f33306e;
        }

        public OptionsElement h() throws IllegalStateException {
            return new OptionsElement(this, null);
        }

        public int m() {
            return this.f33308g;
        }

        public b q(boolean z7) {
            this.f33303b = z7;
            return this;
        }

        public b r(boolean z7) {
            this.f33304c = z7;
            return this;
        }

        public b s(boolean z7) {
            this.f33309h = z7;
            return this;
        }

        public b t(int i7) {
            if (i7 <= 0) {
                i7 = 1;
            }
            this.f33308g = i7;
            return this;
        }

        public b u(int i7) {
            if (i7 > 600) {
                this.f33307f = 600;
            } else {
                this.f33307f = i7;
            }
            return this;
        }

        public b v(int i7) {
            this.f33305d = i7;
            return this;
        }

        public b w(int i7) {
            this.f33306e = i7;
            return this;
        }
    }

    /* synthetic */ OptionsElement(b bVar, a aVar) {
        this(bVar);
    }

    public Context a() {
        return this.f33294a;
    }

    public int b() {
        return this.f33299f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f33297d;
    }

    public int g() {
        return this.f33298e;
    }

    public boolean h() {
        return this.f33295b;
    }

    public boolean i() {
        return this.f33296c;
    }

    public String toString() {
        return "{threatDeletedAppsOn : " + this.f33295b + ", exceptionAppsOn : " + this.f33296c + ", rootCheckScope : " + this.f33297d + ", timeout : " + this.f33298e + ", rootCheckInterval : " + this.f33299f + ", hideMalwarePopup : " + this.f33301h + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f33295b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f33296c ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f33297d);
        parcel.writeInt(this.f33298e);
        parcel.writeInt(this.f33299f);
        parcel.writeInt(this.f33300g);
        parcel.writeByte(this.f33301h ? (byte) 1 : (byte) 0);
    }

    private OptionsElement(b bVar) {
        this.f33297d = 0;
        this.f33298e = 0;
        this.f33299f = -1;
        this.f33300g = 0;
        this.f33294a = bVar.i();
        this.f33295b = bVar.j();
        this.f33296c = bVar.k();
        this.f33297d = bVar.o();
        this.f33298e = bVar.p();
        this.f33299f = bVar.n();
        this.f33300g = bVar.m();
        this.f33301h = bVar.l();
    }

    protected OptionsElement() {
        this.f33297d = 0;
        this.f33298e = 0;
        this.f33299f = -1;
        this.f33300g = 0;
    }

    protected OptionsElement(Parcel parcel) {
        this.f33297d = 0;
        this.f33298e = 0;
        this.f33299f = -1;
        this.f33300g = 0;
        this.f33295b = parcel.readByte() != 0;
        this.f33296c = parcel.readByte() != 0;
        this.f33297d = parcel.readInt();
        this.f33298e = parcel.readInt();
        this.f33299f = parcel.readInt();
        this.f33300g = parcel.readInt();
        this.f33301h = parcel.readByte() != 0;
    }
}
