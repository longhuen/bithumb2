package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes6.dex */
public class ECBasisType {
    public static final short ec_basis_pentanomial = 2;
    public static final short ec_basis_trinomial = 1;

    public static boolean isValid(short s7) {
        return s7 >= 1 && s7 <= 2;
    }
}
