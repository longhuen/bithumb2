package com.softsecurity.transkey.util;

import com.softsecurity.transkey.C6919x;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SecureRandom f127314b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f127315a;

    public static c b() {
        return e.f127317a;
    }

    public static String c(Object obj) {
        String str = (String) obj;
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '\\');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '!');
        }
        return new String(cArr);
    }

    public int a(int i7) {
        return f127314b.nextInt(i7);
    }

    public void d(byte[] bArr) {
        f127314b.nextBytes(bArr);
    }

    public boolean e() {
        return f127314b.nextBoolean();
    }

    private /* synthetic */ c() {
        String simpleName = getClass().getSimpleName();
        this.f127315a = simpleName;
        try {
            d.c(simpleName, com.softsecurity.transkey.pattern.zhanghai.f.e("6\u0000\u0010\u0013\u0001\u0017U!\u0010\u0011\u0000\u0000\u0010 \u0014\u001c\u0011\u001d\u0018"));
            f127314b = SecureRandom.getInstance(C6919x.a("A\u0011ShB\u000b\\\u001e"));
        } catch (NoSuchAlgorithmException e7) {
            String str = this.f127315a;
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.pattern.zhanghai.f.e("<\u001a!\u0000\u0011\u001d3\u0019\u0015\u001a\u0000\u001c\u0006\u001d\u001fUHU"));
            sbInsert.append(e7.getMessage());
            d.c(str, sbInsert.toString());
        }
    }
}
