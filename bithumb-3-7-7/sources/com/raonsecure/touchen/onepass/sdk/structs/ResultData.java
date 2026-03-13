package com.raonsecure.touchen.onepass.sdk.structs;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class ResultData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new op_v();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f123358d;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f123359x;

    public ResultData(int i7, String str) {
        this.f123358d = i7;
        this.f123359x = str;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m903c() {
        return this.f123359x;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f123358d);
        parcel.writeString(this.f123359x);
    }

    public int c() {
        return this.f123358d;
    }

    public void c(String str) {
        this.f123359x = str;
    }

    public ResultData(Parcel parcel) {
        c(parcel);
    }

    public void c(int i7) {
        this.f123358d = i7;
    }

    public void c(Parcel parcel) {
        this.f123358d = parcel.readInt();
        this.f123359x = parcel.readString();
    }
}
