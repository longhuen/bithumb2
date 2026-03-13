package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.P;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "RecordConsentByConsentResultResponseCreator")
public final class zag extends AbstractSafeParcelable implements q {
    public static final Parcelable.Creator<zag> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(getter = "getGrantedScopes", id = 1)
    private final List<String> f97411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    @SafeParcelable.c(getter = "getToken", id = 2)
    private final String f97412b;

    @SafeParcelable.b
    public zag(@SafeParcelable.e(id = 1) List<String> list, @P @SafeParcelable.e(id = 2) String str) {
        this.f97411a = list;
        this.f97412b = str;
    }

    @Override // com.google.android.gms.common.api.q
    public final Status getStatus() {
        return this.f97412b != null ? Status.f94322f : Status.f94326j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.a0(parcel, 1, this.f97411a, false);
        C7890a.Y(parcel, 2, this.f97412b, false);
        C7890a.b(parcel, iA);
    }
}
