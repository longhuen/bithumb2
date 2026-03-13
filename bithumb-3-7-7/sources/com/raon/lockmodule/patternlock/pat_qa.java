package com.raon.lockmodule.patternlock;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
class pat_qa implements Parcelable.Creator<pat_ka> {
    pat_qa() {
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public pat_ka createFromParcel(Parcel parcel) {
        return new pat_ka(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public pat_ka[] newArray(int i7) {
        return new pat_ka[i7];
    }
}
