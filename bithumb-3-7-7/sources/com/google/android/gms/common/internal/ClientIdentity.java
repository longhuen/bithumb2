package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "ClientIdentityCreator")
@SafeParcelable.g({1000})
@InterfaceC7851a
public class ClientIdentity extends AbstractSafeParcelable {

    @NonNull
    @InterfaceC7851a
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.c(defaultValueUnchecked = "0", id = 1)
    @InterfaceC7851a
    public final int f94866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    @SafeParcelable.c(defaultValueUnchecked = OPBioAuthKeyManager.f123414o, id = 2)
    @InterfaceC7851a
    public final String f94867b;

    @SafeParcelable.b
    public ClientIdentity(@SafeParcelable.e(id = 1) int i7, @androidx.annotation.P @SafeParcelable.e(id = 2) String str) {
        this.f94866a = i7;
        this.f94867b = str;
    }

    public final boolean equals(@androidx.annotation.P Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f94866a == this.f94866a && C5851t.b(clientIdentity.f94867b, this.f94867b);
    }

    public final int hashCode() {
        return this.f94866a;
    }

    @NonNull
    public final String toString() {
        int i7 = this.f94866a;
        String str = this.f94867b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(i7);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f94866a);
        C7890a.Y(parcel, 2, this.f94867b, false);
        C7890a.b(parcel, iA);
    }
}
