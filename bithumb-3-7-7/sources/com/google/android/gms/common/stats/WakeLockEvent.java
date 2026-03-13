package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import r3.InterfaceC7851a;
import t3.C7890a;
import y5.h;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "WakeLockEventCreator")
@InterfaceC7851a
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.h(id = 1)
    final int f95205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getTimeMillis", id = 2)
    private final long f95206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(getter = "getEventType", id = 11)
    private final int f95207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SafeParcelable.c(getter = "getWakeLockName", id = 4)
    private final String f95208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SafeParcelable.c(getter = "getSecondaryWakeLockName", id = 10)
    private final String f95209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SafeParcelable.c(getter = "getCodePackage", id = 17)
    private final String f95210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SafeParcelable.c(getter = "getWakeLockType", id = 5)
    private final int f95211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @h
    @SafeParcelable.c(getter = "getCallingPackages", id = 6)
    private final List f95212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SafeParcelable.c(getter = "getEventKey", id = 12)
    private final String f95213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SafeParcelable.c(getter = "getElapsedRealtime", id = 8)
    private final long f95214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SafeParcelable.c(getter = "getDeviceState", id = 14)
    private final int f95215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SafeParcelable.c(getter = "getHostPackage", id = 13)
    private final String f95216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SafeParcelable.c(getter = "getBeginPowerPercentage", id = 15)
    private final float f95217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SafeParcelable.c(getter = "getTimeout", id = 16)
    private final long f95218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SafeParcelable.c(getter = "getAcquiredWithTimeout", id = 18)
    private final boolean f95219o;

    @SafeParcelable.b
    WakeLockEvent(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) long j7, @SafeParcelable.e(id = 11) int i8, @SafeParcelable.e(id = 4) String str, @SafeParcelable.e(id = 5) int i9, @SafeParcelable.e(id = 6) @h List list, @SafeParcelable.e(id = 12) String str2, @SafeParcelable.e(id = 8) long j8, @SafeParcelable.e(id = 14) int i10, @SafeParcelable.e(id = 10) String str3, @SafeParcelable.e(id = 13) String str4, @SafeParcelable.e(id = 15) float f7, @SafeParcelable.e(id = 16) long j9, @SafeParcelable.e(id = 17) String str5, @SafeParcelable.e(id = 18) boolean z7) {
        this.f95205a = i7;
        this.f95206b = j7;
        this.f95207c = i8;
        this.f95208d = str;
        this.f95209e = str3;
        this.f95210f = str5;
        this.f95211g = i9;
        this.f95212h = list;
        this.f95213i = str2;
        this.f95214j = j8;
        this.f95215k = i10;
        this.f95216l = str4;
        this.f95217m = f7;
        this.f95218n = j9;
        this.f95219o = z7;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int r() {
        return this.f95207c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long t() {
        return this.f95206b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f95205a);
        C7890a.K(parcel, 2, this.f95206b);
        C7890a.Y(parcel, 4, this.f95208d, false);
        C7890a.F(parcel, 5, this.f95211g);
        C7890a.a0(parcel, 6, this.f95212h, false);
        C7890a.K(parcel, 8, this.f95214j);
        C7890a.Y(parcel, 10, this.f95209e, false);
        C7890a.F(parcel, 11, this.f95207c);
        C7890a.Y(parcel, 12, this.f95213i, false);
        C7890a.Y(parcel, 13, this.f95216l, false);
        C7890a.F(parcel, 14, this.f95215k);
        C7890a.w(parcel, 15, this.f95217m);
        C7890a.K(parcel, 16, this.f95218n);
        C7890a.Y(parcel, 17, this.f95210f, false);
        C7890a.g(parcel, 18, this.f95219o);
        C7890a.b(parcel, iA);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String y() {
        List list = this.f95212h;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i7 = this.f95215k;
        String str = this.f95209e;
        String str2 = this.f95216l;
        float f7 = this.f95217m;
        String str3 = this.f95210f;
        int i8 = this.f95211g;
        String str4 = this.f95208d;
        boolean z7 = this.f95219o;
        StringBuilder sb = new StringBuilder();
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i8);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i7);
        sb.append("\t");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        sb.append(f7);
        sb.append("\t");
        sb.append(str3 != null ? str3 : "");
        sb.append("\t");
        sb.append(z7);
        return sb.toString();
    }
}
