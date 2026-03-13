package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
@KeepName
public final class BinderWrapper implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<BinderWrapper> CREATOR = new z0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f94865a;

    @InterfaceC7851a
    public BinderWrapper(@NonNull IBinder iBinder) {
        this.f94865a = iBinder;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i7) {
        parcel.writeStrongBinder(this.f94865a);
    }
}
