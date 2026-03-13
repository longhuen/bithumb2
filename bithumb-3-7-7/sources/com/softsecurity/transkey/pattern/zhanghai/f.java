package com.softsecurity.transkey.pattern.zhanghai;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    private /* synthetic */ f() {
    }

    public static String a(List<m> list) {
        return g(list, 3);
    }

    public static String b(List<m> list, int i7) {
        return h(o(list, i7));
    }

    public static byte[] c(List<m> list) {
        return o(list, 3);
    }

    public static byte[] d(List<m> list, int i7) {
        return p(o(list, i7));
    }

    public static String e(Object obj) {
        String str = (String) obj;
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'u');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'r');
        }
        return new String(cArr);
    }

    public static String f(List<m> list) {
        return b(list, 3);
    }

    public static String g(List<m> list, int i7) {
        return h(d(list, i7));
    }

    private static /* synthetic */ String h(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static List<m> i(String str) {
        return j(str, 3);
    }

    public static List<m> j(String str, int i7) {
        return l(m(str), i7);
    }

    public static List<m> k(byte[] bArr) {
        return l(bArr, 3);
    }

    public static List<m> l(byte[] bArr, int i7) {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i8 = 0;
        while (i8 < length) {
            int i9 = bArr[i8];
            i8++;
            arrayList.add(m.c(i9 / i7, i9 % i7));
        }
        return arrayList;
    }

    private static /* synthetic */ byte[] m(String str) {
        return Base64.decode(str, 0);
    }

    public static byte[] n(List<m> list) {
        return d(list, 3);
    }

    public static byte[] o(List<m> list, int i7) {
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i8 = 0; i8 < size; i8++) {
            m mVar = list.get(i8);
            bArr[i8] = (byte) ((mVar.a() * i7) + mVar.b());
        }
        return bArr;
    }

    private static /* synthetic */ byte[] p(byte[] bArr) {
        try {
            return MessageDigest.getInstance(e("&:4_D")).digest(bArr);
        } catch (NoSuchAlgorithmException e7) {
            throw new RuntimeException(e7);
        }
    }
}
