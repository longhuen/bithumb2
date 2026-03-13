package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5972i6 extends IllegalArgumentException {
    C5972i6(int i7, int i8) {
        super("Unpaired surrogate at index " + i7 + " of " + i8);
    }
}
