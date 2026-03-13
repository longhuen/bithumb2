package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "RootTelemetryConfigurationCreator")
@InterfaceC7851a
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    @InterfaceC7851a
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new C5849r0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "getVersion", id = 1)
    private final int f94943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getMethodInvocationTelemetryEnabled", id = 2)
    private final boolean f94944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(getter = "getMethodTimingTelemetryEnabled", id = 3)
    private final boolean f94945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SafeParcelable.c(getter = "getBatchPeriodMillis", id = 4)
    private final int f94946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SafeParcelable.c(getter = "getMaxMethodInvocationsInBatch", id = 5)
    private final int f94947e;

    @SafeParcelable.b
    public RootTelemetryConfiguration(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) boolean z7, @SafeParcelable.e(id = 3) boolean z8, @SafeParcelable.e(id = 4) int i8, @SafeParcelable.e(id = 5) int i9) {
        this.f94943a = i7;
        this.f94944b = z7;
        this.f94945c = z8;
        this.f94946d = i8;
        this.f94947e = i9;
    }

    @InterfaceC7851a
    public boolean F() {
        return this.f94945c;
    }

    @InterfaceC7851a
    public int getVersion() {
        return this.f94943a;
    }

    @InterfaceC7851a
    public int r() {
        return this.f94946d;
    }

    @InterfaceC7851a
    public int t() {
        return this.f94947e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, getVersion());
        C7890a.g(parcel, 2, y());
        C7890a.g(parcel, 3, F());
        C7890a.F(parcel, 4, r());
        C7890a.F(parcel, 5, t());
        C7890a.b(parcel, iA);
    }

    @InterfaceC7851a
    public boolean y() {
        return this.f94944b;
    }
}
