package com.softsecurity.transkey.cmvp;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class TransKeyCMVP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f126479a = "TransKeyCMVP";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f126480b = "KeySharpCryptoV1_4";

    static {
        System.loadLibrary(f126480b);
        System.loadLibrary(f126479a);
    }

    public native byte[] GenerateSeedKey();

    public native int InitModule(String str);

    public String a(Context context) {
        StringBuilder sbInsert = new StringBuilder().insert(0, context.getApplicationInfo().nativeLibraryDir);
        sbInsert.append(File.separator);
        sbInsert.append(System.mapLibraryName(f126480b));
        return sbInsert.toString();
    }

    public native byte[] decryptData(byte[] bArr, int i7, int i8, byte[] bArr2, int i9);

    public native byte[] encryptData(byte[] bArr, int i7, int i8, byte[] bArr2, int i9);

    public native byte[] getRandom(int i7);
}
