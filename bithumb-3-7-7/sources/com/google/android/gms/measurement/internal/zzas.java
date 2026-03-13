package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "EventParamsCreator")
@SafeParcelable.g({1})
public final class zzas extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzas> CREATOR = new C6233s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "z", id = 2)
    private final Bundle f97340a;

    @SafeParcelable.b
    zzas(@SafeParcelable.e(id = 2) Bundle bundle) {
        this.f97340a = bundle;
    }

    final Double F(String str) {
        return Double.valueOf(this.f97340a.getDouble("value"));
    }

    final Long G(String str) {
        return Long.valueOf(this.f97340a.getLong("value"));
    }

    final Object H(String str) {
        return this.f97340a.get(str);
    }

    final String J(String str) {
        return this.f97340a.getString(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new r(this);
    }

    public final int r() {
        return this.f97340a.size();
    }

    public final String toString() {
        return this.f97340a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.k(parcel, 2, y(), false);
        C7890a.b(parcel, iA);
    }

    public final Bundle y() {
        return new Bundle(this.f97340a);
    }
}
