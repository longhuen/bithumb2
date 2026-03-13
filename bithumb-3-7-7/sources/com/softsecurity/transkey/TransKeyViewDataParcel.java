package com.softsecurity.transkey;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class TransKeyViewDataParcel implements Parcelable {
    public static final Parcelable.Creator<TransKeyViewDataParcel> CREATOR = new a();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    String f126215E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f126216F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f126217G;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    byte[] f126220J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    boolean f126221K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f126222L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f126223M;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f126225O;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    int f126228R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    int f126229S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    int f126230T;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f126233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f126234d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f126241k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f126245o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f126252v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    String[] f126246p = new String[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    String f126255y = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f126254x = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f126236f = "";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f126219I = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f126244n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f126231a = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f126247q = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f126213C = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    boolean f126227Q = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f126253w = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f126237g = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f126232b = false;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f126218H = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f126235e = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f126249s = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f126238h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f126240j = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f126248r = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f126251u = false;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    boolean f126226P = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f126211A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f126212B = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f126242l = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f126256z = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f126239i = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f126214D = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f126250t = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f126243m = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    boolean f126224N = false;

    class a implements Parcelable.Creator<TransKeyViewDataParcel> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransKeyViewDataParcel createFromParcel(Parcel parcel) {
            TransKeyViewDataParcel transKeyViewDataParcel = new TransKeyViewDataParcel();
            transKeyViewDataParcel.f126225O = parcel.readInt();
            transKeyViewDataParcel.f126252v = parcel.readInt();
            transKeyViewDataParcel.f126233c = parcel.readInt();
            transKeyViewDataParcel.f126216F = parcel.readInt();
            transKeyViewDataParcel.f126228R = parcel.readInt();
            transKeyViewDataParcel.f126234d = parcel.readString();
            String[] strArr = new String[2];
            parcel.readStringArray(strArr);
            transKeyViewDataParcel.f126246p = strArr;
            transKeyViewDataParcel.f126255y = parcel.readString();
            transKeyViewDataParcel.f126220J = parcel.createByteArray();
            transKeyViewDataParcel.f126229S = parcel.readInt();
            transKeyViewDataParcel.f126223M = parcel.readInt();
            transKeyViewDataParcel.f126222L = parcel.readInt();
            boolean[] zArr = new boolean[1];
            parcel.readBooleanArray(zArr);
            transKeyViewDataParcel.f126221K = zArr[0];
            boolean[] zArr2 = new boolean[1];
            parcel.readBooleanArray(zArr2);
            transKeyViewDataParcel.f126217G = zArr2[0];
            boolean[] zArr3 = new boolean[1];
            parcel.readBooleanArray(zArr3);
            transKeyViewDataParcel.f126241k = zArr3[0];
            transKeyViewDataParcel.f126215E = parcel.readString();
            transKeyViewDataParcel.f126254x = parcel.readString();
            transKeyViewDataParcel.f126236f = parcel.readString();
            transKeyViewDataParcel.f126230T = parcel.readInt();
            transKeyViewDataParcel.f126219I = parcel.readInt();
            transKeyViewDataParcel.f126244n = parcel.readInt();
            transKeyViewDataParcel.f126231a = parcel.readInt();
            transKeyViewDataParcel.f126247q = parcel.readInt();
            boolean[] zArr4 = new boolean[1];
            parcel.readBooleanArray(zArr4);
            transKeyViewDataParcel.f126213C = zArr4[0];
            boolean[] zArr5 = new boolean[1];
            parcel.readBooleanArray(zArr5);
            transKeyViewDataParcel.f126227Q = zArr5[0];
            transKeyViewDataParcel.f126253w = parcel.readString();
            transKeyViewDataParcel.f126237g = parcel.readString();
            boolean[] zArr6 = new boolean[1];
            parcel.readBooleanArray(zArr6);
            transKeyViewDataParcel.f126232b = zArr6[0];
            transKeyViewDataParcel.f126218H = parcel.readInt();
            transKeyViewDataParcel.f126235e = parcel.readInt();
            boolean[] zArr7 = new boolean[1];
            parcel.readBooleanArray(zArr7);
            transKeyViewDataParcel.f126249s = zArr7[0];
            boolean[] zArr8 = new boolean[1];
            parcel.readBooleanArray(zArr8);
            transKeyViewDataParcel.f126238h = zArr8[0];
            boolean[] zArr9 = new boolean[1];
            parcel.readBooleanArray(zArr9);
            transKeyViewDataParcel.f126256z = zArr9[0];
            transKeyViewDataParcel.f126214D = parcel.readInt();
            parcel.readBooleanArray(zArr9);
            transKeyViewDataParcel.f126245o = parcel.readString();
            parcel.readBooleanArray(zArr9);
            transKeyViewDataParcel.f126250t = zArr9[0];
            transKeyViewDataParcel.f126240j = parcel.readInt();
            boolean z7 = zArr9[0];
            transKeyViewDataParcel.f126248r = z7;
            transKeyViewDataParcel.f126251u = z7;
            transKeyViewDataParcel.f126226P = z7;
            transKeyViewDataParcel.f126211A = z7;
            transKeyViewDataParcel.f126212B = parcel.readInt();
            transKeyViewDataParcel.f126242l = parcel.readInt();
            boolean[] zArr10 = new boolean[1];
            parcel.readBooleanArray(zArr10);
            transKeyViewDataParcel.f126243m = zArr10[0];
            boolean[] zArr11 = new boolean[1];
            parcel.readBooleanArray(zArr11);
            transKeyViewDataParcel.f126224N = zArr11[0];
            return transKeyViewDataParcel;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TransKeyViewDataParcel[] newArray(int i7) {
            return new TransKeyViewDataParcel[i7];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f126225O);
        parcel.writeInt(this.f126252v);
        parcel.writeInt(this.f126233c);
        parcel.writeInt(this.f126216F);
        parcel.writeInt(this.f126228R);
        parcel.writeString(this.f126234d);
        parcel.writeStringArray(this.f126246p);
        parcel.writeString(this.f126255y);
        parcel.writeByteArray(this.f126220J);
        parcel.writeInt(this.f126229S);
        parcel.writeInt(this.f126223M);
        parcel.writeInt(this.f126222L);
        parcel.writeBooleanArray(new boolean[]{this.f126221K});
        parcel.writeBooleanArray(new boolean[]{this.f126217G});
        parcel.writeBooleanArray(new boolean[]{this.f126241k});
        parcel.writeString(this.f126215E);
        parcel.writeString(this.f126254x);
        parcel.writeString(this.f126236f);
        parcel.writeInt(this.f126230T);
        parcel.writeInt(this.f126219I);
        parcel.writeInt(this.f126244n);
        parcel.writeInt(this.f126231a);
        parcel.writeInt(this.f126247q);
        parcel.writeBooleanArray(new boolean[]{this.f126213C});
        parcel.writeBooleanArray(new boolean[]{this.f126227Q});
        parcel.writeString(this.f126253w);
        parcel.writeString(this.f126237g);
        parcel.writeBooleanArray(new boolean[]{this.f126232b});
        parcel.writeInt(this.f126218H);
        parcel.writeInt(this.f126235e);
        parcel.writeBooleanArray(new boolean[]{this.f126249s});
        parcel.writeBooleanArray(new boolean[]{this.f126238h});
        parcel.writeBooleanArray(new boolean[]{this.f126256z});
        parcel.writeInt(this.f126214D);
        parcel.writeBooleanArray(new boolean[]{this.f126239i});
        parcel.writeString(this.f126245o);
        parcel.writeBooleanArray(new boolean[]{this.f126250t});
        parcel.writeInt(this.f126240j);
        parcel.writeBooleanArray(new boolean[]{this.f126248r});
        parcel.writeBooleanArray(new boolean[]{this.f126251u});
        parcel.writeBooleanArray(new boolean[]{this.f126226P});
        parcel.writeBooleanArray(new boolean[]{this.f126211A});
        parcel.writeInt(this.f126212B);
        parcel.writeInt(this.f126242l);
        parcel.writeBooleanArray(new boolean[]{this.f126243m});
        parcel.writeBooleanArray(new boolean[]{this.f126224N});
    }
}
