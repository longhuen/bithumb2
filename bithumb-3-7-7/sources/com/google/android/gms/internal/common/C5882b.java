package com.google.android.gms.internal.common;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.common.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
class C5882b extends C5883c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f95465a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f95466b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f95467c;

    C5882b(int i7) {
    }

    @V3.a
    public final C5882b a(Object obj) {
        obj.getClass();
        int i7 = this.f95466b;
        int i8 = i7 + 1;
        Object[] objArr = this.f95465a;
        int length = objArr.length;
        if (length < i8) {
            int i9 = length + (length >> 1) + 1;
            if (i9 < i8) {
                int iHighestOneBit = Integer.highestOneBit(i7);
                i9 = iHighestOneBit + iHighestOneBit;
            }
            if (i9 < 0) {
                i9 = Integer.MAX_VALUE;
            }
            this.f95465a = Arrays.copyOf(objArr, i9);
            this.f95467c = false;
        } else if (this.f95467c) {
            this.f95465a = (Object[]) objArr.clone();
            this.f95467c = false;
        }
        Object[] objArr2 = this.f95465a;
        int i10 = this.f95466b;
        this.f95466b = i10 + 1;
        objArr2[i10] = obj;
        return this;
    }
}
