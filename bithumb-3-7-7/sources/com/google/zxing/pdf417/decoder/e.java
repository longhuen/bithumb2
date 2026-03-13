package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f104292a = 900;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f104293b = 901;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f104294c = 902;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f104295d = 924;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f104296e = 925;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f104297f = 926;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f104298g = 927;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f104299h = 928;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f104300i = 923;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f104301j = 922;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f104302k = 913;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f104303l = 15;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f104304m = 25;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f104305n = 27;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f104306o = 27;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f104307p = 28;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f104308q = 28;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f104309r = 29;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f104310s = 29;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final char[] f104311t = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final char[] f104312u = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Charset f104313v = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final BigInteger[] f104314w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f104315x = 2;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f104316a;

        static {
            int[] iArr = new int[b.values().length];
            f104316a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104316a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104316a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104316a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104316a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f104316a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f104314w = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i7 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f104314w;
            if (i7 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i7] = bigIntegerArr2[i7 - 1].multiply(bigIntegerValueOf);
            i7++;
        }
    }

    private e() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r7 >= 6) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        r1.write((byte) (r18 >> ((5 - r7) * 8)));
        r7 = r7 + 1;
        r2 = com.google.zxing.pdf417.decoder.e.f104301j;
        r3 = com.google.zxing.pdf417.decoder.e.f104300i;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int a(int r20, int[] r21, java.nio.charset.Charset r22, int r23, java.lang.StringBuilder r24) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.e.a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.zxing.common.e b(int[] r6, java.lang.String r7) throws com.google.zxing.FormatException {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            r2 = 1
            int r1 = r1 << r2
            r0.<init>(r1)
            java.nio.charset.Charset r1 = com.google.zxing.pdf417.decoder.e.f104313v
            r2 = r6[r2]
            com.google.zxing.pdf417.c r3 = new com.google.zxing.pdf417.c
            r3.<init>()
            r4 = 2
        L12:
            r5 = 0
            r5 = r6[r5]
            if (r4 >= r5) goto L6d
            r5 = 913(0x391, float:1.28E-42)
            if (r2 == r5) goto L58
            switch(r2) {
                case 900: goto L53;
                case 901: goto L4e;
                case 902: goto L49;
                default: goto L1e;
            }
        L1e:
            switch(r2) {
                case 922: goto L44;
                case 923: goto L44;
                case 924: goto L4e;
                case 925: goto L41;
                case 926: goto L3e;
                case 927: goto L2d;
                case 928: goto L28;
                default: goto L21;
            }
        L21:
            int r4 = r4 + (-1)
            int r2 = g(r6, r4, r0)
            goto L60
        L28:
            int r2 = d(r6, r4, r3)
            goto L60
        L2d:
            int r2 = r4 + 1
            r1 = r6[r4]
            com.google.zxing.common.d r1 = com.google.zxing.common.d.b(r1)
            java.lang.String r1 = r1.name()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            goto L60
        L3e:
            int r2 = r4 + 2
            goto L60
        L41:
            int r2 = r4 + 1
            goto L60
        L44:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.a()
            throw r6
        L49:
            int r2 = f(r6, r4, r0)
            goto L60
        L4e:
            int r2 = a(r2, r6, r1, r4, r0)
            goto L60
        L53:
            int r2 = g(r6, r4, r0)
            goto L60
        L58:
            int r2 = r4 + 1
            r4 = r6[r4]
            char r4 = (char) r4
            r0.append(r4)
        L60:
            int r4 = r6.length
            if (r2 >= r4) goto L68
            int r4 = r2 + 1
            r2 = r6[r2]
            goto L12
        L68:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.a()
            throw r6
        L6d:
            int r6 = r0.length()
            if (r6 == 0) goto L81
            com.google.zxing.common.e r6 = new com.google.zxing.common.e
            java.lang.String r0 = r0.toString()
            r1 = 0
            r6.<init>(r1, r0, r1, r7)
            r6.o(r3)
            return r6
        L81:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.a()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.e.b(int[], java.lang.String):com.google.zxing.common.e");
    }

    private static String c(int[] iArr, int i7) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i8 = 0; i8 < i7; i8++) {
            bigIntegerAdd = bigIntegerAdd.add(f104314w[(i7 - i8) - 1].multiply(BigInteger.valueOf(iArr[i8])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.a();
    }

    private static int d(int[] iArr, int i7, com.google.zxing.pdf417.c cVar) throws FormatException {
        if (i7 + 2 > iArr[0]) {
            throw FormatException.a();
        }
        int[] iArr2 = new int[2];
        int i8 = 0;
        while (i8 < 2) {
            iArr2[i8] = iArr[i7];
            i8++;
            i7++;
        }
        cVar.h(Integer.parseInt(c(iArr2, 2)));
        StringBuilder sb = new StringBuilder();
        int iG = g(iArr, i7, sb);
        cVar.e(sb.toString());
        int i9 = iArr[iG];
        if (i9 != f104300i) {
            if (i9 != f104301j) {
                return iG;
            }
            cVar.f(true);
            return iG + 1;
        }
        int i10 = iG + 1;
        int[] iArr3 = new int[iArr[0] - i10];
        boolean z7 = false;
        int i11 = 0;
        while (i10 < iArr[0] && !z7) {
            int i12 = i10 + 1;
            int i13 = iArr[i10];
            if (i13 < 900) {
                iArr3[i11] = i13;
                i11++;
                i10 = i12;
            } else {
                if (i13 != f104301j) {
                    throw FormatException.a();
                }
                cVar.f(true);
                i10 += 2;
                z7 = true;
            }
        }
        cVar.g(Arrays.copyOf(iArr3, i11));
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void e(int[] iArr, int[] iArr2, int i7, StringBuilder sb) {
        b bVar;
        int i8;
        b bVar2 = b.ALPHA;
        b bVar3 = bVar2;
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = iArr[i9];
            char c7 = ' ';
            switch (a.f104316a[bVar2.ordinal()]) {
                case 1:
                    if (i10 < 26) {
                        i8 = i10 + 65;
                        c7 = (char) i8;
                    } else if (i10 != 26) {
                        if (i10 == 27) {
                            bVar2 = b.LOWER;
                        } else if (i10 == 28) {
                            bVar2 = b.MIXED;
                        } else if (i10 == 29) {
                            bVar = b.PUNCT_SHIFT;
                            c7 = 0;
                            b bVar4 = bVar;
                            bVar3 = bVar2;
                            bVar2 = bVar4;
                            break;
                        } else if (i10 == f104302k) {
                            sb.append((char) iArr2[i9]);
                        } else if (i10 == 900) {
                            bVar2 = b.ALPHA;
                        }
                        c7 = 0;
                    }
                    break;
                case 2:
                    if (i10 < 26) {
                        i8 = i10 + 97;
                        c7 = (char) i8;
                    } else if (i10 != 26) {
                        if (i10 != 27) {
                            if (i10 == 28) {
                                bVar2 = b.MIXED;
                            } else if (i10 == 29) {
                                bVar = b.PUNCT_SHIFT;
                            } else if (i10 == f104302k) {
                                sb.append((char) iArr2[i9]);
                            } else if (i10 == 900) {
                                bVar2 = b.ALPHA;
                            }
                            c7 = 0;
                        } else {
                            bVar = b.ALPHA_SHIFT;
                        }
                        c7 = 0;
                        b bVar42 = bVar;
                        bVar3 = bVar2;
                        bVar2 = bVar42;
                    }
                    break;
                case 3:
                    if (i10 < 25) {
                        c7 = f104312u[i10];
                    } else {
                        if (i10 == 25) {
                            bVar2 = b.PUNCT;
                        } else if (i10 != 26) {
                            if (i10 == 27) {
                                bVar2 = b.LOWER;
                            } else if (i10 == 28) {
                                bVar2 = b.ALPHA;
                            } else if (i10 == 29) {
                                bVar = b.PUNCT_SHIFT;
                                c7 = 0;
                                b bVar422 = bVar;
                                bVar3 = bVar2;
                                bVar2 = bVar422;
                                break;
                            } else if (i10 == f104302k) {
                                sb.append((char) iArr2[i9]);
                            } else if (i10 == 900) {
                                bVar2 = b.ALPHA;
                            }
                        }
                        c7 = 0;
                    }
                    break;
                case 4:
                    if (i10 < 29) {
                        c7 = f104311t[i10];
                    } else {
                        if (i10 == 29) {
                            bVar2 = b.ALPHA;
                        } else if (i10 == f104302k) {
                            sb.append((char) iArr2[i9]);
                        } else if (i10 == 900) {
                            bVar2 = b.ALPHA;
                        }
                        c7 = 0;
                    }
                    break;
                case 5:
                    if (i10 < 26) {
                        c7 = (char) (i10 + 65);
                    } else if (i10 != 26) {
                        bVar2 = i10 == 900 ? b.ALPHA : bVar3;
                        c7 = 0;
                    }
                    bVar2 = bVar3;
                    break;
                case 6:
                    if (i10 < 29) {
                        c7 = f104311t[i10];
                        bVar2 = bVar3;
                    } else {
                        if (i10 == 29) {
                            bVar2 = b.ALPHA;
                        } else if (i10 == f104302k) {
                            sb.append((char) iArr2[i9]);
                        } else if (i10 == 900) {
                            bVar2 = b.ALPHA;
                        }
                        c7 = 0;
                    }
                    break;
                default:
                    c7 = 0;
                    break;
            }
            if (c7 != 0) {
                sb.append(c7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0007 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int f(int[] r8, int r9, java.lang.StringBuilder r10) throws com.google.zxing.FormatException {
        /*
            r0 = 15
            int[] r0 = new int[r0]
            r1 = 0
            r2 = 0
        L6:
            r3 = 0
        L7:
            r4 = r8[r1]
            if (r9 >= r4) goto L4a
            if (r2 != 0) goto L4a
            int r5 = r9 + 1
            r6 = r8[r9]
            r7 = 1
            if (r5 != r4) goto L15
            r2 = 1
        L15:
            r4 = 900(0x384, float:1.261E-42)
            if (r6 >= r4) goto L1f
            r0[r3] = r6
            int r3 = r3 + 1
        L1d:
            r9 = r5
            goto L36
        L1f:
            if (r6 == r4) goto L35
            r4 = 901(0x385, float:1.263E-42)
            if (r6 == r4) goto L35
            r4 = 924(0x39c, float:1.295E-42)
            if (r6 == r4) goto L35
            r4 = 928(0x3a0, float:1.3E-42)
            if (r6 == r4) goto L35
            r4 = 923(0x39b, float:1.293E-42)
            if (r6 == r4) goto L35
            r4 = 922(0x39a, float:1.292E-42)
            if (r6 != r4) goto L1d
        L35:
            r2 = 1
        L36:
            int r4 = r3 % 15
            if (r4 == 0) goto L40
            r4 = 902(0x386, float:1.264E-42)
            if (r6 == r4) goto L40
            if (r2 == 0) goto L7
        L40:
            if (r3 <= 0) goto L7
            java.lang.String r3 = c(r0, r3)
            r10.append(r3)
            goto L6
        L4a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.e.f(int[], int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0036. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private static int g(int[] r10, int r11, java.lang.StringBuilder r12) {
        /*
            r0 = 0
            r1 = r10[r0]
            int r2 = r1 - r11
            r3 = 1
            int r2 = r2 << r3
            int[] r2 = new int[r2]
            int r1 = r1 - r11
            int r1 = r1 << r3
            int[] r1 = new int[r1]
            r4 = 0
            r5 = 0
        Lf:
            r6 = r10[r0]
            if (r11 >= r6) goto L4d
            if (r4 != 0) goto L4d
            int r6 = r11 + 1
            r7 = r10[r11]
            r8 = 900(0x384, float:1.261E-42)
            if (r7 >= r8) goto L2b
            int r11 = r7 / 30
            r2[r5] = r11
            int r11 = r5 + 1
            int r7 = r7 % 30
            r2[r11] = r7
            int r5 = r5 + 2
        L29:
            r11 = r6
            goto Lf
        L2b:
            r9 = 913(0x391, float:1.28E-42)
            if (r7 == r9) goto L42
            r9 = 928(0x3a0, float:1.3E-42)
            if (r7 == r9) goto L40
            switch(r7) {
                case 900: goto L3a;
                case 901: goto L40;
                case 902: goto L40;
                default: goto L36;
            }
        L36:
            switch(r7) {
                case 922: goto L40;
                case 923: goto L40;
                case 924: goto L40;
                default: goto L39;
            }
        L39:
            goto L29
        L3a:
            int r11 = r5 + 1
            r2[r5] = r8
            r5 = r11
            goto L29
        L40:
            r4 = 1
            goto Lf
        L42:
            r2[r5] = r9
            int r11 = r11 + 2
            r6 = r10[r6]
            r1[r5] = r6
            int r5 = r5 + 1
            goto Lf
        L4d:
            e(r2, r1, r5, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.e.g(int[], int, java.lang.StringBuilder):int");
    }
}
