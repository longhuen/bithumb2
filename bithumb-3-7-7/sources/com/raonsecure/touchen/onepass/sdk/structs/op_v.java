package com.raonsecure.touchen.onepass.sdk.structs;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
class op_v implements Parcelable.Creator {
    op_v() {
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ResultData createFromParcel(Parcel parcel) {
        return new ResultData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ResultData[] newArray(int i7) {
        return new ResultData[i7];
    }
}
