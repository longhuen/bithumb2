package com.softsecurity.transkey;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class TranskeyResultData implements Parcelable {
    public static final Parcelable.Creator<TranskeyResultData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f126276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f126277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f126278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f126279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f126280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f126281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f126282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f126283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f126284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f126285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f126286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f126287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f126288m;

    class a implements Parcelable.Creator<TranskeyResultData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TranskeyResultData createFromParcel(Parcel parcel) {
            TranskeyResultData transkeyResultData = new TranskeyResultData();
            transkeyResultData.f126281f = parcel.readString();
            transkeyResultData.f126285j = parcel.readString();
            transkeyResultData.f126278c = parcel.readString();
            transkeyResultData.f126284i = parcel.readString();
            transkeyResultData.f126280e = parcel.readString();
            transkeyResultData.f126288m = parcel.createByteArray();
            transkeyResultData.f126283h = parcel.readInt();
            transkeyResultData.f126279d = parcel.readString();
            transkeyResultData.f126282g = parcel.readString();
            transkeyResultData.f126277b = parcel.readString();
            transkeyResultData.f126276a = parcel.readString();
            transkeyResultData.f126286k = parcel.readInt();
            transkeyResultData.f126287l = parcel.readInt();
            return transkeyResultData;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TranskeyResultData[] newArray(int i7) {
            return new TranskeyResultData[i7];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f126281f);
        parcel.writeString(this.f126285j);
        parcel.writeString(this.f126278c);
        parcel.writeString(this.f126284i);
        parcel.writeString(this.f126280e);
        parcel.writeByteArray(this.f126288m);
        parcel.writeInt(this.f126283h);
        parcel.writeString(this.f126279d);
        parcel.writeString(this.f126282g);
        parcel.writeString(this.f126277b);
        parcel.writeString(this.f126276a);
        parcel.writeInt(this.f126286k);
        parcel.writeInt(this.f126287l);
    }
}
