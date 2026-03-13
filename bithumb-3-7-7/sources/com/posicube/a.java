package com.posicube;

import com.xshield.dc;
import java.io.File;
import java.io.FilenameFilter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f118309a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f118310b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f118311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f118312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f118313e;

    /* JADX INFO: renamed from: com.posicube.a$a, reason: collision with other inner class name */
    class C0976a implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f118314a;

        C0976a(String[] strArr) {
            this.f118314a = strArr;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (this.f118314a.length == 0) {
                return true;
            }
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            for (String str2 : this.f118314a) {
                if (lowerCase.equals(str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        long j7 = 1 << ((int) 10);
        f118311c = j7;
        long j8 = j7 << ((int) 10);
        f118312d = j8;
        f118313e = j8 << ((int) 10);
    }

    public static float a(float f7, float f8, float f9) {
        return Math.max(f8, Math.min(f9, f7));
    }

    public static String b() {
        return new SimpleDateFormat(dc.m996(-61958070), new Locale(dc.m996(-61794350), dc.m996(-61794414))).format(new Date());
    }

    public static FilenameFilter c(String[] strArr) {
        return new C0976a(strArr);
    }

    public static Map<String, Long> d() {
        HashMap map = new HashMap();
        Runtime runtime = Runtime.getRuntime();
        map.put(dc.m986(1246838216), Long.valueOf(runtime.maxMemory()));
        map.put(dc.m990(1113078657), Long.valueOf(runtime.totalMemory()));
        map.put(dc.m997(-719842019), Long.valueOf(runtime.freeMemory()));
        return map;
    }

    public static boolean e(String str) {
        return str == null || "".equals(str);
    }

    public static boolean f(String str, String[] strArr) {
        if (str != null && !str.isEmpty()) {
            File file = new File(str);
            if (file.isFile()) {
                if (strArr == null || strArr.length <= 0) {
                    return true;
                }
                String name = file.getName();
                int iLastIndexOf = name.lastIndexOf(".");
                if (iLastIndexOf > 0) {
                    String lowerCase = name.substring(iLastIndexOf + 1).toLowerCase();
                    for (String str2 : strArr) {
                        if (str2.toLowerCase().equals(lowerCase)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void g(Map<String, Long> map) {
        Long l7 = map.get("max");
        Long l8 = map.get(dc.m990(1113078657));
        System.out.printf("memory usage: %.2f%%, used mem: %d(MiB), total mem: %d(MiB), max mem: %d(MiB)\n", Double.valueOf(((r2 * 1.0f) / l7.longValue()) * 100.0f), Integer.valueOf((int) ((l8.longValue() - map.get(dc.m997(-719842019)).longValue()) / 1048576)), Integer.valueOf((int) (l8.longValue() / 1048576)), Integer.valueOf((int) (l7.longValue() / 1048576)));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005c A[EXC_TOP_SPLITTER, PHI: r1 r2
      0x005c: PHI (r1v3 java.io.FileInputStream) = (r1v2 java.io.FileInputStream), (r1v5 java.io.FileInputStream) binds: [B:36:0x005a, B:39:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r2v3 byte[]) = (r2v2 byte[]), (r2v5 byte[]) binds: [B:36:0x005a, B:39:0x0061] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] h(java.lang.String r6) throws java.lang.Throwable {
        /*
            boolean r0 = e(r6)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r6 = r0.exists()
            if (r6 == 0) goto L64
            boolean r6 = r0.isFile()
            if (r6 == 0) goto L64
            boolean r6 = r0.canRead()
            if (r6 != 0) goto L20
            goto L64
        L20:
            long r2 = r0.length()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4e java.io.FileNotFoundException -> L51
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L2b
            return r1
        L2b:
            int r6 = (int) r2     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4e java.io.FileNotFoundException -> L51
            byte[] r2 = new byte[r6]     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4e java.io.FileNotFoundException -> L51
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L4c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L4c
            int r0 = r3.read(r2)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 java.io.FileNotFoundException -> L45
            if (r0 == r6) goto L3a
            goto L3b
        L3a:
            r1 = r2
        L3b:
            r3.close()     // Catch: java.lang.Exception -> L64
            goto L64
        L3f:
            r6 = move-exception
            r1 = r3
            goto L54
        L42:
            r1 = r3
            goto L5a
        L45:
            r1 = r3
            goto L61
        L48:
            r6 = move-exception
            goto L54
        L4a:
            goto L5a
        L4c:
            goto L61
        L4e:
            r2 = r1
            goto L5a
        L51:
            r2 = r1
            goto L61
        L54:
            if (r1 == 0) goto L59
            r1.close()     // Catch: java.lang.Exception -> L59
        L59:
            throw r6
        L5a:
            if (r1 == 0) goto L5f
        L5c:
            r1.close()     // Catch: java.lang.Exception -> L5f
        L5f:
            r1 = r2
            goto L64
        L61:
            if (r1 == 0) goto L5f
            goto L5c
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.posicube.a.h(java.lang.String):byte[]");
    }
}
