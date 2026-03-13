package org.spongycastle.util;

import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;
import com.scichart.core.utility.r;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Vector;
import kotlin.w0;
import okio.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class Strings {
    private static String LINE_SEPARATOR;

    private static class StringListImpl extends ArrayList<String> implements StringList {
        private StringListImpl() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List, org.spongycastle.util.StringList
        public /* bridge */ /* synthetic */ String get(int i7) {
            return (String) super.get(i7);
        }

        @Override // org.spongycastle.util.StringList
        public String[] toStringArray() {
            int size = size();
            String[] strArr = new String[size];
            for (int i7 = 0; i7 != size; i7++) {
                strArr[i7] = get(i7);
            }
            return strArr;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public String set(int i7, String str) {
            return (String) super.set(i7, str);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(String str) {
            return super.add(str);
        }

        @Override // org.spongycastle.util.StringList
        public String[] toStringArray(int i7, int i8) {
            String[] strArr = new String[i8 - i7];
            for (int i9 = i7; i9 != size() && i9 != i8; i9++) {
                strArr[i9 - i7] = get(i9);
            }
            return strArr;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public void add(int i7, String str) {
            super.add(i7, str);
        }
    }

    static {
        try {
            try {
                LINE_SEPARATOR = (String) AccessController.doPrivileged(new PrivilegedAction<String>() { // from class: org.spongycastle.util.Strings.1
                    @Override // java.security.PrivilegedAction
                    public String run() {
                        return System.getProperty("line.separator");
                    }
                });
            } catch (Exception unused) {
                LINE_SEPARATOR = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            LINE_SEPARATOR = r.f125598a;
        }
    }

    public static char[] asCharArray(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i7 = 0; i7 != length; i7++) {
            cArr[i7] = (char) (bArr[i7] & w0.f144910d);
        }
        return cArr;
    }

    public static String fromByteArray(byte[] bArr) {
        return new String(asCharArray(bArr));
    }

    public static String fromUTF8ByteArray(byte[] bArr) {
        char c7;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < bArr.length) {
            int i10 = i9 + 1;
            byte b7 = bArr[i8];
            if ((b7 & 240) == 240) {
                i9 += 2;
                i8 += 4;
            } else {
                i8 = (b7 & 224) == 224 ? i8 + 3 : (b7 & 192) == 192 ? i8 + 2 : i8 + 1;
                i9 = i10;
            }
        }
        char[] cArr = new char[i9];
        int i11 = 0;
        while (i7 < bArr.length) {
            byte b8 = bArr[i7];
            if ((b8 & 240) == 240) {
                int i12 = (((((b8 & 3) << 18) | ((bArr[i7 + 1] & k0.f150821a) << 12)) | ((bArr[i7 + 2] & k0.f150821a) << 6)) | (bArr[i7 + 3] & k0.f150821a)) - 65536;
                char c8 = (char) ((i12 >> 10) | 55296);
                c7 = (char) ((i12 & SPassError.SAMSUNGACCOUNT_FAIL) | k0.f150825e);
                cArr[i11] = c8;
                i7 += 4;
                i11++;
            } else if ((b8 & 224) == 224) {
                c7 = (char) (((b8 & 15) << 12) | ((bArr[i7 + 1] & k0.f150821a) << 6) | (bArr[i7 + 2] & k0.f150821a));
                i7 += 3;
            } else if ((b8 & 208) == 208 || (b8 & 192) == 192) {
                int i13 = (b8 & 31) << 6;
                byte b9 = bArr[i7 + 1];
                c7 = (char) (i13 | (b9 & k0.f150821a));
                i7 += 2;
            } else {
                c7 = (char) (b8 & w0.f144910d);
                i7++;
            }
            cArr[i11] = c7;
            i11++;
        }
        return new String(cArr);
    }

    public static String lineSeparator() {
        return LINE_SEPARATOR;
    }

    public static StringList newList() {
        return new StringListImpl();
    }

    public static String[] split(String str, char c7) {
        int i7;
        Vector vector = new Vector();
        boolean z7 = true;
        while (true) {
            if (!z7) {
                break;
            }
            int iIndexOf = str.indexOf(c7);
            if (iIndexOf > 0) {
                vector.addElement(str.substring(0, iIndexOf));
                str = str.substring(iIndexOf + 1);
            } else {
                vector.addElement(str);
                z7 = false;
            }
        }
        int size = vector.size();
        String[] strArr = new String[size];
        for (i7 = 0; i7 != size; i7++) {
            strArr[i7] = (String) vector.elementAt(i7);
        }
        return strArr;
    }

    public static byte[] toByteArray(char[] cArr) {
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 != length; i7++) {
            bArr[i7] = (byte) cArr[i7];
        }
        return bArr;
    }

    public static String toLowerCase(String str) {
        char[] charArray = str.toCharArray();
        boolean z7 = false;
        for (int i7 = 0; i7 != charArray.length; i7++) {
            char c7 = charArray[i7];
            if ('A' <= c7 && 'Z' >= c7) {
                charArray[i7] = (char) (c7 + ' ');
                z7 = true;
            }
        }
        return z7 ? new String(charArray) : str;
    }

    public static byte[] toUTF8ByteArray(String str) {
        return toUTF8ByteArray(str.toCharArray());
    }

    public static String toUpperCase(String str) {
        char[] charArray = str.toCharArray();
        boolean z7 = false;
        for (int i7 = 0; i7 != charArray.length; i7++) {
            char c7 = charArray[i7];
            if ('a' <= c7 && 'z' >= c7) {
                charArray[i7] = (char) (c7 - ' ');
                z7 = true;
            }
        }
        return z7 ? new String(charArray) : str;
    }

    public static byte[] toUTF8ByteArray(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            toUTF8ByteArray(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    public static byte[] toByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 != length; i7++) {
            bArr[i7] = (byte) str.charAt(i7);
        }
        return bArr;
    }

    public static int toByteArray(String str, byte[] bArr, int i7) {
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            bArr[i7 + i8] = (byte) str.charAt(i8);
        }
        return length;
    }

    public static void toUTF8ByteArray(char[] cArr, OutputStream outputStream) throws IOException {
        int i7 = 0;
        while (i7 < cArr.length) {
            char c7 = cArr[i7];
            if (c7 < 128) {
                outputStream.write(c7);
            } else if (c7 < 2048) {
                outputStream.write((c7 >> 6) | 192);
                outputStream.write((c7 & '?') | 128);
            } else if (c7 >= 55296 && c7 <= 57343) {
                i7++;
                if (i7 < cArr.length) {
                    char c8 = cArr[i7];
                    if (c7 <= 56319) {
                        int i8 = (((c7 & 1023) << 10) | (c8 & 1023)) + 65536;
                        outputStream.write((i8 >> 18) | 240);
                        outputStream.write(((i8 >> 12) & 63) | 128);
                        outputStream.write(((i8 >> 6) & 63) | 128);
                        outputStream.write((i8 & 63) | 128);
                    } else {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                } else {
                    throw new IllegalStateException("invalid UTF-16 codepoint");
                }
            } else {
                outputStream.write((c7 >> '\f') | 224);
                outputStream.write(((c7 >> 6) & 63) | 128);
                outputStream.write((c7 & '?') | 128);
            }
            i7++;
        }
    }
}
