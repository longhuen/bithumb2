package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "MethodInvocationCreator")
@InterfaceC7851a
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new X();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "getMethodKey", id = 1)
    private final int f94925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getResultStatusCode", id = 2)
    private final int f94926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(getter = "getConnectionResultStatusCode", id = 3)
    private final int f94927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SafeParcelable.c(getter = "getStartTimeMillis", id = 4)
    private final long f94928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SafeParcelable.c(getter = "getEndTimeMillis", id = 5)
    private final long f94929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(getter = "getCallingModuleId", id = 6)
    private final String f94930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(getter = "getCallingEntryPoint", id = 7)
    private final String f94931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "0", getter = "getServiceId", id = 8)
    private final int f94932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SafeParcelable.c(defaultValue = "-1", getter = "getLatencyMillis", id = 9)
    private final int f94933i;

    @InterfaceC7851a
    @Deprecated
    public MethodInvocation(int i7, int i8, int i9, long j7, long j8, @androidx.annotation.P String str, @androidx.annotation.P String str2, int i10) {
        this(i7, i8, i9, j7, j8, str, str2, i10, -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f94925a);
        C7890a.F(parcel, 2, this.f94926b);
        C7890a.F(parcel, 3, this.f94927c);
        C7890a.K(parcel, 4, this.f94928d);
        C7890a.K(parcel, 5, this.f94929e);
        C7890a.Y(parcel, 6, this.f94930f, false);
        C7890a.Y(parcel, 7, this.f94931g, false);
        C7890a.F(parcel, 8, this.f94932h);
        C7890a.F(parcel, 9, this.f94933i);
        C7890a.b(parcel, iA);
    }

    @SafeParcelable.b
    public MethodInvocation(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) int i8, @SafeParcelable.e(id = 3) int i9, @SafeParcelable.e(id = 4) long j7, @SafeParcelable.e(id = 5) long j8, @androidx.annotation.P @SafeParcelable.e(id = 6) String str, @androidx.annotation.P @SafeParcelable.e(id = 7) String str2, @SafeParcelable.e(id = 8) int i10, @SafeParcelable.e(id = 9) int i11) {
        this.f94925a = i7;
        this.f94926b = i8;
        this.f94927c = i9;
        this.f94928d = j7;
        this.f94929e = j8;
        this.f94930f = str;
        this.f94931g = str2;
        this.f94932h = i10;
        this.f94933i = i11;
    }
}
