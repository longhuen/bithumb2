package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "FavaDiagnosticsEntityCreator")
@InterfaceC7851a
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @InterfaceC7851a
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.h(id = 1)
    final int f95145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    @SafeParcelable.c(id = 2)
    public final String f95146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(id = 3)
    public final int f95147c;

    @SafeParcelable.b
    public FavaDiagnosticsEntity(@SafeParcelable.e(id = 1) int i7, @NonNull @SafeParcelable.e(id = 2) String str, @SafeParcelable.e(id = 3) int i8) {
        this.f95145a = i7;
        this.f95146b = str;
        this.f95147c = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f95145a);
        C7890a.Y(parcel, 2, this.f95146b, false);
        C7890a.F(parcel, 3, this.f95147c);
        C7890a.b(parcel, iA);
    }

    @InterfaceC7851a
    public FavaDiagnosticsEntity(@NonNull String str, int i7) {
        this.f95145a = 1;
        this.f95146b = str;
        this.f95147c = i7;
    }
}
