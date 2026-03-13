package org.spongycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class RandUtils {
    static int nextInt(SecureRandom secureRandom, int i7) {
        int iNextInt;
        int i8;
        if (((-i7) & i7) == i7) {
            return (int) ((((long) i7) * ((long) (secureRandom.nextInt() >>> 1))) >> 31);
        }
        do {
            iNextInt = secureRandom.nextInt() >>> 1;
            i8 = iNextInt % i7;
        } while ((iNextInt - i8) + (i7 - 1) < 0);
        return i8;
    }
}
