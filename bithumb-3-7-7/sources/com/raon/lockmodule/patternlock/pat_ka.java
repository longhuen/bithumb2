package com.raon.lockmodule.patternlock;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
class pat_ka extends View.BaseSavedState {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Parcelable.Creator<pat_ka> f121994q = new pat_qa();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f121995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f121996i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f121997m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f121998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f121999p;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f122000v;

    /* synthetic */ pat_ka(Parcel parcel, pat_za pat_zaVar) {
        this(parcel);
    }

    public int F() {
        return this.f121998o;
    }

    public int H() {
        return this.f121995h;
    }

    public int M() {
        return this.f122000v;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f122000v);
        parcel.writeInt(this.f121995h);
        parcel.writeString(this.f121996i);
        parcel.writeInt(this.f121998o);
        parcel.writeValue(Boolean.valueOf(this.f121999p));
        parcel.writeValue(Boolean.valueOf(this.f121997m));
    }

    private /* synthetic */ pat_ka(Parcelable parcelable, int i7, int i8, String str, int i9, boolean z7, boolean z8) {
        super(parcelable);
        this.f122000v = i7;
        this.f121995h = i8;
        this.f121996i = str;
        this.f121998o = i9;
        this.f121999p = z7;
        this.f121997m = z8;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public String m486H() {
        return this.f121996i;
    }

    /* JADX INFO: renamed from: M, reason: collision with other method in class */
    public boolean m488M() {
        return this.f121999p;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public boolean m487H() {
        return this.f121997m;
    }

    private /* synthetic */ pat_ka(Parcel parcel) {
        super(parcel);
        this.f122000v = parcel.readInt();
        this.f121995h = parcel.readInt();
        this.f121996i = parcel.readString();
        this.f121998o = parcel.readInt();
        this.f121999p = ((Boolean) parcel.readValue(null)).booleanValue();
        this.f121997m = ((Boolean) parcel.readValue(null)).booleanValue();
    }
}
