package com.google.zxing.aztec.encoder;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f103483c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f103484d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f103485e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f103486f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f103487g = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[][] f103489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[][] f103490j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f103491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f103482b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[][] f103488h = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.d() - fVar2.d();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        f103489i = iArr;
        iArr[0][32] = 1;
        for (int i7 = 65; i7 <= 90; i7++) {
            f103489i[0][i7] = i7 - 63;
        }
        f103489i[1][32] = 1;
        for (int i8 = 97; i8 <= 122; i8++) {
            f103489i[1][i8] = i8 - 95;
        }
        f103489i[2][32] = 1;
        for (int i9 = 48; i9 <= 57; i9++) {
            f103489i[2][i9] = i9 - 46;
        }
        int[] iArr2 = f103489i[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        int i10 = 0;
        for (int i11 = 28; i10 < i11; i11 = 28) {
            f103489i[3][iArr3[i10]] = i10;
            i10++;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i12 = 0; i12 < 31; i12++) {
            int i13 = iArr4[i12];
            if (i13 > 0) {
                f103489i[4][i13] = i12;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        f103490j = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f103490j;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public d(byte[] bArr) {
        this.f103491a = bArr;
    }

    private static Collection<f> b(Iterable<f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.add(fVar);
                    break;
                }
                f fVar2 = (f) it.next();
                if (fVar2.g(fVar)) {
                    break;
                }
                if (fVar.g(fVar2)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    private void c(f fVar, int i7, Collection<f> collection) {
        char c7 = (char) (this.f103491a[i7] & w0.f144910d);
        boolean z7 = f103489i[fVar.e()][c7] > 0;
        f fVarB = null;
        for (int i8 = 0; i8 <= 4; i8++) {
            int i9 = f103489i[i8][c7];
            if (i9 > 0) {
                if (fVarB == null) {
                    fVarB = fVar.b(i7);
                }
                if (!z7 || i8 == fVar.e() || i8 == 2) {
                    collection.add(fVarB.h(i8, i9));
                }
                if (!z7 && f103490j[fVar.e()][i8] >= 0) {
                    collection.add(fVarB.i(i8, i9));
                }
            }
        }
        if (fVar.c() > 0 || f103489i[fVar.e()][c7] == 0) {
            collection.add(fVar.a(i7));
        }
    }

    private static void d(f fVar, int i7, int i8, Collection<f> collection) {
        f fVarB = fVar.b(i7);
        collection.add(fVarB.h(4, i8));
        if (fVar.e() != 4) {
            collection.add(fVarB.i(4, i8));
        }
        if (i8 == 3 || i8 == 4) {
            collection.add(fVarB.h(2, 16 - i8).h(2, 1));
        }
        if (fVar.c() > 0) {
            collection.add(fVar.a(i7).a(i7 + 1));
        }
    }

    private Collection<f> e(Iterable<f> iterable, int i7) {
        LinkedList linkedList = new LinkedList();
        Iterator<f> it = iterable.iterator();
        while (it.hasNext()) {
            c(it.next(), i7, linkedList);
        }
        return b(linkedList);
    }

    private static Collection<f> f(Iterable<f> iterable, int i7, int i8) {
        LinkedList linkedList = new LinkedList();
        Iterator<f> it = iterable.iterator();
        while (it.hasNext()) {
            d(it.next(), i7, i8, linkedList);
        }
        return b(linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.zxing.common.a a() {
        /*
            r8 = this;
            com.google.zxing.aztec.encoder.f r0 = com.google.zxing.aztec.encoder.f.f103495e
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = 0
        L8:
            byte[] r3 = r8.f103491a
            int r4 = r3.length
            if (r2 >= r4) goto L4c
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L15
            r5 = r3[r4]
            goto L16
        L15:
            r5 = 0
        L16:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L38
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L34
            r6 = 46
            if (r3 == r6) goto L30
            r6 = 58
            if (r3 == r6) goto L2c
        L2a:
            r3 = 0
            goto L3d
        L2c:
            if (r5 != r7) goto L2a
            r3 = 5
            goto L3d
        L30:
            if (r5 != r7) goto L2a
            r3 = 3
            goto L3d
        L34:
            if (r5 != r7) goto L2a
            r3 = 4
            goto L3d
        L38:
            r3 = 10
            if (r5 != r3) goto L2a
            r3 = 2
        L3d:
            if (r3 <= 0) goto L45
            java.util.Collection r0 = f(r0, r2, r3)
            r2 = r4
            goto L49
        L45:
            java.util.Collection r0 = r8.e(r0, r2)
        L49:
            int r2 = r2 + 1
            goto L8
        L4c:
            com.google.zxing.aztec.encoder.d$a r1 = new com.google.zxing.aztec.encoder.d$a
            r1.<init>()
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            com.google.zxing.aztec.encoder.f r0 = (com.google.zxing.aztec.encoder.f) r0
            byte[] r1 = r8.f103491a
            com.google.zxing.common.a r0 = r0.j(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.encoder.d.a():com.google.zxing.common.a");
    }
}
