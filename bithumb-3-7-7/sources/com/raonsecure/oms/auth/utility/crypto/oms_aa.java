package com.raonsecure.oms.auth.utility.crypto;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.C7394o;
import okio.k0;
import org.spongycastle.crypto.tls.CipherSuite;

/* JADX INFO: loaded from: classes5.dex */
public class oms_aa {
    public static char L(int i7, int i8) {
        if (i7 >= i8 || i7 < 0 || i8 < 2 || i8 > 36) {
            return (char) 0;
        }
        return (char) (i7 < 10 ? i7 + 48 : i7 + 87);
    }

    public static boolean L(char c7) {
        if (c7 <= 159) {
            return c7 <= 31 || c7 >= 127;
        }
        return false;
    }

    public static void L(FileInputStream fileInputStream) {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
    }

    public static void L(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
    }

    public static void L(String str, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str, true);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
        try {
            fileOutputStream.write(bArr);
            L(fileOutputStream);
        } catch (FileNotFoundException e9) {
            e = e9;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            L(fileOutputStream2);
        } catch (IOException e10) {
            e = e10;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            L(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            L(fileOutputStream2);
            throw th;
        }
    }

    public static void L(String str, byte[] bArr, boolean z7) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str, z7);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
        try {
            fileOutputStream.write(bArr);
            L(fileOutputStream);
        } catch (FileNotFoundException e9) {
            e = e9;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            L(fileOutputStream2);
        } catch (IOException e10) {
            e = e10;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            L(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            L(fileOutputStream2);
            throw th;
        }
    }

    public static void L(String str, byte[] bArr, int i7, int i8) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str, true);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
        try {
            fileOutputStream.write(bArr, i7, i8);
            L(fileOutputStream);
        } catch (FileNotFoundException e9) {
            e = e9;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            L(fileOutputStream2);
        } catch (IOException e10) {
            e = e10;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            L(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            L(fileOutputStream2);
            throw th;
        }
    }

    public static byte[] L(String str) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[(int) new File(str).length()];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
        try {
            fileInputStream.read(bArr);
            L(fileInputStream);
            return bArr;
        } catch (FileNotFoundException e9) {
            e = e9;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            L(fileInputStream2);
            return bArr;
        } catch (IOException e10) {
            e = e10;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            L(fileInputStream2);
            return bArr;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            L(fileInputStream2);
            throw th;
        }
    }

    public static int L(byte[] bArr) {
        int[] iArr = {0, 31, 59, 90, 120, 151, CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA384, 212, 243, 273, 304, 334};
        int i7 = (((bArr[0] - 48) * 10) + bArr[1]) - 48;
        int i8 = ((bArr[2] - 48) * 10) + bArr[3];
        int i9 = i8 - 48;
        int i10 = (i7 * 365) + iArr[i8 - 49] + ((((bArr[4] - 48) * 10) + bArr[5]) - 48);
        int i11 = i7 / 4;
        if (i9 > 2) {
            i11++;
        }
        return i10 + i11;
    }

    public static int L(byte[] bArr, byte[] bArr2) {
        return L(bArr2) - L(bArr);
    }

    public static byte[] L(int i7) {
        return new byte[]{(byte) ((i7 >>> 24) & 255), (byte) ((i7 >>> 16) & 255), (byte) ((i7 >>> 8) & 255), (byte) (i7 & 255)};
    }

    public static char[] L(byte[] bArr, int i7) {
        int i8;
        char[] cArr = new char[(i7 * 2) + 2];
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            byte b7 = bArr[i9];
            if ((b7 & C7394o.f140444b) == 0) {
                i8 = i10 + 1;
                cArr[i10] = (char) b7;
            } else if ((b7 & 224) == 192) {
                i9++;
                i8 = i10 + 1;
                cArr[i10] = (char) (((char) ((b7 & 31) << 6)) + (bArr[i9] & k0.f150821a));
            } else if ((b7 & 240) == 224) {
                char c7 = (char) (((char) ((b7 & 15) << 12)) + ((bArr[i9 + 1] & k0.f150821a) << 6));
                i9 += 2;
                i8 = i10 + 1;
                cArr[i10] = (char) (c7 + (bArr[i9] & k0.f150821a));
            } else {
                cArr[i10] = '?';
                i10++;
                i9++;
            }
            i10 = i8;
            i9++;
        }
        int i11 = i10 + 1;
        cArr[i10] = 0;
        cArr[i11] = 0;
        char[] cArr2 = new char[i11];
        System.arraycopy(cArr, 0, cArr2, 0, i11);
        return cArr2;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static boolean m744L(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (bArr[i7] != bArr2[i7]) {
                return false;
            }
        }
        return true;
    }
}
