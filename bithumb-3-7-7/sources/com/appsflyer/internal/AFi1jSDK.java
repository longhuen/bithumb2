package com.appsflyer.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AFi1jSDK {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int $12 = 0;
    private static int $13 = 1;
    public static final Map AFInAppEventParameterName;
    private static long afDebugLog;
    private static int afErrorLog;
    private static byte afErrorLogForExcManagerOnly;
    private static long afInfoLog;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f36595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Object f36596e;
    private static long force;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object f36597i;
    private static byte[] unregisterClient;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f36598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static byte[] f36599w;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028 A[PHI: r0 r3 r6 r7 r8
      0x0028: PHI (r0v9 byte[]) = (r0v3 byte[]), (r0v13 byte[]) binds: [B:8:0x0026, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r3v3 byte[]) = (r3v1 byte[]), (r3v5 byte[]) binds: [B:8:0x0026, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r6v8 int) = (r6v0 int), (r6v13 int) binds: [B:8:0x0026, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r7v7 int) = (r7v1 int), (r7v10 int) binds: [B:8:0x0026, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r8v7 int) = (r8v1 int), (r8v11 int) binds: [B:8:0x0026, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(int r6, int r7, short r8) {
        /*
            int r0 = com.appsflyer.internal.AFi1jSDK.$12
            int r0 = r0 + 89
            int r1 = r0 % 128
            com.appsflyer.internal.AFi1jSDK.$13 = r1
            int r0 = r0 % 2
            r2 = -1
            if (r0 != 0) goto L1c
            int r8 = r8 + 48
            byte[] r0 = com.appsflyer.internal.AFi1jSDK.$$a
            int r3 = r6 + 83
            int r7 = r7 + 41
            byte[] r3 = new byte[r3]
            int r6 = r6 + 110
            if (r0 != 0) goto L39
            goto L28
        L1c:
            int r8 = r8 + 33
            byte[] r0 = com.appsflyer.internal.AFi1jSDK.$$a
            int r3 = r6 + 1
            int r7 = r7 + 4
            byte[] r3 = new byte[r3]
            if (r0 != 0) goto L39
        L28:
            int r1 = r1 + 37
            int r4 = r1 % 128
            com.appsflyer.internal.AFi1jSDK.$12 = r4
            int r1 = r1 % 2
            if (r1 != 0) goto L37
            r1 = r0
            r0 = r8
            r8 = r7
            r7 = r6
            goto L4f
        L37:
            r6 = 0
            throw r6
        L39:
            int r2 = r2 + 1
            byte r1 = (byte) r8
            r3[r2] = r1
            if (r2 != r6) goto L47
            java.lang.String r6 = new java.lang.String
            r7 = 0
            r6.<init>(r3, r7)
            return r6
        L47:
            r1 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r1
            r1 = r0
            r0 = r8
            r8 = r5
        L4f:
            int r6 = -r6
            int r0 = r0 + r6
            int r6 = r0 + (-3)
            int r8 = r8 + 1
            r0 = r1
            r5 = r8
            r8 = r6
            r6 = r7
            r7 = r5
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1jSDK.$$c(int, int, short):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:614:0x1df4, code lost:
    
        r1 = r10.getDeclaredConstructor(java.lang.Object.class, java.lang.Boolean.TYPE);
        r1.setAccessible(true);
        com.appsflyer.internal.AFi1jSDK.f36596e = r1.newInstance(r2, java.lang.Boolean.valueOf(!r34));
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x1e1e, code lost:
    
        r25.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x1e21, code lost:
    
        r42 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x1e2d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:731:0x1fe9, code lost:
    
        r1 = r45[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:733:0x1fec, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x1fc5  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x1ff8 A[Catch: Exception -> 0x0141, TRY_ENTER, TRY_LEAVE, TryCatch #107 {Exception -> 0x0141, blocks: (B:8:0x011d, B:10:0x0131, B:53:0x0376, B:64:0x0401, B:70:0x045d, B:72:0x0463, B:73:0x0464, B:74:0x0465, B:76:0x04bc, B:87:0x04fa, B:92:0x050e, B:98:0x0525, B:106:0x0541, B:727:0x1fd5, B:740:0x1ff8, B:753:0x2077, B:742:0x200b, B:748:0x2053, B:750:0x2059, B:751:0x205a, B:730:0x1fde, B:731:0x1fe9, B:733:0x1fec, B:58:0x037d, B:756:0x209f, B:758:0x20a6, B:759:0x20a7, B:761:0x20a9, B:763:0x20b0, B:764:0x20b1, B:47:0x031e, B:766:0x20b3, B:768:0x20ba, B:769:0x20bb, B:744:0x201f, B:745:0x2050, B:66:0x041e, B:61:0x03d8, B:60:0x039b, B:48:0x033c), top: B:977:0x011d, inners: #24, #28, #48, #53, #59 }] */
    /* JADX WARN: Removed duplicated region for block: B:915:0x0589 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:989:0x200b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:993:0x1ff0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v70 */
    /* JADX WARN: Type inference failed for: r11v84 */
    /* JADX WARN: Type inference failed for: r11v85 */
    /* JADX WARN: Type inference failed for: r11v86 */
    /* JADX WARN: Type inference failed for: r11v87 */
    /* JADX WARN: Type inference failed for: r12v32, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r13v119, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v31 */
    /* JADX WARN: Type inference failed for: r18v32 */
    /* JADX WARN: Type inference failed for: r18v33 */
    /* JADX WARN: Type inference failed for: r18v35 */
    /* JADX WARN: Type inference failed for: r18v36 */
    /* JADX WARN: Type inference failed for: r18v37 */
    /* JADX WARN: Type inference failed for: r18v38 */
    /* JADX WARN: Type inference failed for: r18v39 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v40 */
    /* JADX WARN: Type inference failed for: r18v41 */
    /* JADX WARN: Type inference failed for: r18v42 */
    /* JADX WARN: Type inference failed for: r18v43 */
    /* JADX WARN: Type inference failed for: r18v44 */
    /* JADX WARN: Type inference failed for: r18v45 */
    /* JADX WARN: Type inference failed for: r18v46 */
    /* JADX WARN: Type inference failed for: r18v47 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v165, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v235, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v297, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v51, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v69, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v80, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v19, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v21 */
    /* JADX WARN: Type inference failed for: r25v22 */
    /* JADX WARN: Type inference failed for: r25v23 */
    /* JADX WARN: Type inference failed for: r25v24 */
    /* JADX WARN: Type inference failed for: r25v25, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r25v26 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v30 */
    /* JADX WARN: Type inference failed for: r25v31 */
    /* JADX WARN: Type inference failed for: r25v32 */
    /* JADX WARN: Type inference failed for: r25v33 */
    /* JADX WARN: Type inference failed for: r25v34 */
    /* JADX WARN: Type inference failed for: r25v35 */
    /* JADX WARN: Type inference failed for: r25v36 */
    /* JADX WARN: Type inference failed for: r25v37 */
    /* JADX WARN: Type inference failed for: r25v38 */
    /* JADX WARN: Type inference failed for: r25v39 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v40 */
    /* JADX WARN: Type inference failed for: r25v41 */
    /* JADX WARN: Type inference failed for: r25v42 */
    /* JADX WARN: Type inference failed for: r25v43 */
    /* JADX WARN: Type inference failed for: r25v44 */
    /* JADX WARN: Type inference failed for: r25v45 */
    /* JADX WARN: Type inference failed for: r25v46 */
    /* JADX WARN: Type inference failed for: r25v47 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r2v330, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r3v107, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v116, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v190, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r3v216, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v87, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v192 */
    /* JADX WARN: Type inference failed for: r4v196, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v229 */
    /* JADX WARN: Type inference failed for: r4v64, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r55v1 */
    /* JADX WARN: Type inference failed for: r55v11 */
    /* JADX WARN: Type inference failed for: r55v13 */
    /* JADX WARN: Type inference failed for: r55v14 */
    /* JADX WARN: Type inference failed for: r55v15 */
    /* JADX WARN: Type inference failed for: r55v16 */
    /* JADX WARN: Type inference failed for: r55v17 */
    /* JADX WARN: Type inference failed for: r55v2 */
    /* JADX WARN: Type inference failed for: r55v22 */
    /* JADX WARN: Type inference failed for: r55v24 */
    /* JADX WARN: Type inference failed for: r55v3 */
    /* JADX WARN: Type inference failed for: r55v30 */
    /* JADX WARN: Type inference failed for: r55v31 */
    /* JADX WARN: Type inference failed for: r55v32 */
    /* JADX WARN: Type inference failed for: r55v4 */
    /* JADX WARN: Type inference failed for: r55v5 */
    /* JADX WARN: Type inference failed for: r55v51 */
    /* JADX WARN: Type inference failed for: r55v53 */
    /* JADX WARN: Type inference failed for: r55v54 */
    /* JADX WARN: Type inference failed for: r55v55 */
    /* JADX WARN: Type inference failed for: r55v56 */
    /* JADX WARN: Type inference failed for: r55v57 */
    /* JADX WARN: Type inference failed for: r55v58 */
    /* JADX WARN: Type inference failed for: r55v59 */
    /* JADX WARN: Type inference failed for: r55v6 */
    /* JADX WARN: Type inference failed for: r55v60 */
    /* JADX WARN: Type inference failed for: r55v61 */
    /* JADX WARN: Type inference failed for: r55v65 */
    /* JADX WARN: Type inference failed for: r55v66 */
    /* JADX WARN: Type inference failed for: r5v202, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r6v232, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v178, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v49, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v130 */
    /* JADX WARN: Type inference failed for: r8v291, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v59, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v65, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v72, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r9v119, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r9v126 */
    /* JADX WARN: Type inference failed for: r9v260 */
    /* JADX WARN: Type inference failed for: r9v261 */
    /* JADX WARN: Type inference failed for: r9v262 */
    /* JADX WARN: Type inference failed for: r9v263 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    static {
        /*
            Method dump skipped, instruction units count: 8436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1jSDK.<clinit>():void");
    }

    private AFi1jSDK() {
    }

    public static Object getMediationNetwork(char c7, int i7, int i8) throws Throwable {
        int i9 = $11;
        int i10 = (i9 & 91) + (i9 | 91);
        $10 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        Object obj = f36596e;
        $10 = (i9 + 93) % 128;
        try {
            Object[] objArr = {Character.valueOf(c7), Integer.valueOf(i7), Integer.valueOf(i8)};
            byte b7 = $$a[904];
            int i11 = $$b;
            Class<?> cls = Class.forName($$c(b7, (short) (b7 | 539), (byte) i11), true, (ClassLoader) f36597i);
            String str$$c = $$c(r9[13], (short) (i11 | 1077), r9[904]);
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, Character.TYPE, cls2, cls2).invoke(obj, objArr);
            $10 = ($11 + 49) % 128;
            return objInvoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int getMonetizationNetwork(int i7) throws Throwable {
        int i8 = $11;
        int i9 = i8 + 15;
        $10 = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
        Object obj = f36596e;
        $10 = (i8 + 37) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i7)};
            byte b7 = $$a[904];
            int i10 = $$b;
            return ((Integer) Class.forName($$c(b7, (short) (b7 | 539), (byte) i10), true, (ClassLoader) f36597i).getMethod($$c(r8[324], (short) 1166, (byte) (i10 + 4)), Integer.TYPE).invoke(obj, objArr)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void init$0() {
        int i7;
        int i8 = $10 + 121;
        $11 = i8 % 128;
        if (i8 % 2 == 0) {
            byte[] bArr = new byte[1191];
            System.arraycopy("~\u000b\u001ctð\u0007ï\u0000\u0003\u00023Äò\u000eî\u0005ü\u0003íBèÑ\u0000úú\b\u0002ñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Í\u000b\föõýñÿ<Êîýú\n÷ð\u0011ðð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001úë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þÿî+Úú\u0004ï,Øôÿî.Ñ\bü\u001fßûø\u0000\u001eØôÿî.ßûø\u0000\u001eØôÈ\u0000ê\u0010/È\u0000ê\u0010/\u0006è\u00120Â÷>åÚú\u0004\u0006è\u00120Â÷>·\u0004ú\tøô\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõÿî!Û\u0000ü\bðûøñ\bü\u0003ùÿûø\u0000ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\föé\u0013ø÷ÿð\u0014â\u0006ò\f\u0012÷\u0013õ\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñôúù\u000b\u0012ú\u0010õËëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ûÍ'Ï*\u0005ûüÊ2úúÑÿûÿû3ÿî\u001fêï\u0001÷\u0000\fû\u0006è\u00120½\u0006îCÖ\u0000\u0003ÿî!ìê\t\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñ\n\u0001ú\u001bÎ\u0006ýð\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñìý\u000eå\u0013ñüôñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøØ7½\u001b\föñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøÚ5Í\u000b\föõýÿî$Ûþ\u0006î\bì\u0016ê\b÷þ\u001dæîú\u0005ú\u0004\u0005ÿö\n\u0001ú\u000bî\u001fê\u0001ú\u0012Þÿð\u0012ù\u0011õ\u0002\u0006ò\fÿî+ÿ\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú÷\b\b\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ú\u000bú\u001dÜêÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tüö\u0004î\fÿî.Ô\bëý$Ú\u000búüð\u0006è\u00120¶þ\bú;±\u000eö?Ñîö$Øûøþ\u001eÜÿ\n\u0001ñÿî#æê\u0001,Ô÷ÿö\u0006è\u00120¶þ\bú;±\u000eö?Ñîö(Ô÷ÿöÿî\u001eçì\u0012\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñ\u0002*Æ\u0002\f!Ìý\u000eå\u0006è\u00120Â÷>èÔúù\u000b\u0001üó\u0004\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþð\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüð\u0002\u000eî\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüð\fê\t\u0019àóü\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þÿî.Ñÿúþþ\u0006ô÷\u001dØ\u0006\b\u0012õ\u0015õú\u000bú\u001eÔ\bëýñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Ä\u0014\fö$¸Ëëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Éú1Í*üþ\u0000ýýÊþ\u0000úýüþ4\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïHø\u0002Ú\u000fêì\u000eôö\r\u001eàê\u0010ÿî\u001fêì\u000eôö\rÿî.Ë\u0000ý\nô\bç-Ó\u00018ÿþ÷ñÑ\bü".getBytes("ISO-8859-1"), 0, bArr, 0, 1191);
            $$a = bArr;
            i7 = 97;
        } else {
            byte[] bArr2 = new byte[1191];
            System.arraycopy("~\u000b\u001ctð\u0007ï\u0000\u0003\u00023Äò\u000eî\u0005ü\u0003íBèÑ\u0000úú\b\u0002ñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Í\u000b\föõýñÿ<Êîýú\n÷ð\u0011ðð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001úë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þÿî+Úú\u0004ï,Øôÿî.Ñ\bü\u001fßûø\u0000\u001eØôÿî.ßûø\u0000\u001eØôÈ\u0000ê\u0010/È\u0000ê\u0010/\u0006è\u00120Â÷>åÚú\u0004\u0006è\u00120Â÷>·\u0004ú\tøô\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõÿî!Û\u0000ü\bðûøñ\bü\u0003ùÿûø\u0000ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\föé\u0013ø÷ÿð\u0014â\u0006ò\f\u0012÷\u0013õ\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñôúù\u000b\u0012ú\u0010õËëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ûÍ'Ï*\u0005ûüÊ2úúÑÿûÿû3ÿî\u001fêï\u0001÷\u0000\fû\u0006è\u00120½\u0006îCÖ\u0000\u0003ÿî!ìê\t\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñ\n\u0001ú\u001bÎ\u0006ýð\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñìý\u000eå\u0013ñüôñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøØ7½\u001b\föñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøÚ5Í\u000b\föõýÿî$Ûþ\u0006î\bì\u0016ê\b÷þ\u001dæîú\u0005ú\u0004\u0005ÿö\n\u0001ú\u000bî\u001fê\u0001ú\u0012Þÿð\u0012ù\u0011õ\u0002\u0006ò\fÿî+ÿ\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú÷\b\b\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ú\u000bú\u001dÜêÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tüö\u0004î\fÿî.Ô\bëý$Ú\u000búüð\u0006è\u00120¶þ\bú;±\u000eö?Ñîö$Øûøþ\u001eÜÿ\n\u0001ñÿî#æê\u0001,Ô÷ÿö\u0006è\u00120¶þ\bú;±\u000eö?Ñîö(Ô÷ÿöÿî\u001eçì\u0012\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñ\u0002*Æ\u0002\f!Ìý\u000eå\u0006è\u00120Â÷>èÔúù\u000b\u0001üó\u0004\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþð\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüð\u0002\u000eî\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüð\fê\t\u0019àóü\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þÿî.Ñÿúþþ\u0006ô÷\u001dØ\u0006\b\u0012õ\u0015õú\u000bú\u001eÔ\bëýñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Ä\u0014\fö$¸Ëëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Éú1Í*üþ\u0000ýýÊþ\u0000úýüþ4\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïHø\u0002Ú\u000fêì\u000eôö\r\u001eàê\u0010ÿî\u001fêì\u000eôö\rÿî.Ë\u0000ý\nô\bç-Ó\u00018ÿþ÷ñÑ\bü".getBytes("ISO-8859-1"), 0, bArr2, 0, 1191);
            $$a = bArr2;
            i7 = 66;
        }
        $$b = i7;
    }

    public static int getMonetizationNetwork(Object obj) throws Throwable {
        int i7 = $11;
        Object obj2 = f36596e;
        $10 = (i7 + 11) % 128;
        try {
            Object[] objArr = {obj};
            byte b7 = $$a[904];
            int i8 = $$b;
            int iIntValue = ((Integer) Class.forName($$c(b7, (short) ((b7 ^ 539) | (b7 & 539)), (byte) i8), true, (ClassLoader) f36597i).getMethod($$c(r8[219], (short) 1157, (byte) (((i8 | 4) << 1) - (i8 ^ 4))), Object.class).invoke(obj2, objArr)).intValue();
            int i9 = $11;
            $10 = ((i9 & 77) + (i9 | 77)) % 128;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void getMonetizationNetwork(int i7, int i8) {
        int i9 = $10;
        $11 = ((i9 ^ 25) + ((i9 & 25) << 1)) % 128;
    }
}
