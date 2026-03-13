package com.google.android.gms.internal.measurement;

import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5945f6 {
    static /* bridge */ /* synthetic */ void a(byte b7, byte b8, byte b9, byte b10, char[] cArr, int i7) throws zzll {
        if (e(b8) || (((b7 << 28) + (b8 + 112)) >> 30) != 0 || e(b9) || e(b10)) {
            throw zzll.c();
        }
        int i8 = ((b7 & 7) << 18) | ((b8 & okio.k0.f150821a) << 12) | ((b9 & okio.k0.f150821a) << 6) | (b10 & okio.k0.f150821a);
        cArr[i7] = (char) ((i8 >>> 10) + okio.k0.f150824d);
        cArr[i7 + 1] = (char) ((i8 & SPassError.SAMSUNGACCOUNT_FAIL) + okio.k0.f150825e);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018 A[PHI: r2
      0x0018: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0012, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* bridge */ /* synthetic */ void b(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.android.gms.internal.measurement.zzll {
        /*
            boolean r0 = e(r3)
            if (r0 != 0) goto L2e
            r0 = -96
            r1 = -32
            if (r2 != r1) goto L10
            if (r3 < r0) goto L2e
            r2 = -32
        L10:
            r1 = -19
            if (r2 != r1) goto L18
            if (r3 >= r0) goto L2e
            r2 = -19
        L18:
            boolean r0 = e(r4)
            if (r0 != 0) goto L2e
            r2 = r2 & 15
            r3 = r3 & 63
            r4 = r4 & 63
            int r2 = r2 << 12
            int r3 = r3 << 6
            r2 = r2 | r3
            r2 = r2 | r4
            char r2 = (char) r2
            r5[r6] = r2
            return
        L2e:
            com.google.android.gms.internal.measurement.zzll r2 = com.google.android.gms.internal.measurement.zzll.c()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C5945f6.b(byte, byte, byte, char[], int):void");
    }

    static /* bridge */ /* synthetic */ void c(byte b7, byte b8, char[] cArr, int i7) throws zzll {
        if (b7 < -62 || e(b8)) {
            throw zzll.c();
        }
        cArr[i7] = (char) (((b7 & 31) << 6) | (b8 & okio.k0.f150821a));
    }

    static /* bridge */ /* synthetic */ boolean d(byte b7) {
        return b7 >= 0;
    }

    private static boolean e(byte b7) {
        return b7 > -65;
    }
}
