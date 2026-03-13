package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C5851t;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "FeatureCreator")
@InterfaceC7851a
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "getName", id = 1)
    private final String f94261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getOldVersion", id = 2)
    @Deprecated
    private final int f94262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "-1", getter = "getVersion", id = 3)
    private final long f94263c;

    @SafeParcelable.b
    public Feature(@NonNull @SafeParcelable.e(id = 1) String str, @SafeParcelable.e(id = 2) int i7, @SafeParcelable.e(id = 3) long j7) {
        this.f94261a = str;
        this.f94262b = i7;
        this.f94263c = j7;
    }

    public final boolean equals(@androidx.annotation.P Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((getName() != null && getName().equals(feature.getName())) || (getName() == null && feature.getName() == null)) && r() == feature.r()) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    @InterfaceC7851a
    public String getName() {
        return this.f94261a;
    }

    public final int hashCode() {
        return C5851t.c(getName(), Long.valueOf(r()));
    }

    @InterfaceC7851a
    public long r() {
        long j7 = this.f94263c;
        return j7 == -1 ? this.f94262b : j7;
    }

    @NonNull
    public final String toString() {
        C5851t.a aVarD = C5851t.d(this);
        aVarD.a("name", getName());
        aVarD.a("version", Long.valueOf(r()));
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.Y(parcel, 1, getName(), false);
        C7890a.F(parcel, 2, this.f94262b);
        C7890a.K(parcel, 3, r());
        C7890a.b(parcel, iA);
    }

    @InterfaceC7851a
    public Feature(@NonNull String str, long j7) {
        this.f94261a = str;
        this.f94263c = j7;
        this.f94262b = -1;
    }
}
