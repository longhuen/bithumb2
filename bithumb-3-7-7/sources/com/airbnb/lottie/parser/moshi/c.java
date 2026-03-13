package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.C7758j;
import okio.C7761m;
import okio.InterfaceC7760l;
import okio.V;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f36214g = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f36215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f36216b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f36217c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f36218d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f36219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f36220f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f36221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f36222b;

        private a(String[] strArr, V v7) {
            this.f36221a = strArr;
            this.f36222b = v7;
        }

        public static a a(String... strArr) {
            try {
                C7761m[] c7761mArr = new C7761m[strArr.length];
                C7758j c7758j = new C7758j();
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    c.u(c7758j, strArr[i7]);
                    c7758j.readByte();
                    c7761mArr[i7] = c7758j.lb();
                }
                return new a((String[]) strArr.clone(), V.y(c7761mArr));
            } catch (IOException e7) {
                throw new AssertionError(e7);
            }
        }
    }

    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            f36214g[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = f36214g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    public static c n(InterfaceC7760l interfaceC7760l) {
        return new e(interfaceC7760l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void u(okio.InterfaceC7759k r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = com.airbnb.lottie.parser.moshi.c.f36214g
            r1 = 34
            r7.W8(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = 0
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.N4(r8, r4, r3)
        L2e:
            r7.m4(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.N4(r8, r4, r2)
        L3b:
            r7.W8(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.c.u(okio.k, java.lang.String):void");
    }

    public abstract void b() throws IOException;

    public abstract void c() throws IOException;

    public abstract void d() throws IOException;

    public abstract void f() throws IOException;

    public abstract boolean g() throws IOException;

    public final String getPath() {
        return d.a(this.f36215a, this.f36216b, this.f36217c, this.f36218d);
    }

    public abstract boolean i() throws IOException;

    public abstract double j() throws IOException;

    public abstract int k() throws IOException;

    public abstract String l() throws IOException;

    public abstract String m() throws IOException;

    public abstract b p() throws IOException;

    final void q(int i7) {
        int i8 = this.f36215a;
        int[] iArr = this.f36216b;
        if (i8 == iArr.length) {
            if (i8 == 256) {
                throw new com.airbnb.lottie.parser.moshi.a("Nesting too deep at " + getPath());
            }
            this.f36216b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f36217c;
            this.f36217c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f36218d;
            this.f36218d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f36216b;
        int i9 = this.f36215a;
        this.f36215a = i9 + 1;
        iArr3[i9] = i7;
    }

    public abstract int r(a aVar) throws IOException;

    public abstract void s() throws IOException;

    public abstract void t() throws IOException;

    final com.airbnb.lottie.parser.moshi.b v(String str) throws com.airbnb.lottie.parser.moshi.b {
        throw new com.airbnb.lottie.parser.moshi.b(str + " at path " + getPath());
    }
}
