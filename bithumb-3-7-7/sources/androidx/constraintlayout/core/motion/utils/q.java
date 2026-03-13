package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class q extends C1587d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final boolean f12670m = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    k f12671l;

    q(String str) {
        this.f12535a = str;
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i7 = 0;
        while (iIndexOf2 != -1) {
            dArr[i7] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i7++;
        }
        dArr[i7] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        this.f12671l = e(Arrays.copyOf(dArr, i7 + 1));
    }

    private static k d(String str) {
        String[] strArrSplit = str.split("\\s+");
        int length = strArrSplit.length;
        double[] dArr = new double[length];
        for (int i7 = 0; i7 < length; i7++) {
            dArr[i7] = Double.parseDouble(strArrSplit[i7]);
        }
        return e(dArr);
    }

    private static k e(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d7 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            double d8 = dArr[i7];
            int i8 = i7 + length2;
            dArr2[i8][0] = d8;
            double d9 = ((double) i7) * d7;
            dArr3[i8] = d9;
            if (i7 > 0) {
                int i9 = (length2 * 2) + i7;
                dArr2[i9][0] = d8 + 1.0d;
                dArr3[i9] = d9 + 1.0d;
                int i10 = i7 - 1;
                dArr2[i10][0] = (d8 - 1.0d) - d7;
                dArr3[i10] = (d9 - 1.0d) - d7;
            }
        }
        k kVar = new k(dArr3, dArr2);
        PrintStream printStream = System.out;
        printStream.println(" 0 " + kVar.c(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0));
        printStream.println(" 1 " + kVar.c(1.0d, 0));
        return kVar;
    }

    @Override // androidx.constraintlayout.core.motion.utils.C1587d
    public double a(double d7) {
        return this.f12671l.c(d7, 0);
    }

    @Override // androidx.constraintlayout.core.motion.utils.C1587d
    public double b(double d7) {
        return this.f12671l.f(d7, 0);
    }
}
