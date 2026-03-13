package org.spongycastle.pqc.math.ntru.util;

import com.raonsecure.touchen.onepass.sdk.structs.op_e;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import org.spongycastle.pqc.math.ntru.euclid.IntEuclidean;
import org.spongycastle.pqc.math.ntru.polynomial.DenseTernaryPolynomial;
import org.spongycastle.pqc.math.ntru.polynomial.SparseTernaryPolynomial;
import org.spongycastle.pqc.math.ntru.polynomial.TernaryPolynomial;
import org.spongycastle.util.Integers;

/* JADX INFO: loaded from: classes6.dex */
public class Util {
    private static volatile boolean IS_64_BITNESS_KNOWN;
    private static volatile boolean IS_64_BIT_JVM;

    public static TernaryPolynomial generateRandomTernary(int i7, int i8, int i9, boolean z7, SecureRandom secureRandom) {
        return z7 ? SparseTernaryPolynomial.generateRandom(i7, i8, i9, secureRandom) : DenseTernaryPolynomial.generateRandom(i7, i8, i9, secureRandom);
    }

    public static int invert(int i7, int i8) {
        int i9 = i7 % i8;
        if (i9 < 0) {
            i9 += i8;
        }
        return IntEuclidean.calculate(i9, i8).f154709x;
    }

    public static boolean is64BitJVM() {
        if (!IS_64_BITNESS_KNOWN) {
            String property = System.getProperty("os.arch");
            IS_64_BIT_JVM = "amd64".equals(property) || "x86_64".equals(property) || "ppc64".equals(property) || op_e.f123382z.equals(System.getProperty("sun.arch.data.model"));
            IS_64_BITNESS_KNOWN = true;
        }
        return IS_64_BIT_JVM;
    }

    public static int pow(int i7, int i8, int i9) {
        int i10 = 1;
        for (int i11 = 0; i11 < i8; i11++) {
            i10 = (i10 * i7) % i9;
        }
        return i10;
    }

    public static byte[] readFullLength(InputStream inputStream, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        if (inputStream.read(bArr) == i7) {
            return bArr;
        }
        throw new IOException("Not enough bytes to read.");
    }

    public static long pow(long j7, int i7, long j8) {
        long j9 = 1;
        for (int i8 = 0; i8 < i7; i8++) {
            j9 = (j9 * j7) % j8;
        }
        return j9;
    }

    public static int[] generateRandomTernary(int i7, int i8, int i9, SecureRandom secureRandom) {
        Integer numValueOf = Integers.valueOf(1);
        Integer numValueOf2 = Integers.valueOf(-1);
        Integer numValueOf3 = Integers.valueOf(0);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < i8; i10++) {
            arrayList.add(numValueOf);
        }
        for (int i11 = 0; i11 < i9; i11++) {
            arrayList.add(numValueOf2);
        }
        while (arrayList.size() < i7) {
            arrayList.add(numValueOf3);
        }
        Collections.shuffle(arrayList, secureRandom);
        int[] iArr = new int[i7];
        for (int i12 = 0; i12 < i7; i12++) {
            iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
        }
        return iArr;
    }
}
