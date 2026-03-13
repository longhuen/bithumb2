package com.softsecurity.transkey;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class TranskeyParams implements Parcelable {
    public static final Parcelable.Creator<TranskeyParams> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f126260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f126261e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f126265i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f126269m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f126272p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f126274r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f126262f = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f126271o = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f126275s = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f126259c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f126258b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f126264h = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f126267k = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f126266j = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f126273q = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f126270n = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f126268l = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f126257a = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f126263g = 0;

    class a implements Parcelable.Creator<TranskeyParams> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TranskeyParams createFromParcel(Parcel parcel) {
            TranskeyParams transkeyParams = new TranskeyParams();
            transkeyParams.f126262f = parcel.readInt();
            transkeyParams.f126271o = parcel.readInt();
            transkeyParams.f126261e = parcel.readString();
            transkeyParams.f126275s = parcel.readInt();
            transkeyParams.f126259c = parcel.readInt();
            boolean[] zArr = new boolean[1];
            parcel.readBooleanArray(zArr);
            transkeyParams.f126258b = zArr[0];
            boolean[] zArr2 = new boolean[1];
            parcel.readBooleanArray(zArr2);
            transkeyParams.f126264h = zArr2[0];
            transkeyParams.f126265i = parcel.readString();
            transkeyParams.f126272p = parcel.readString();
            transkeyParams.f126260d = parcel.readString();
            transkeyParams.f126274r = parcel.readString();
            transkeyParams.f126267k = parcel.readInt();
            transkeyParams.f126266j = parcel.readInt();
            transkeyParams.f126269m = parcel.readString();
            boolean[] zArr3 = new boolean[1];
            parcel.readBooleanArray(zArr3);
            transkeyParams.f126273q = zArr3[0];
            boolean[] zArr4 = new boolean[1];
            parcel.readBooleanArray(zArr4);
            transkeyParams.f126270n = zArr4[0];
            boolean[] zArr5 = new boolean[1];
            parcel.readBooleanArray(zArr5);
            transkeyParams.f126268l = zArr5[0];
            boolean[] zArr6 = new boolean[1];
            parcel.readBooleanArray(zArr6);
            transkeyParams.f126257a = zArr6[0];
            transkeyParams.f126263g = parcel.readInt();
            return transkeyParams;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TranskeyParams[] newArray(int i7) {
            return new TranskeyParams[i7];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f126262f);
        parcel.writeInt(this.f126271o);
        parcel.writeString(this.f126261e);
        parcel.writeInt(this.f126275s);
        parcel.writeInt(this.f126259c);
        parcel.writeBooleanArray(new boolean[]{this.f126258b});
        parcel.writeBooleanArray(new boolean[]{this.f126264h});
        parcel.writeString(this.f126265i);
        parcel.writeString(this.f126272p);
        parcel.writeString(this.f126260d);
        parcel.writeString(this.f126274r);
        parcel.writeInt(this.f126267k);
        parcel.writeInt(this.f126266j);
        parcel.writeString(this.f126269m);
        parcel.writeBooleanArray(new boolean[]{this.f126273q});
        parcel.writeBooleanArray(new boolean[]{this.f126270n});
        parcel.writeBooleanArray(new boolean[]{this.f126268l});
        parcel.writeBooleanArray(new boolean[]{this.f126257a});
        parcel.writeInt(this.f126263g);
    }
}
