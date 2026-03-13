package com.softsecurity.transkey.pattern.zhanghai;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.softsecurity.transkey.pattern.zhanghai.b;

/* JADX INFO: loaded from: classes5.dex */
class iIiiiiiiIi extends View.BaseSavedState {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Parcelable.Creator<iIiiiiiiIi> f127045g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f127046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f127047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f127048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f127049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f127050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f127051f;

    class a implements Parcelable.Creator<iIiiiiiiIi> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public iIiiiiiiIi createFromParcel(Parcel parcel) {
            return new iIiiiiiiIi(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public iIiiiiiiIi[] newArray(int i7) {
            return new iIiiiiiiIi[i7];
        }
    }

    /* synthetic */ iIiiiiiiIi(Parcel parcel, b.C1015b c1015b) {
        this(parcel);
    }

    public int a() {
        return this.f127047b;
    }

    public int b() {
        return this.f127046a;
    }

    public boolean e() {
        return this.f127048c;
    }

    public int g() {
        return this.f127049d;
    }

    public String h() {
        return this.f127051f;
    }

    public boolean i() {
        return this.f127050e;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f127049d);
        parcel.writeInt(this.f127047b);
        parcel.writeString(this.f127051f);
        parcel.writeInt(this.f127046a);
        parcel.writeValue(Boolean.valueOf(this.f127050e));
        parcel.writeValue(Boolean.valueOf(this.f127048c));
    }

    /* synthetic */ iIiiiiiiIi(Parcelable parcelable, int i7, int i8, String str, int i9, boolean z7, boolean z8, b.C1015b c1015b) {
        this(parcelable, i7, i8, str, i9, z7, z8);
    }

    private /* synthetic */ iIiiiiiiIi(Parcelable parcelable, int i7, int i8, String str, int i9, boolean z7, boolean z8) {
        super(parcelable);
        this.f127049d = i7;
        this.f127047b = i8;
        this.f127051f = str;
        this.f127046a = i9;
        this.f127050e = z7;
        this.f127048c = z8;
    }

    private /* synthetic */ iIiiiiiiIi(Parcel parcel) {
        super(parcel);
        this.f127049d = parcel.readInt();
        this.f127047b = parcel.readInt();
        this.f127051f = parcel.readString();
        this.f127046a = parcel.readInt();
        this.f127050e = ((Boolean) parcel.readValue(null)).booleanValue();
        this.f127048c = ((Boolean) parcel.readValue(null)).booleanValue();
    }
}
