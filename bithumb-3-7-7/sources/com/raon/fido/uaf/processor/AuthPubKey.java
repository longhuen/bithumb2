package com.raon.fido.uaf.processor;

import org.spongycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes4.dex */
public class AuthPubKey {
    private String keyId;
    private String publicKey;
    private short publicKeyFormat;
    private short signAlgorithm;

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ Matrix.MATRIX_TYPE_RANDOM_LT);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '[');
        }
        return new String(cArr);
    }

    public String M() {
        return this.publicKey;
    }

    public void M(String str) {
        this.publicKey = str;
    }

    public String c() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: M, reason: collision with other method in class */
    public short m315M() {
        return this.publicKeyFormat;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m317c(String str) {
        this.keyId = str;
    }

    public void M(int i7) {
        this.publicKeyFormat = (short) i7;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public short m316c() {
        return this.signAlgorithm;
    }

    public void c(int i7) {
        this.signAlgorithm = (short) i7;
    }
}
