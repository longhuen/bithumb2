package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C5853v;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "UserAttributeParcelCreator")
public final class zzlk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzlk> CREATOR = new V4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(id = 1)
    public final int f97345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(id = 2)
    public final String f97346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(id = 3)
    public final long f97347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 4)
    public final Long f97348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 6)
    public final String f97349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SafeParcelable.c(id = 7)
    public final String f97350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(id = 8)
    public final Double f97351g;

    @SafeParcelable.b
    zzlk(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) String str, @SafeParcelable.e(id = 3) long j7, @androidx.annotation.P @SafeParcelable.e(id = 4) Long l7, @SafeParcelable.e(id = 5) Float f7, @androidx.annotation.P @SafeParcelable.e(id = 6) String str2, @SafeParcelable.e(id = 7) String str3, @androidx.annotation.P @SafeParcelable.e(id = 8) Double d7) {
        this.f97345a = i7;
        this.f97346b = str;
        this.f97347c = j7;
        this.f97348d = l7;
        if (i7 == 1) {
            this.f97351g = f7 != null ? Double.valueOf(f7.doubleValue()) : null;
        } else {
            this.f97351g = d7;
        }
        this.f97349e = str2;
        this.f97350f = str3;
    }

    @androidx.annotation.P
    public final Object r() {
        Long l7 = this.f97348d;
        if (l7 != null) {
            return l7;
        }
        Double d7 = this.f97351g;
        if (d7 != null) {
            return d7;
        }
        String str = this.f97349e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        V4.a(this, parcel, i7);
    }

    zzlk(W4 w42) {
        this(w42.f96742c, w42.f96743d, w42.f96744e, w42.f96741b);
    }

    zzlk(String str, long j7, @androidx.annotation.P Object obj, String str2) {
        C5853v.l(str);
        this.f97345a = 2;
        this.f97346b = str;
        this.f97347c = j7;
        this.f97350f = str2;
        if (obj == null) {
            this.f97348d = null;
            this.f97351g = null;
            this.f97349e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f97348d = (Long) obj;
            this.f97351g = null;
            this.f97349e = null;
        } else if (obj instanceof String) {
            this.f97348d = null;
            this.f97351g = null;
            this.f97349e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f97348d = null;
                this.f97351g = (Double) obj;
                this.f97349e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
