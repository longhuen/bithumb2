package com.google.zxing.oned;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s implements com.google.zxing.r {
    protected static int c(boolean[] zArr, int i7, int[] iArr, boolean z7) {
        int i8 = 0;
        for (int i9 : iArr) {
            int i10 = 0;
            while (i10 < i9) {
                zArr[i7] = z7;
                i10++;
                i7++;
            }
            i8 += i9;
            z7 = !z7;
        }
        return i8;
    }

    private static com.google.zxing.common.b f(boolean[] zArr, int i7, int i8, int i9) {
        int length = zArr.length;
        int i10 = i9 + length;
        int iMax = Math.max(i7, i10);
        int iMax2 = Math.max(1, i8);
        int i11 = iMax / i10;
        int i12 = (iMax - (length * i11)) / 2;
        com.google.zxing.common.b bVar = new com.google.zxing.common.b(iMax, iMax2);
        int i13 = 0;
        while (i13 < length) {
            if (zArr[i13]) {
                bVar.p(i12, 0, i11, iMax2);
            }
            i13++;
            i12 += i11;
        }
        return bVar;
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b a(String str, com.google.zxing.a aVar, int i7, int i8, Map<com.google.zxing.f, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i7 < 0 || i8 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i7 + 'x' + i8);
        }
        int iE = e();
        if (map != null) {
            com.google.zxing.f fVar = com.google.zxing.f.MARGIN;
            if (map.containsKey(fVar)) {
                iE = Integer.parseInt(map.get(fVar).toString());
            }
        }
        return f(d(str), i7, i8, iE);
    }

    @Override // com.google.zxing.r
    public final com.google.zxing.common.b b(String str, com.google.zxing.a aVar, int i7, int i8) throws WriterException {
        return a(str, aVar, i7, i8, null);
    }

    public abstract boolean[] d(String str);

    public int e() {
        return 10;
    }
}
