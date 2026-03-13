package com.google.gson.stream;

import com.google.gson.internal.f;
import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import kotlin.text.S;
import org.apache.commons.lang3.j;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f102353A = 10;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f102354B = 11;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int f102355C = 12;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f102356D = 13;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int f102357E = 14;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int f102358F = 15;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final int f102359G = 16;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final int f102360H = 17;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final int f102361I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final int f102362J = 1;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final int f102363K = 2;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final int f102364L = 3;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final int f102365M = 4;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final int f102366N = 5;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final int f102367O = 6;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final int f102368P = 7;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    static final int f102369Q = 1024;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f102370p = -922337203685477580L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f102371q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f102372r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f102373s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f102374t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f102375u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f102376v = 5;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f102377w = 6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f102378x = 7;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f102379y = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f102380z = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f102381a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f102389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f102390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f102391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f102392l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String[] f102394n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f102395o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f102382b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char[] f102383c = new char[1024];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f102384d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f102385e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f102386f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f102387g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f102388h = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f102393m = 1;

    /* JADX INFO: renamed from: com.google.gson.stream.a$a, reason: collision with other inner class name */
    class C0905a extends f {
        C0905a() {
        }

        @Override // com.google.gson.internal.f
        public void a(a aVar) throws IOException {
            if (aVar instanceof com.google.gson.internal.bind.a) {
                ((com.google.gson.internal.bind.a) aVar).X();
                return;
            }
            int iF = aVar.f102388h;
            if (iF == 0) {
                iF = aVar.f();
            }
            if (iF == 13) {
                aVar.f102388h = 9;
                return;
            }
            if (iF == 12) {
                aVar.f102388h = 8;
                return;
            }
            if (iF == 14) {
                aVar.f102388h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.F() + aVar.q());
        }
    }

    static {
        f.f102292a = new C0905a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f102392l = iArr;
        iArr[0] = 6;
        this.f102394n = new String[32];
        this.f102395o = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f102381a = reader;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String E() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f102384d
            int r4 = r3 + r2
            int r5 = r6.f102385e
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f102383c
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.c()
            goto L5c
        L4e:
            char[] r3 = r6.f102383c
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.j(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f102383c
            int r4 = r6.f102384d
            r0.append(r3, r4, r2)
            int r3 = r6.f102384d
            int r3 = r3 + r2
            r6.f102384d = r3
            r2 = 1
            boolean r2 = r6.j(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f102383c
            int r3 = r6.f102384d
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f102383c
            int r3 = r6.f102384d
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f102384d
            int r2 = r2 + r1
            r6.f102384d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.E():java.lang.String");
    }

    private int G() throws IOException {
        String str;
        String str2;
        int i7;
        char c7 = this.f102383c[this.f102384d];
        if (c7 == 't' || c7 == 'T') {
            str = "true";
            str2 = "TRUE";
            i7 = 5;
        } else if (c7 == 'f' || c7 == 'F') {
            str = "false";
            str2 = "FALSE";
            i7 = 6;
        } else {
            if (c7 != 'n' && c7 != 'N') {
                return 0;
            }
            str = OPBioAuthKeyManager.f123414o;
            str2 = "NULL";
            i7 = 7;
        }
        int length = str.length();
        for (int i8 = 1; i8 < length; i8++) {
            if (this.f102384d + i8 >= this.f102385e && !j(i8 + 1)) {
                return 0;
            }
            char c8 = this.f102383c[this.f102384d + i8];
            if (c8 != str.charAt(i8) && c8 != str2.charAt(i8)) {
                return 0;
            }
        }
        if ((this.f102384d + length < this.f102385e || j(length + 1)) && p(this.f102383c[this.f102384d + length])) {
            return 0;
        }
        this.f102384d += length;
        this.f102388h = i7;
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        if (p(r14) != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        if (r9 != 2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        if (r10 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x009d, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009f, code lost:
    
        if (r13 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a5, code lost:
    
        if (r11 != 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a7, code lost:
    
        if (r13 != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a9, code lost:
    
        if (r13 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ac, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ad, code lost:
    
        r18.f102389i = r11;
        r18.f102384d += r8;
        r18.f102388h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b8, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b9, code lost:
    
        if (r9 == 2) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bc, code lost:
    
        if (r9 == 4) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00bf, code lost:
    
        if (r9 != 7) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c2, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c4, code lost:
    
        r18.f102390j = r8;
        r18.f102388h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ca, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00cb, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int H() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.H():int");
    }

    private void I(int i7) {
        int i8 = this.f102393m;
        int[] iArr = this.f102392l;
        if (i8 == iArr.length) {
            int i9 = i8 * 2;
            this.f102392l = Arrays.copyOf(iArr, i9);
            this.f102395o = Arrays.copyOf(this.f102395o, i9);
            this.f102394n = (String[]) Arrays.copyOf(this.f102394n, i9);
        }
        int[] iArr2 = this.f102392l;
        int i10 = this.f102393m;
        this.f102393m = i10 + 1;
        iArr2[i10] = i7;
    }

    private char J() throws IOException {
        int i7;
        if (this.f102384d == this.f102385e && !j(1)) {
            throw R("Unterminated escape sequence");
        }
        char[] cArr = this.f102383c;
        int i8 = this.f102384d;
        int i9 = i8 + 1;
        this.f102384d = i9;
        char c7 = cArr[i8];
        if (c7 == '\n') {
            this.f102386f++;
            this.f102387g = i9;
        } else if (c7 != '\"' && c7 != '\'' && c7 != '/' && c7 != '\\') {
            if (c7 == 'b') {
                return '\b';
            }
            if (c7 == 'f') {
                return '\f';
            }
            if (c7 == 'n') {
                return '\n';
            }
            if (c7 == 'r') {
                return j.f151056e;
            }
            if (c7 == 't') {
                return '\t';
            }
            if (c7 != 'u') {
                throw R("Invalid escape sequence");
            }
            if (i8 + 5 > this.f102385e && !j(4)) {
                throw R("Unterminated escape sequence");
            }
            int i10 = this.f102384d;
            int i11 = i10 + 4;
            char c8 = 0;
            while (i10 < i11) {
                char c9 = this.f102383c[i10];
                char c10 = (char) (c8 << 4);
                if (c9 >= '0' && c9 <= '9') {
                    i7 = c9 - '0';
                } else if (c9 >= 'a' && c9 <= 'f') {
                    i7 = c9 - 'W';
                } else {
                    if (c9 < 'A' || c9 > 'F') {
                        throw new NumberFormatException("\\u" + new String(this.f102383c, this.f102384d, 4));
                    }
                    i7 = c9 - '7';
                }
                c8 = (char) (c10 + i7);
                i10++;
            }
            this.f102384d += 4;
            return c8;
        }
        return c7;
    }

    private void L(char c7) throws IOException {
        char[] cArr = this.f102383c;
        do {
            int i7 = this.f102384d;
            int i8 = this.f102385e;
            while (i7 < i8) {
                int i9 = i7 + 1;
                char c8 = cArr[i7];
                if (c8 == c7) {
                    this.f102384d = i9;
                    return;
                }
                if (c8 == '\\') {
                    this.f102384d = i9;
                    J();
                    i7 = this.f102384d;
                    i8 = this.f102385e;
                } else {
                    if (c8 == '\n') {
                        this.f102386f++;
                        this.f102387g = i9;
                    }
                    i7 = i9;
                }
            }
            this.f102384d = i7;
        } while (j(1));
        throw R("Unterminated string");
    }

    private boolean N(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f102384d + length > this.f102385e && !j(length)) {
                return false;
            }
            char[] cArr = this.f102383c;
            int i7 = this.f102384d;
            if (cArr[i7] != '\n') {
                for (int i8 = 0; i8 < length; i8++) {
                    if (this.f102383c[this.f102384d + i8] != str.charAt(i8)) {
                        break;
                    }
                }
                return true;
            }
            this.f102386f++;
            this.f102387g = i7 + 1;
            this.f102384d++;
        }
    }

    private void O() throws IOException {
        char c7;
        do {
            if (this.f102384d >= this.f102385e && !j(1)) {
                return;
            }
            char[] cArr = this.f102383c;
            int i7 = this.f102384d;
            int i8 = i7 + 1;
            this.f102384d = i8;
            c7 = cArr[i7];
            if (c7 == '\n') {
                this.f102386f++;
                this.f102387g = i8;
                return;
            }
        } while (c7 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void P() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f102384d
            int r2 = r1 + r0
            int r3 = r4.f102385e
            if (r2 >= r3) goto L51
            char[] r2 = r4.f102383c
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.c()
        L4b:
            int r1 = r4.f102384d
            int r1 = r1 + r0
            r4.f102384d = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f102384d = r1
            r0 = 1
            boolean r0 = r4.j(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.P():void");
    }

    private IOException R(String str) throws IOException {
        throw new MalformedJsonException(str + q());
    }

    private void c() throws IOException {
        if (!this.f102382b) {
            throw R("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void d() throws IOException {
        w(true);
        int i7 = this.f102384d;
        this.f102384d = i7 - 1;
        if (i7 + 4 <= this.f102385e || j(5)) {
            int i8 = this.f102384d;
            char[] cArr = this.f102383c;
            if (cArr[i8] == ')' && cArr[i8 + 1] == ']' && cArr[i8 + 2] == '}' && cArr[i8 + 3] == '\'' && cArr[i8 + 4] == '\n') {
                this.f102384d = i8 + 5;
            }
        }
    }

    private boolean j(int i7) throws IOException {
        int i8;
        int i9;
        char[] cArr = this.f102383c;
        int i10 = this.f102387g;
        int i11 = this.f102384d;
        this.f102387g = i10 - i11;
        int i12 = this.f102385e;
        if (i12 != i11) {
            int i13 = i12 - i11;
            this.f102385e = i13;
            System.arraycopy(cArr, i11, cArr, 0, i13);
        } else {
            this.f102385e = 0;
        }
        this.f102384d = 0;
        do {
            Reader reader = this.f102381a;
            int i14 = this.f102385e;
            int i15 = reader.read(cArr, i14, cArr.length - i14);
            if (i15 == -1) {
                return false;
            }
            i8 = this.f102385e + i15;
            this.f102385e = i8;
            if (this.f102386f == 0 && (i9 = this.f102387g) == 0 && i8 > 0 && cArr[0] == 65279) {
                this.f102384d++;
                this.f102387g = i9 + 1;
                i7++;
            }
        } while (i8 < i7);
        return true;
    }

    private String k(boolean z7) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i7 = 0;
        while (true) {
            int i8 = this.f102393m;
            if (i7 >= i8) {
                return sb.toString();
            }
            int i9 = this.f102392l[i7];
            if (i9 == 1 || i9 == 2) {
                int i10 = this.f102395o[i7];
                if (z7 && i10 > 0 && i7 == i8 - 1) {
                    i10--;
                }
                sb.append('[');
                sb.append(i10);
                sb.append(']');
            } else if (i9 == 3 || i9 == 4 || i9 == 5) {
                sb.append(k.f151057a);
                String str = this.f102394n[i7];
                if (str != null) {
                    sb.append(str);
                }
            }
            i7++;
        }
    }

    private boolean p(char c7) throws IOException {
        if (c7 == '\t' || c7 == '\n' || c7 == '\f' || c7 == '\r' || c7 == ' ') {
            return false;
        }
        if (c7 != '#') {
            if (c7 == ',') {
                return false;
            }
            if (c7 != '/' && c7 != '=') {
                if (c7 == '{' || c7 == '}' || c7 == ':') {
                    return false;
                }
                if (c7 != ';') {
                    switch (c7) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    private int w(boolean z7) throws IOException {
        char[] cArr = this.f102383c;
        int i7 = this.f102384d;
        int i8 = this.f102385e;
        while (true) {
            if (i7 == i8) {
                this.f102384d = i7;
                if (!j(1)) {
                    if (!z7) {
                        return -1;
                    }
                    throw new EOFException("End of input" + q());
                }
                i7 = this.f102384d;
                i8 = this.f102385e;
            }
            int i9 = i7 + 1;
            char c7 = cArr[i7];
            if (c7 == '\n') {
                this.f102386f++;
                this.f102387g = i9;
            } else if (c7 != ' ' && c7 != '\r' && c7 != '\t') {
                if (c7 == '/') {
                    this.f102384d = i9;
                    if (i9 == i8) {
                        this.f102384d = i7;
                        boolean zJ = j(2);
                        this.f102384d++;
                        if (!zJ) {
                            return c7;
                        }
                    }
                    c();
                    int i10 = this.f102384d;
                    char c8 = cArr[i10];
                    if (c8 == '*') {
                        this.f102384d = i10 + 1;
                        if (!N("*/")) {
                            throw R("Unterminated comment");
                        }
                        i7 = this.f102384d + 2;
                        i8 = this.f102385e;
                    } else {
                        if (c8 != '/') {
                            return c7;
                        }
                        this.f102384d = i10 + 1;
                        O();
                        i7 = this.f102384d;
                        i8 = this.f102385e;
                    }
                } else {
                    if (c7 != '#') {
                        this.f102384d = i9;
                        return c7;
                    }
                    this.f102384d = i9;
                    c();
                    O();
                    i7 = this.f102384d;
                    i8 = this.f102385e;
                }
            }
            i7 = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f102384d = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String y(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r0 = r9.f102383c
            r1 = 0
        L3:
            int r2 = r9.f102384d
            int r3 = r9.f102385e
        L7:
            r4 = r3
            r3 = r2
        L9:
            r5 = 16
            r6 = 1
            if (r2 >= r4) goto L5a
            int r7 = r2 + 1
            char r2 = r0[r2]
            if (r2 != r10) goto L28
            r9.f102384d = r7
            int r7 = r7 - r3
            int r7 = r7 - r6
            if (r1 != 0) goto L20
            java.lang.String r10 = new java.lang.String
            r10.<init>(r0, r3, r7)
            return r10
        L20:
            r1.append(r0, r3, r7)
            java.lang.String r10 = r1.toString()
            return r10
        L28:
            r8 = 92
            if (r2 != r8) goto L4d
            r9.f102384d = r7
            int r7 = r7 - r3
            int r2 = r7 + (-1)
            if (r1 != 0) goto L3e
            int r7 = r7 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r7, r5)
            r1.<init>(r4)
        L3e:
            r1.append(r0, r3, r2)
            char r2 = r9.J()
            r1.append(r2)
            int r2 = r9.f102384d
            int r3 = r9.f102385e
            goto L7
        L4d:
            r5 = 10
            if (r2 != r5) goto L58
            int r2 = r9.f102386f
            int r2 = r2 + r6
            r9.f102386f = r2
            r9.f102387g = r7
        L58:
            r2 = r7
            goto L9
        L5a:
            if (r1 != 0) goto L6a
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6a:
            int r4 = r2 - r3
            r1.append(r0, r3, r4)
            r9.f102384d = r2
            boolean r2 = r9.j(r6)
            if (r2 == 0) goto L78
            goto L3
        L78:
            java.lang.String r10 = "Unterminated string"
            java.io.IOException r10 = r9.R(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.y(char):java.lang.String");
    }

    public String D() throws IOException {
        String str;
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 10) {
            str = E();
        } else if (iF == 8) {
            str = y('\'');
        } else if (iF == 9) {
            str = y(S.f144673b);
        } else if (iF == 11) {
            str = this.f102391k;
            this.f102391k = null;
        } else if (iF == 15) {
            str = Long.toString(this.f102389i);
        } else {
            if (iF != 16) {
                throw new IllegalStateException("Expected a string but was " + F() + q());
            }
            str = new String(this.f102383c, this.f102384d, this.f102390j);
            this.f102384d += this.f102390j;
        }
        this.f102388h = 0;
        int[] iArr = this.f102395o;
        int i7 = this.f102393m - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }

    public c F() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        switch (iF) {
            case 1:
                return c.BEGIN_OBJECT;
            case 2:
                return c.END_OBJECT;
            case 3:
                return c.BEGIN_ARRAY;
            case 4:
                return c.END_ARRAY;
            case 5:
            case 6:
                return c.BOOLEAN;
            case 7:
                return c.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.STRING;
            case 12:
            case 13:
            case 14:
                return c.NAME;
            case 15:
            case 16:
                return c.NUMBER;
            case 17:
                return c.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void K(boolean z7) {
        this.f102382b = z7;
    }

    public void Q() throws IOException {
        int i7 = 0;
        do {
            int iF = this.f102388h;
            if (iF == 0) {
                iF = f();
            }
            if (iF == 3) {
                I(1);
            } else if (iF == 1) {
                I(3);
            } else if (iF == 4 || iF == 2) {
                this.f102393m--;
                i7--;
                this.f102388h = 0;
            } else {
                if (iF == 14 || iF == 10) {
                    P();
                } else if (iF == 8 || iF == 12) {
                    L('\'');
                } else if (iF == 9 || iF == 13) {
                    L(S.f144673b);
                } else if (iF == 16) {
                    this.f102384d += this.f102390j;
                }
                this.f102388h = 0;
            }
            i7++;
            this.f102388h = 0;
        } while (i7 != 0);
        int[] iArr = this.f102395o;
        int i8 = this.f102393m;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.f102394n[i8 - 1] = OPBioAuthKeyManager.f123414o;
    }

    public void a() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 3) {
            I(1);
            this.f102395o[this.f102393m - 1] = 0;
            this.f102388h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + F() + q());
        }
    }

    public void b() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 1) {
            I(3);
            this.f102388h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + F() + q());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f102388h = 0;
        this.f102392l[0] = 8;
        this.f102393m = 1;
        this.f102381a.close();
    }

    int f() throws IOException {
        int iW;
        int[] iArr = this.f102392l;
        int i7 = this.f102393m;
        int i8 = iArr[i7 - 1];
        if (i8 == 1) {
            iArr[i7 - 1] = 2;
        } else if (i8 == 2) {
            int iW2 = w(true);
            if (iW2 != 44) {
                if (iW2 != 59) {
                    if (iW2 != 93) {
                        throw R("Unterminated array");
                    }
                    this.f102388h = 4;
                    return 4;
                }
                c();
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7 - 1] = 4;
                if (i8 == 5 && (iW = w(true)) != 44) {
                    if (iW != 59) {
                        if (iW != 125) {
                            throw R("Unterminated object");
                        }
                        this.f102388h = 2;
                        return 2;
                    }
                    c();
                }
                int iW3 = w(true);
                if (iW3 == 34) {
                    this.f102388h = 13;
                    return 13;
                }
                if (iW3 == 39) {
                    c();
                    this.f102388h = 12;
                    return 12;
                }
                if (iW3 == 125) {
                    if (i8 == 5) {
                        throw R("Expected name");
                    }
                    this.f102388h = 2;
                    return 2;
                }
                c();
                this.f102384d--;
                if (!p((char) iW3)) {
                    throw R("Expected name");
                }
                this.f102388h = 14;
                return 14;
            }
            if (i8 == 4) {
                iArr[i7 - 1] = 5;
                int iW4 = w(true);
                if (iW4 != 58) {
                    if (iW4 != 61) {
                        throw R("Expected ':'");
                    }
                    c();
                    if (this.f102384d < this.f102385e || j(1)) {
                        char[] cArr = this.f102383c;
                        int i9 = this.f102384d;
                        if (cArr[i9] == '>') {
                            this.f102384d = i9 + 1;
                        }
                    }
                }
            } else if (i8 == 6) {
                if (this.f102382b) {
                    d();
                }
                this.f102392l[this.f102393m - 1] = 7;
            } else if (i8 == 7) {
                if (w(false) == -1) {
                    this.f102388h = 17;
                    return 17;
                }
                c();
                this.f102384d--;
            } else if (i8 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iW5 = w(true);
        if (iW5 == 34) {
            this.f102388h = 9;
            return 9;
        }
        if (iW5 == 39) {
            c();
            this.f102388h = 8;
            return 8;
        }
        if (iW5 != 44 && iW5 != 59) {
            if (iW5 == 91) {
                this.f102388h = 3;
                return 3;
            }
            if (iW5 != 93) {
                if (iW5 == 123) {
                    this.f102388h = 1;
                    return 1;
                }
                this.f102384d--;
                int iG = G();
                if (iG != 0) {
                    return iG;
                }
                int iH = H();
                if (iH != 0) {
                    return iH;
                }
                if (!p(this.f102383c[this.f102384d])) {
                    throw R("Expected value");
                }
                c();
                this.f102388h = 10;
                return 10;
            }
            if (i8 == 1) {
                this.f102388h = 4;
                return 4;
            }
        }
        if (i8 != 1 && i8 != 2) {
            throw R("Unexpected value");
        }
        c();
        this.f102384d--;
        this.f102388h = 7;
        return 7;
    }

    public void g() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + F() + q());
        }
        int i7 = this.f102393m;
        this.f102393m = i7 - 1;
        int[] iArr = this.f102395o;
        int i8 = i7 - 2;
        iArr[i8] = iArr[i8] + 1;
        this.f102388h = 0;
    }

    public String getPath() {
        return k(false);
    }

    public void i() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + F() + q());
        }
        int i7 = this.f102393m;
        int i8 = i7 - 1;
        this.f102393m = i8;
        this.f102394n[i8] = null;
        int[] iArr = this.f102395o;
        int i9 = i7 - 2;
        iArr[i9] = iArr[i9] + 1;
        this.f102388h = 0;
    }

    public String l() {
        return k(true);
    }

    public boolean m() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        return (iF == 2 || iF == 4 || iF == 17) ? false : true;
    }

    public final boolean n() {
        return this.f102382b;
    }

    String q() {
        return " at line " + (this.f102386f + 1) + " column " + ((this.f102384d - this.f102387g) + 1) + " path " + getPath();
    }

    public boolean r() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 5) {
            this.f102388h = 0;
            int[] iArr = this.f102395o;
            int i7 = this.f102393m - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (iF == 6) {
            this.f102388h = 0;
            int[] iArr2 = this.f102395o;
            int i8 = this.f102393m - 1;
            iArr2[i8] = iArr2[i8] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + F() + q());
    }

    public double s() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            this.f102388h = 0;
            int[] iArr = this.f102395o;
            int i7 = this.f102393m - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f102389i;
        }
        if (iF == 16) {
            this.f102391k = new String(this.f102383c, this.f102384d, this.f102390j);
            this.f102384d += this.f102390j;
        } else if (iF == 8 || iF == 9) {
            this.f102391k = y(iF == 8 ? '\'' : S.f144673b);
        } else if (iF == 10) {
            this.f102391k = E();
        } else if (iF != 11) {
            throw new IllegalStateException("Expected a double but was " + F() + q());
        }
        this.f102388h = 11;
        double d7 = Double.parseDouble(this.f102391k);
        if (!this.f102382b && (Double.isNaN(d7) || Double.isInfinite(d7))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d7 + q());
        }
        this.f102391k = null;
        this.f102388h = 0;
        int[] iArr2 = this.f102395o;
        int i8 = this.f102393m - 1;
        iArr2[i8] = iArr2[i8] + 1;
        return d7;
    }

    public int t() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            long j7 = this.f102389i;
            int i7 = (int) j7;
            if (j7 == i7) {
                this.f102388h = 0;
                int[] iArr = this.f102395o;
                int i8 = this.f102393m - 1;
                iArr[i8] = iArr[i8] + 1;
                return i7;
            }
            throw new NumberFormatException("Expected an int but was " + this.f102389i + q());
        }
        if (iF == 16) {
            this.f102391k = new String(this.f102383c, this.f102384d, this.f102390j);
            this.f102384d += this.f102390j;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                throw new IllegalStateException("Expected an int but was " + F() + q());
            }
            if (iF == 10) {
                this.f102391k = E();
            } else {
                this.f102391k = y(iF == 8 ? '\'' : S.f144673b);
            }
            try {
                int i9 = Integer.parseInt(this.f102391k);
                this.f102388h = 0;
                int[] iArr2 = this.f102395o;
                int i10 = this.f102393m - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return i9;
            } catch (NumberFormatException unused) {
            }
        }
        this.f102388h = 11;
        double d7 = Double.parseDouble(this.f102391k);
        int i11 = (int) d7;
        if (i11 != d7) {
            throw new NumberFormatException("Expected an int but was " + this.f102391k + q());
        }
        this.f102391k = null;
        this.f102388h = 0;
        int[] iArr3 = this.f102395o;
        int i12 = this.f102393m - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return i11;
    }

    public String toString() {
        return getClass().getSimpleName() + q();
    }

    public long u() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            this.f102388h = 0;
            int[] iArr = this.f102395o;
            int i7 = this.f102393m - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f102389i;
        }
        if (iF == 16) {
            this.f102391k = new String(this.f102383c, this.f102384d, this.f102390j);
            this.f102384d += this.f102390j;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                throw new IllegalStateException("Expected a long but was " + F() + q());
            }
            if (iF == 10) {
                this.f102391k = E();
            } else {
                this.f102391k = y(iF == 8 ? '\'' : S.f144673b);
            }
            try {
                long j7 = Long.parseLong(this.f102391k);
                this.f102388h = 0;
                int[] iArr2 = this.f102395o;
                int i8 = this.f102393m - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return j7;
            } catch (NumberFormatException unused) {
            }
        }
        this.f102388h = 11;
        double d7 = Double.parseDouble(this.f102391k);
        long j8 = (long) d7;
        if (j8 != d7) {
            throw new NumberFormatException("Expected a long but was " + this.f102391k + q());
        }
        this.f102391k = null;
        this.f102388h = 0;
        int[] iArr3 = this.f102395o;
        int i9 = this.f102393m - 1;
        iArr3[i9] = iArr3[i9] + 1;
        return j8;
    }

    public String v() throws IOException {
        String strY;
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 14) {
            strY = E();
        } else if (iF == 12) {
            strY = y('\'');
        } else {
            if (iF != 13) {
                throw new IllegalStateException("Expected a name but was " + F() + q());
            }
            strY = y(S.f144673b);
        }
        this.f102388h = 0;
        this.f102394n[this.f102393m - 1] = strY;
        return strY;
    }

    public void x() throws IOException {
        int iF = this.f102388h;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 7) {
            this.f102388h = 0;
            int[] iArr = this.f102395o;
            int i7 = this.f102393m - 1;
            iArr[i7] = iArr[i7] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + F() + q());
    }
}
