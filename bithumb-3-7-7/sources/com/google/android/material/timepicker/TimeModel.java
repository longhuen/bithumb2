package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.G;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f99858h = "%02d";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f99859i = "%d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f99860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f99861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f99862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f99863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f99864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f99865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f99866g;

    static class a implements Parcelable.Creator<TimeModel> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i7) {
            return new TimeModel[i7];
        }
    }

    public TimeModel() {
        this(0);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, f99858h);
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    private static int i(int i7) {
        return i7 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        if (this.f99862c == 1) {
            return this.f99863d % 24;
        }
        int i7 = this.f99863d;
        if (i7 % 12 == 0) {
            return 12;
        }
        return this.f99866g == 1 ? i7 - 12 : i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f99863d == timeModel.f99863d && this.f99864e == timeModel.f99864e && this.f99862c == timeModel.f99862c && this.f99865f == timeModel.f99865f;
    }

    public d g() {
        return this.f99861b;
    }

    public d h() {
        return this.f99860a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f99862c), Integer.valueOf(this.f99863d), Integer.valueOf(this.f99864e), Integer.valueOf(this.f99865f)});
    }

    public void j(int i7) {
        if (this.f99862c == 1) {
            this.f99863d = i7;
        } else {
            this.f99863d = (i7 % 12) + (this.f99866g != 1 ? 0 : 12);
        }
    }

    public void k(int i7) {
        this.f99866g = i(i7);
        this.f99863d = i7;
    }

    public void l(@G(from = 0, to = 60) int i7) {
        this.f99864e = i7 % 60;
    }

    public void m(int i7) {
        if (i7 != this.f99866g) {
            this.f99866g = i7;
            int i8 = this.f99863d;
            if (i8 < 12 && i7 == 1) {
                this.f99863d = i8 + 12;
            } else {
                if (i8 < 12 || i7 != 0) {
                    return;
                }
                this.f99863d = i8 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f99863d);
        parcel.writeInt(this.f99864e);
        parcel.writeInt(this.f99865f);
        parcel.writeInt(this.f99862c);
    }

    public TimeModel(int i7) {
        this(0, 0, 10, i7);
    }

    public TimeModel(int i7, int i8, int i9, int i10) {
        this.f99863d = i7;
        this.f99864e = i8;
        this.f99865f = i9;
        this.f99862c = i10;
        this.f99866g = i(i7);
        this.f99860a = new d(59);
        this.f99861b = new d(i10 == 1 ? 24 : 12);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
