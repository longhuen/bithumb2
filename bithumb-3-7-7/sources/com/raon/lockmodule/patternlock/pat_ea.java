package com.raon.lockmodule.patternlock;

import android.util.Base64;
import com.raon.lockmodule.core.pat_ha;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class pat_ea {
    private /* synthetic */ pat_ea() {
    }

    private static /* synthetic */ String H(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    /* JADX INFO: renamed from: M, reason: collision with other method in class */
    public static byte[] m484M(List<pat_fa> list, int i7) {
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i8 = 0; i8 < size; i8++) {
            pat_fa pat_faVar = list.get(i8);
            bArr[i8] = (byte) ((pat_faVar.M() * i7) + pat_faVar.H());
        }
        return bArr;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    private static /* synthetic */ byte[] m479H(String str) {
        return Base64.decode(str, 0);
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public static byte[] m480H(List<pat_fa> list) {
        return m484M(list, 3);
    }

    public static List<pat_fa> H(byte[] bArr, int i7) {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i8 = 0;
        while (i8 < length) {
            int i9 = bArr[i8];
            i8++;
            arrayList.add(pat_fa.H(i9 / i7, i9 % i7));
        }
        return arrayList;
    }

    public static String M(List<pat_fa> list, int i7) {
        return H(m484M(list, i7));
    }

    /* JADX INFO: renamed from: M, reason: collision with other method in class */
    public static byte[] m483M(List<pat_fa> list) {
        return m481H(list, 3);
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public static List<pat_fa> m478H(byte[] bArr) {
        return H(bArr, 3);
    }

    public static String M(List<pat_fa> list) {
        return H(list, 3);
    }

    public static String H(List<pat_fa> list) {
        return M(list, 3);
    }

    public static List<pat_fa> H(String str, int i7) {
        return H(m479H(str), i7);
    }

    public static List<pat_fa> H(String str) {
        return H(str, 3);
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    private static /* synthetic */ byte[] m482H(byte[] bArr) {
        try {
            return MessageDigest.getInstance(pat_ha.M("c\u001dqx\u0001")).digest(bArr);
        } catch (NoSuchAlgorithmException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public static byte[] m481H(List<pat_fa> list, int i7) {
        return m482H(m484M(list, i7));
    }

    public static String H(List<pat_fa> list, int i7) {
        return H(m481H(list, i7));
    }
}
