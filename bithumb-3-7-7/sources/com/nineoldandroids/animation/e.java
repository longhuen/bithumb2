package com.nineoldandroids.animation;

/* JADX INFO: loaded from: classes4.dex */
public class e implements p {
    @Override // com.nineoldandroids.animation.p
    public Object evaluate(float f7, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int i7 = iIntValue >> 24;
        int i8 = (iIntValue >> 16) & 255;
        int i9 = (iIntValue >> 8) & 255;
        int i10 = iIntValue & 255;
        int iIntValue2 = ((Integer) obj2).intValue();
        return Integer.valueOf(((i7 + ((int) (((iIntValue2 >> 24) - i7) * f7))) << 24) | ((i8 + ((int) ((((iIntValue2 >> 16) & 255) - i8) * f7))) << 16) | ((i9 + ((int) ((((iIntValue2 >> 8) & 255) - i9) * f7))) << 8) | (i10 + ((int) (f7 * ((iIntValue2 & 255) - i10)))));
    }
}
