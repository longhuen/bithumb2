package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.android.gms.common.internal.C5853v;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "ScopeCreator")
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.h(id = 1)
    final int f94319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getScopeUri", id = 2)
    private final String f94320b;

    @SafeParcelable.b
    Scope(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) String str) {
        C5853v.m(str, "scopeUri must not be null or empty");
        this.f94319a = i7;
        this.f94320b = str;
    }

    public boolean equals(@P Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f94320b.equals(((Scope) obj).f94320b);
        }
        return false;
    }

    public int hashCode() {
        return this.f94320b.hashCode();
    }

    @NonNull
    @InterfaceC7851a
    public String r() {
        return this.f94320b;
    }

    @NonNull
    public String toString() {
        return this.f94320b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        int i8 = this.f94319a;
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, i8);
        C7890a.Y(parcel, 2, r(), false);
        C7890a.b(parcel, iA);
    }

    public Scope(@NonNull String str) {
        this(1, str);
    }
}
