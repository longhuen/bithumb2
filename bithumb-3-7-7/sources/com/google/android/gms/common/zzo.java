package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.d;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "GoogleCertificatesLookupQueryCreator")
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new S();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "getCallingPackage", id = 1)
    private final String f95318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getAllowTestKeys", id = 2)
    private final boolean f95319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "false", getter = "getIgnoreTestKeysOverride", id = 3)
    private final boolean f95320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SafeParcelable.c(getter = "getCallingContextBinder", id = 4, type = "android.os.IBinder")
    private final Context f95321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SafeParcelable.c(getter = "getIsChimeraPackage", id = 5)
    private final boolean f95322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SafeParcelable.c(getter = "getIncludeHashesInErrorMessage", id = 6)
    private final boolean f95323f;

    @SafeParcelable.b
    zzo(@SafeParcelable.e(id = 1) String str, @SafeParcelable.e(id = 2) boolean z7, @SafeParcelable.e(id = 3) boolean z8, @SafeParcelable.e(id = 4) IBinder iBinder, @SafeParcelable.e(id = 5) boolean z9, @SafeParcelable.e(id = 6) boolean z10) {
        this.f95318a = str;
        this.f95319b = z7;
        this.f95320c = z8;
        this.f95321d = (Context) com.google.android.gms.dynamic.f.Q(d.a.y(iBinder));
        this.f95322e = z9;
        this.f95323f = z10;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, com.google.android.gms.dynamic.d] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f95318a;
        int iA = C7890a.a(parcel);
        C7890a.Y(parcel, 1, str, false);
        C7890a.g(parcel, 2, this.f95319b);
        C7890a.g(parcel, 3, this.f95320c);
        C7890a.B(parcel, 4, com.google.android.gms.dynamic.f.T2(this.f95321d), false);
        C7890a.g(parcel, 5, this.f95322e);
        C7890a.g(parcel, 6, this.f95323f);
        C7890a.b(parcel, iA);
    }
}
