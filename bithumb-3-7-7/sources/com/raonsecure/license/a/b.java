package com.raonsecure.license.a;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.PrintStream;
import kotlin.K0;
import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final int ROTATE_LEFT = 1;
    public static final int ROTATE_RIGHT = 2;

    private static /* synthetic */ int C(int i7, int i8, int i9) {
        int i10 = i8 % i9;
        return (i7 << i10) | (((anyValidIdentifierName(i10, 1) >>> (32 - i9)) & i7) >>> (i9 - i10));
    }

    private static /* synthetic */ int anyValidIdentifierName(int i7, int i8) {
        if (i7 == 0) {
            return 0;
        }
        return i8 == 2 ? ~(Integer.MIN_VALUE >> (32 - i7)) : Integer.MIN_VALUE >> i7;
    }

    public static void main(String[] strArr) {
        PrintStream printStream = System.out;
        StringBuilder sbInsert = new StringBuilder().insert(0, anyValidIdentifierName("#W%Ti\u0018c\n}\u0018`\u000fqJ4K$T%\u0002q"));
        sbInsert.append((int) rotl((byte) -86, 23));
        printStream.println(sbInsert.toString());
        StringBuilder sbInsert2 = new StringBuilder().insert(0, com.raonsecure.license.d.C("{[}F1\u0014;\u0006%\u0014=\u0014{QzAe@3\u0014"));
        sbInsert2.append((int) rotr(oms_ab.f122602r, 4));
        printStream.println(sbInsert2.toString());
        StringBuilder sbInsert3 = new StringBuilder().insert(0, anyValidIdentifierName("J>L#\u0000q\u0015`\u0014q\u0000qJ4K$T%\u0002q"));
        sbInsert3.append((int) rotr((byte) -1, 8));
        printStream.println(sbInsert3.toString());
    }

    public static byte rotl(byte b7, int i7) {
        return (byte) C(b7 & w0.f144910d, i7, 8);
    }

    public static short rotr(short s7, int i7) {
        return (short) anyValidIdentifierName(s7 & K0.f139875d, i7, 16);
    }

    public static String anyValidIdentifierName(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'Q');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '8');
        }
        return new String(cArr);
    }

    public static short rotl(short s7, int i7) {
        return (short) C(s7 & K0.f139875d, i7, 16);
    }

    public static byte rotr(byte b7, int i7) {
        return (byte) anyValidIdentifierName(b7 & w0.f144910d, i7, 8);
    }

    private static /* synthetic */ int anyValidIdentifierName(int i7, int i8, int i9) {
        int i10 = i8 % i9;
        return (i7 >>> i10) | ((anyValidIdentifierName(i10, 2) & i7) << (i9 - i10));
    }

    public static int rotl(int i7, int i8) {
        return C(i7, i8, 32);
    }

    public static int rotr(int i7, int i8) {
        return anyValidIdentifierName(i7, i8, 32);
    }
}
