package com.raonsecure.touchen.onepass.sdk.context;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
class op_p implements Parcelable.Creator<MultiSignDataContext> {
    op_p() {
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public MultiSignDataContext createFromParcel(Parcel parcel) {
        return new MultiSignDataContext(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public MultiSignDataContext[] newArray(int i7) {
        return new MultiSignDataContext[i7];
    }
}
