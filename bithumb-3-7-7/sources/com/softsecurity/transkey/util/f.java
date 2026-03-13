package com.softsecurity.transkey.util;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static String a(Object obj) {
        String str = (String) obj;
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'y');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'F');
        }
        return new String(cArr);
    }

    private static /* synthetic */ void b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0 A[PHI: r7
      0x00c0: PHI (r7v8 java.net.HttpURLConnection) = 
      (r7v5 java.net.HttpURLConnection)
      (r7v6 java.net.HttpURLConnection)
      (r7v7 java.net.HttpURLConnection)
      (r7v9 java.net.HttpURLConnection)
     binds: [B:37:0x00be, B:41:0x00c9, B:44:0x00cf, B:46:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softsecurity.transkey.util.f.c(java.lang.String, java.lang.String):java.lang.String");
    }
}
