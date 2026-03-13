package org.apache.commons.lang3.text;

import java.io.Reader;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.u;

/* JADX INFO: loaded from: classes6.dex */
public class e implements CharSequence, Appendable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f151139e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f151140f = 7628716375283629643L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected char[] f151141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f151142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f151143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f151144d;

    class b extends i {
        b() {
        }

        @Override // org.apache.commons.lang3.text.i
        protected List<String> V(char[] cArr, int i7, int i8) {
            if (cArr != null) {
                return super.V(cArr, i7, i8);
            }
            e eVar = e.this;
            return super.V(eVar.f151141a, 0, eVar.m1());
        }

        @Override // org.apache.commons.lang3.text.i
        public String j() {
            String strJ = super.j();
            return strJ == null ? e.this.toString() : strJ;
        }
    }

    class c extends Writer {
        c() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i7) {
            e.this.append((char) i7);
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            e.this.p(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i7, int i8) {
            e.this.q(cArr, i7, i8);
        }

        @Override // java.io.Writer
        public void write(String str) {
            e.this.i(str);
        }

        @Override // java.io.Writer
        public void write(String str, int i7, int i8) {
            e.this.j(str, i7, i8);
        }
    }

    public e() {
        this(32);
    }

    private e e1(g gVar, String str, int i7, int i8, int i9) {
        if (gVar != null && this.f151142b != 0) {
            int length = str == null ? 0 : str.length();
            char[] cArr = this.f151141a;
            int i10 = i7;
            while (i10 < i8 && i9 != 0) {
                int iG = gVar.g(cArr, i10, i7, i8);
                if (iG > 0) {
                    f1(i10, i10 + iG, iG, str, length);
                    i8 = (i8 - iG) + length;
                    i10 = (i10 + length) - 1;
                    if (i9 > 0) {
                        i9--;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    private void f1(int i7, int i8, int i9, String str, int i10) {
        int i11 = (this.f151142b - i9) + i10;
        if (i10 != i9) {
            r0(i11);
            char[] cArr = this.f151141a;
            System.arraycopy(cArr, i8, cArr, i7 + i10, this.f151142b - i8);
            this.f151142b = i11;
        }
        if (i10 > 0) {
            str.getChars(0, i10, this.f151141a, i7);
        }
    }

    private void p0(int i7, int i8, int i9) {
        char[] cArr = this.f151141a;
        System.arraycopy(cArr, i8, cArr, i7, this.f151142b - i8);
        this.f151142b -= i9;
    }

    public e A(int i7, char c7) {
        if (i7 >= 0) {
            r0(this.f151142b + i7);
            for (int i8 = 0; i8 < i7; i8++) {
                char[] cArr = this.f151141a;
                int i9 = this.f151142b;
                this.f151142b = i9 + 1;
                cArr[i9] = c7;
            }
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        r10 = r10 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int A0(java.lang.String r9, int r10) {
        /*
            r8 = this;
            r0 = 0
            if (r10 >= 0) goto L4
            r10 = 0
        L4:
            r1 = -1
            if (r9 == 0) goto L3e
            int r2 = r8.f151142b
            if (r10 < r2) goto Lc
            goto L3e
        Lc:
            int r2 = r9.length()
            r3 = 1
            if (r2 != r3) goto L1c
            char r9 = r9.charAt(r0)
            int r9 = r8.y0(r9, r10)
            return r9
        L1c:
            if (r2 != 0) goto L1f
            return r10
        L1f:
            int r4 = r8.f151142b
            if (r2 <= r4) goto L24
            return r1
        L24:
            char[] r5 = r8.f151141a
            int r4 = r4 - r2
            int r4 = r4 + r3
        L28:
            if (r10 >= r4) goto L3e
            r3 = 0
        L2b:
            if (r3 >= r2) goto L3d
            char r6 = r9.charAt(r3)
            int r7 = r10 + r3
            char r7 = r5[r7]
            if (r6 == r7) goto L3a
            int r10 = r10 + 1
            goto L28
        L3a:
            int r3 = r3 + 1
            goto L2b
        L3d:
            return r10
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.e.A0(java.lang.String, int):int");
    }

    public e B(char c7) {
        if (m1() > 0) {
            append(c7);
        }
        return this;
    }

    public int B0(g gVar) {
        return C0(gVar, 0);
    }

    public e C(char c7, char c8) {
        if (m1() > 0) {
            append(c7);
        } else {
            append(c8);
        }
        return this;
    }

    public int C0(g gVar, int i7) {
        int i8;
        if (i7 < 0) {
            i7 = 0;
        }
        if (gVar != null && i7 < (i8 = this.f151142b)) {
            char[] cArr = this.f151141a;
            for (int i9 = i7; i9 < i8; i9++) {
                if (gVar.g(cArr, i9, i7, i8) > 0) {
                    return i9;
                }
            }
        }
        return -1;
    }

    public e D(char c7, int i7) {
        if (i7 > 0) {
            append(c7);
        }
        return this;
    }

    public e D0(int i7, char c7) {
        u1(i7);
        r0(this.f151142b + 1);
        char[] cArr = this.f151141a;
        System.arraycopy(cArr, i7, cArr, i7 + 1, this.f151142b - i7);
        this.f151141a[i7] = c7;
        this.f151142b++;
        return this;
    }

    public e E(String str) {
        return G(str, null);
    }

    public e E0(int i7, double d7) {
        return J0(i7, String.valueOf(d7));
    }

    public e F(String str, int i7) {
        if (str != null && i7 > 0) {
            i(str);
        }
        return this;
    }

    public e F0(int i7, float f7) {
        return J0(i7, String.valueOf(f7));
    }

    public e G(String str, String str2) {
        if (isEmpty()) {
            str = str2;
        }
        if (str != null) {
            i(str);
        }
        return this;
    }

    public e G0(int i7, int i8) {
        return J0(i7, String.valueOf(i8));
    }

    public e H(Iterable<?> iterable, String str) {
        if (iterable != null) {
            if (str == null) {
                str = "";
            }
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                h(it.next());
                if (it.hasNext()) {
                    i(str);
                }
            }
        }
        return this;
    }

    public e H0(int i7, long j7) {
        return J0(i7, String.valueOf(j7));
    }

    public e I(Iterator<?> it, String str) {
        if (it != null) {
            if (str == null) {
                str = "";
            }
            while (it.hasNext()) {
                h(it.next());
                if (it.hasNext()) {
                    i(str);
                }
            }
        }
        return this;
    }

    public e I0(int i7, Object obj) {
        return obj == null ? J0(i7, this.f151144d) : J0(i7, obj.toString());
    }

    public e J(Object[] objArr, String str) {
        if (objArr != null && objArr.length > 0) {
            if (str == null) {
                str = "";
            }
            h(objArr[0]);
            for (int i7 = 1; i7 < objArr.length; i7++) {
                i(str);
                h(objArr[i7]);
            }
        }
        return this;
    }

    public e J0(int i7, String str) {
        u1(i7);
        if (str == null) {
            str = this.f151144d;
        }
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int i8 = this.f151142b + length;
            r0(i8);
            char[] cArr = this.f151141a;
            System.arraycopy(cArr, i7, cArr, i7 + length, this.f151142b - i7);
            this.f151142b = i8;
            str.getChars(0, length, this.f151141a, i7);
        }
        return this;
    }

    public e K(char c7) {
        return append(c7).y();
    }

    public e K0(int i7, boolean z7) {
        u1(i7);
        if (z7) {
            r0(this.f151142b + 4);
            char[] cArr = this.f151141a;
            System.arraycopy(cArr, i7, cArr, i7 + 4, this.f151142b - i7);
            char[] cArr2 = this.f151141a;
            cArr2[i7] = 't';
            cArr2[i7 + 1] = 'r';
            cArr2[i7 + 2] = 'u';
            cArr2[i7 + 3] = 'e';
            this.f151142b += 4;
        } else {
            r0(this.f151142b + 5);
            char[] cArr3 = this.f151141a;
            System.arraycopy(cArr3, i7, cArr3, i7 + 5, this.f151142b - i7);
            char[] cArr4 = this.f151141a;
            cArr4[i7] = 'f';
            cArr4[i7 + 1] = 'a';
            cArr4[i7 + 2] = 'l';
            cArr4[i7 + 3] = 's';
            cArr4[i7 + 4] = 'e';
            this.f151142b += 5;
        }
        return this;
    }

    public e L(double d7) {
        return b(d7).y();
    }

    public e L0(int i7, char[] cArr) {
        u1(i7);
        if (cArr == null) {
            return J0(i7, this.f151144d);
        }
        int length = cArr.length;
        if (length > 0) {
            r0(this.f151142b + length);
            char[] cArr2 = this.f151141a;
            System.arraycopy(cArr2, i7, cArr2, i7 + length, this.f151142b - i7);
            System.arraycopy(cArr, 0, this.f151141a, i7, length);
            this.f151142b += length;
        }
        return this;
    }

    public e M(float f7) {
        return c(f7).y();
    }

    public e M0(int i7, char[] cArr, int i8, int i9) {
        u1(i7);
        if (cArr == null) {
            return J0(i7, this.f151144d);
        }
        if (i8 < 0 || i8 > cArr.length) {
            throw new StringIndexOutOfBoundsException("Invalid offset: " + i8);
        }
        if (i9 < 0 || i8 + i9 > cArr.length) {
            throw new StringIndexOutOfBoundsException("Invalid length: " + i9);
        }
        if (i9 > 0) {
            r0(this.f151142b + i9);
            char[] cArr2 = this.f151141a;
            System.arraycopy(cArr2, i7, cArr2, i7 + i9, this.f151142b - i7);
            System.arraycopy(cArr, i8, this.f151141a, i7, i9);
            this.f151142b += i9;
        }
        return this;
    }

    public e N(int i7) {
        return d(i7).y();
    }

    public int N0(char c7) {
        return O0(c7, this.f151142b - 1);
    }

    public e O(long j7) {
        return e(j7).y();
    }

    public int O0(char c7, int i7) {
        int i8 = this.f151142b;
        if (i7 >= i8) {
            i7 = i8 - 1;
        }
        if (i7 < 0) {
            return -1;
        }
        while (i7 >= 0) {
            if (this.f151141a[i7] == c7) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public e P(Object obj) {
        return h(obj).y();
    }

    public int P0(String str) {
        return Q0(str, this.f151142b - 1);
    }

    public e Q(String str) {
        return i(str).y();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0036, code lost:
    
        r9 = r9 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int Q0(java.lang.String r8, int r9) {
        /*
            r7 = this;
            int r0 = r7.f151142b
            r1 = 1
            if (r9 < r0) goto L7
            int r9 = r0 + (-1)
        L7:
            r0 = -1
            if (r8 == 0) goto L40
            if (r9 >= 0) goto Ld
            goto L40
        Ld:
            int r2 = r8.length()
            if (r2 <= 0) goto L3d
            int r3 = r7.f151142b
            if (r2 > r3) goto L3d
            r3 = 0
            if (r2 != r1) goto L23
            char r8 = r8.charAt(r3)
            int r8 = r7.O0(r8, r9)
            return r8
        L23:
            int r9 = r9 - r2
            int r9 = r9 + r1
        L25:
            if (r9 < 0) goto L40
            r1 = 0
        L28:
            if (r1 >= r2) goto L3c
            char r4 = r8.charAt(r1)
            char[] r5 = r7.f151141a
            int r6 = r9 + r1
            char r5 = r5[r6]
            if (r4 == r5) goto L39
            int r9 = r9 + (-1)
            goto L25
        L39:
            int r1 = r1 + 1
            goto L28
        L3c:
            return r9
        L3d:
            if (r2 != 0) goto L40
            return r9
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.e.Q0(java.lang.String, int):int");
    }

    public e R(String str, int i7, int i8) {
        return j(str, i7, i8).y();
    }

    public int R0(g gVar) {
        return S0(gVar, this.f151142b);
    }

    public e S(StringBuffer stringBuffer) {
        return k(stringBuffer).y();
    }

    public int S0(g gVar, int i7) {
        int i8 = this.f151142b;
        if (i7 >= i8) {
            i7 = i8 - 1;
        }
        if (gVar != null && i7 >= 0) {
            char[] cArr = this.f151141a;
            int i9 = i7 + 1;
            while (i7 >= 0) {
                if (gVar.g(cArr, i7, 0, i9) > 0) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public e T(StringBuffer stringBuffer, int i7, int i8) {
        return l(stringBuffer, i7, i8).y();
    }

    public String T0(int i7) {
        if (i7 <= 0) {
            return "";
        }
        int i8 = this.f151142b;
        return i7 >= i8 ? new String(this.f151141a, 0, i8) : new String(this.f151141a, 0, i7);
    }

    public e U(e eVar) {
        return m(eVar).y();
    }

    public String U0(int i7, int i8) {
        int i9;
        if (i7 < 0) {
            i7 = 0;
        }
        return (i8 <= 0 || i7 >= (i9 = this.f151142b)) ? "" : i9 <= i7 + i8 ? new String(this.f151141a, i7, i9 - i7) : new String(this.f151141a, i7, i8);
    }

    public e V(e eVar, int i7, int i8) {
        return n(eVar, i7, i8).y();
    }

    public e V0() {
        if (this.f151141a.length > length()) {
            char[] cArr = this.f151141a;
            char[] cArr2 = new char[length()];
            this.f151141a = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.f151142b);
        }
        return this;
    }

    public e W(boolean z7) {
        return o(z7).y();
    }

    public e W0(int i7, int i8, String str) {
        int iV1 = v1(i7, i8);
        f1(i7, iV1, iV1 - i7, str, str == null ? 0 : str.length());
        return this;
    }

    public e X(char[] cArr) {
        return p(cArr).y();
    }

    public e X0(g gVar, String str, int i7, int i8, int i9) {
        return e1(gVar, str, i7, v1(i7, i8), i9);
    }

    public e Y(char[] cArr, int i7, int i8) {
        return q(cArr, i7, i8).y();
    }

    public e Y0(char c7, char c8) {
        if (c7 != c8) {
            for (int i7 = 0; i7 < this.f151142b; i7++) {
                char[] cArr = this.f151141a;
                if (cArr[i7] == c7) {
                    cArr[i7] = c8;
                }
            }
        }
        return this;
    }

    public Reader Z() {
        return new a();
    }

    public e Z0(String str, String str2) {
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int length2 = str2 == null ? 0 : str2.length();
            int iA0 = A0(str, 0);
            while (iA0 >= 0) {
                f1(iA0, iA0 + length, length, str2, length2);
                iA0 = A0(str, iA0 + length2);
            }
        }
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e append(char c7) {
        r0(length() + 1);
        char[] cArr = this.f151141a;
        int i7 = this.f151142b;
        this.f151142b = i7 + 1;
        cArr[i7] = c7;
        return this;
    }

    public i a0() {
        return new b();
    }

    public e a1(g gVar, String str) {
        return X0(gVar, str, 0, this.f151142b, -1);
    }

    public e b(double d7) {
        return i(String.valueOf(d7));
    }

    public Writer b0() {
        return new c();
    }

    public e b1(char c7, char c8) {
        if (c7 != c8) {
            int i7 = 0;
            while (true) {
                if (i7 >= this.f151142b) {
                    break;
                }
                char[] cArr = this.f151141a;
                if (cArr[i7] == c7) {
                    cArr[i7] = c8;
                    break;
                }
                i7++;
            }
        }
        return this;
    }

    public e c(float f7) {
        return i(String.valueOf(f7));
    }

    public int c0() {
        return this.f151141a.length;
    }

    public e c1(String str, String str2) {
        int iA0;
        int length = str == null ? 0 : str.length();
        if (length > 0 && (iA0 = A0(str, 0)) >= 0) {
            f1(iA0, iA0 + length, length, str2, str2 == null ? 0 : str2.length());
        }
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i7) {
        if (i7 < 0 || i7 >= length()) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        return this.f151141a[i7];
    }

    public e d(int i7) {
        return i(String.valueOf(i7));
    }

    public e d0() {
        this.f151142b = 0;
        return this;
    }

    public e d1(g gVar, String str) {
        return X0(gVar, str, 0, this.f151142b, 1);
    }

    public e e(long j7) {
        return i(String.valueOf(j7));
    }

    public boolean e0(char c7) {
        char[] cArr = this.f151141a;
        for (int i7 = 0; i7 < this.f151142b; i7++) {
            if (cArr[i7] == c7) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return s0((e) obj);
        }
        return false;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e append(CharSequence charSequence) {
        return charSequence == null ? z() : i(charSequence.toString());
    }

    public boolean f0(String str) {
        return A0(str, 0) >= 0;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e append(CharSequence charSequence, int i7, int i8) {
        return charSequence == null ? z() : j(charSequence.toString(), i7, i8);
    }

    public boolean g0(g gVar) {
        return C0(gVar, 0) >= 0;
    }

    public e g1() {
        int i7 = this.f151142b;
        if (i7 == 0) {
            return this;
        }
        int i8 = i7 / 2;
        char[] cArr = this.f151141a;
        int i9 = i7 - 1;
        int i10 = 0;
        while (i10 < i8) {
            char c7 = cArr[i10];
            cArr[i10] = cArr[i9];
            cArr[i9] = c7;
            i10++;
            i9--;
        }
        return this;
    }

    public void getChars(int i7, int i8, char[] cArr, int i9) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        if (i8 < 0 || i8 > length()) {
            throw new StringIndexOutOfBoundsException(i8);
        }
        if (i7 > i8) {
            throw new StringIndexOutOfBoundsException("end < start");
        }
        System.arraycopy(this.f151141a, i7, cArr, i9, i8 - i7);
    }

    public e h(Object obj) {
        return obj == null ? z() : i(obj.toString());
    }

    public e h0(int i7, int i8) {
        int iV1 = v1(i7, i8);
        int i9 = iV1 - i7;
        if (i9 > 0) {
            p0(i7, iV1, i9);
        }
        return this;
    }

    public String h1(int i7) {
        if (i7 <= 0) {
            return "";
        }
        int i8 = this.f151142b;
        return i7 >= i8 ? new String(this.f151141a, 0, i8) : new String(this.f151141a, i8 - i7, i7);
    }

    public int hashCode() {
        char[] cArr = this.f151141a;
        int i7 = 0;
        for (int i8 = this.f151142b - 1; i8 >= 0; i8--) {
            i7 = (i7 * 31) + cArr[i8];
        }
        return i7;
    }

    public e i(String str) {
        if (str == null) {
            return z();
        }
        int length = str.length();
        if (length > 0) {
            int length2 = length();
            r0(length2 + length);
            str.getChars(0, length, this.f151141a, length2);
            this.f151142b += length;
        }
        return this;
    }

    public e i0(char c7) {
        int i7 = 0;
        while (i7 < this.f151142b) {
            if (this.f151141a[i7] == c7) {
                int i8 = i7;
                do {
                    i8++;
                    if (i8 >= this.f151142b) {
                        break;
                    }
                } while (this.f151141a[i8] == c7);
                int i9 = i8 - i7;
                p0(i7, i8, i9);
                i7 = i8 - i9;
            }
            i7++;
        }
        return this;
    }

    public e i1(int i7, char c7) {
        if (i7 < 0 || i7 >= length()) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        this.f151141a[i7] = c7;
        return this;
    }

    public boolean isEmpty() {
        return this.f151142b == 0;
    }

    public e j(String str, int i7, int i8) {
        int i9;
        if (str == null) {
            return z();
        }
        if (i7 < 0 || i7 > str.length()) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
        }
        if (i8 < 0 || (i9 = i7 + i8) > str.length()) {
            throw new StringIndexOutOfBoundsException("length must be valid");
        }
        if (i8 > 0) {
            int length = length();
            r0(length + i8);
            str.getChars(i7, i9, this.f151141a, length);
            this.f151142b += i8;
        }
        return this;
    }

    public e j0(String str) {
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int iA0 = A0(str, 0);
            while (iA0 >= 0) {
                p0(iA0, iA0 + length, length);
                iA0 = A0(str, iA0);
            }
        }
        return this;
    }

    public e j1(int i7) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        int i8 = this.f151142b;
        if (i7 < i8) {
            this.f151142b = i7;
        } else if (i7 > i8) {
            r0(i7);
            this.f151142b = i7;
            for (int i9 = this.f151142b; i9 < i7; i9++) {
                this.f151141a[i9] = 0;
            }
        }
        return this;
    }

    public e k(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return z();
        }
        int length = stringBuffer.length();
        if (length > 0) {
            int length2 = length();
            r0(length2 + length);
            stringBuffer.getChars(0, length, this.f151141a, length2);
            this.f151142b += length;
        }
        return this;
    }

    public e k0(g gVar) {
        return X0(gVar, null, 0, this.f151142b, -1);
    }

    public e k1(String str) {
        this.f151143c = str;
        return this;
    }

    public e l(StringBuffer stringBuffer, int i7, int i8) {
        int i9;
        if (stringBuffer == null) {
            return z();
        }
        if (i7 < 0 || i7 > stringBuffer.length()) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
        }
        if (i8 < 0 || (i9 = i7 + i8) > stringBuffer.length()) {
            throw new StringIndexOutOfBoundsException("length must be valid");
        }
        if (i8 > 0) {
            int length = length();
            r0(length + i8);
            stringBuffer.getChars(i7, i9, this.f151141a, length);
            this.f151142b += i8;
        }
        return this;
    }

    public e l0(int i7) {
        if (i7 < 0 || i7 >= this.f151142b) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        p0(i7, i7 + 1, 1);
        return this;
    }

    public e l1(String str) {
        if (str != null && str.length() == 0) {
            str = null;
        }
        this.f151144d = str;
        return this;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f151142b;
    }

    public e m(e eVar) {
        if (eVar == null) {
            return z();
        }
        int length = eVar.length();
        if (length > 0) {
            int length2 = length();
            r0(length2 + length);
            System.arraycopy(eVar.f151141a, 0, this.f151141a, length2, length);
            this.f151142b += length;
        }
        return this;
    }

    public e m0(char c7) {
        int i7 = 0;
        while (true) {
            if (i7 >= this.f151142b) {
                break;
            }
            if (this.f151141a[i7] == c7) {
                p0(i7, i7 + 1, 1);
                break;
            }
            i7++;
        }
        return this;
    }

    public int m1() {
        return this.f151142b;
    }

    public e n(e eVar, int i7, int i8) {
        int i9;
        if (eVar == null) {
            return z();
        }
        if (i7 < 0 || i7 > eVar.length()) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
        }
        if (i8 < 0 || (i9 = i7 + i8) > eVar.length()) {
            throw new StringIndexOutOfBoundsException("length must be valid");
        }
        if (i8 > 0) {
            int length = length();
            r0(length + i8);
            eVar.getChars(i7, i9, this.f151141a, length);
            this.f151142b += i8;
        }
        return this;
    }

    public e n0(String str) {
        int iA0;
        int length = str == null ? 0 : str.length();
        if (length > 0 && (iA0 = A0(str, 0)) >= 0) {
            p0(iA0, iA0 + length, length);
        }
        return this;
    }

    public boolean n1(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        if (length > this.f151142b) {
            return false;
        }
        for (int i7 = 0; i7 < length; i7++) {
            if (this.f151141a[i7] != str.charAt(i7)) {
                return false;
            }
        }
        return true;
    }

    public e o(boolean z7) {
        if (z7) {
            r0(this.f151142b + 4);
            char[] cArr = this.f151141a;
            int i7 = this.f151142b;
            cArr[i7] = 't';
            cArr[i7 + 1] = 'r';
            cArr[i7 + 2] = 'u';
            this.f151142b = i7 + 4;
            cArr[i7 + 3] = 'e';
        } else {
            r0(this.f151142b + 5);
            char[] cArr2 = this.f151141a;
            int i8 = this.f151142b;
            cArr2[i8] = 'f';
            cArr2[i8 + 1] = 'a';
            cArr2[i8 + 2] = 'l';
            cArr2[i8 + 3] = 's';
            this.f151142b = i8 + 5;
            cArr2[i8 + 4] = 'e';
        }
        return this;
    }

    public e o0(g gVar) {
        return X0(gVar, null, 0, this.f151142b, 1);
    }

    public String o1(int i7) {
        return p1(i7, this.f151142b);
    }

    public e p(char[] cArr) {
        if (cArr == null) {
            return z();
        }
        int length = cArr.length;
        if (length > 0) {
            int length2 = length();
            r0(length2 + length);
            System.arraycopy(cArr, 0, this.f151141a, length2, length);
            this.f151142b += length;
        }
        return this;
    }

    public String p1(int i7, int i8) {
        return new String(this.f151141a, i7, v1(i7, i8) - i7);
    }

    public e q(char[] cArr, int i7, int i8) {
        if (cArr == null) {
            return z();
        }
        if (i7 < 0 || i7 > cArr.length) {
            throw new StringIndexOutOfBoundsException("Invalid startIndex: " + i8);
        }
        if (i8 < 0 || i7 + i8 > cArr.length) {
            throw new StringIndexOutOfBoundsException("Invalid length: " + i8);
        }
        if (i8 > 0) {
            int length = length();
            r0(length + i8);
            System.arraycopy(cArr, i7, this.f151141a, length, i8);
            this.f151142b += i8;
        }
        return this;
    }

    public boolean q0(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        int i7 = this.f151142b;
        if (length > i7) {
            return false;
        }
        int i8 = i7 - length;
        int i9 = 0;
        while (i9 < length) {
            if (this.f151141a[i8] != str.charAt(i9)) {
                return false;
            }
            i9++;
            i8++;
        }
        return true;
    }

    public char[] q1() {
        int i7 = this.f151142b;
        if (i7 == 0) {
            return org.apache.commons.lang3.b.f150914r;
        }
        char[] cArr = new char[i7];
        System.arraycopy(this.f151141a, 0, cArr, 0, i7);
        return cArr;
    }

    public e r(Iterable<?> iterable) {
        if (iterable != null) {
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                h(it.next());
            }
        }
        return this;
    }

    public e r0(int i7) {
        char[] cArr = this.f151141a;
        if (i7 > cArr.length) {
            char[] cArr2 = new char[i7 * 2];
            this.f151141a = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.f151142b);
        }
        return this;
    }

    public char[] r1(int i7, int i8) {
        int iV1 = v1(i7, i8) - i7;
        if (iV1 == 0) {
            return org.apache.commons.lang3.b.f150914r;
        }
        char[] cArr = new char[iV1];
        System.arraycopy(this.f151141a, i7, cArr, 0, iV1);
        return cArr;
    }

    public e s(Iterator<?> it) {
        if (it != null) {
            while (it.hasNext()) {
                h(it.next());
            }
        }
        return this;
    }

    public boolean s0(e eVar) {
        if (this == eVar) {
            return true;
        }
        int i7 = this.f151142b;
        if (i7 != eVar.f151142b) {
            return false;
        }
        char[] cArr = this.f151141a;
        char[] cArr2 = eVar.f151141a;
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            if (cArr[i8] != cArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public StringBuffer s1() {
        StringBuffer stringBuffer = new StringBuffer(this.f151142b);
        stringBuffer.append(this.f151141a, 0, this.f151142b);
        return stringBuffer;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i7, int i8) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        if (i8 > this.f151142b) {
            throw new StringIndexOutOfBoundsException(i8);
        }
        if (i7 <= i8) {
            return p1(i7, i8);
        }
        throw new StringIndexOutOfBoundsException(i8 - i7);
    }

    public e t(Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                h(obj);
            }
        }
        return this;
    }

    public boolean t0(e eVar) {
        if (this == eVar) {
            return true;
        }
        int i7 = this.f151142b;
        if (i7 != eVar.f151142b) {
            return false;
        }
        char[] cArr = this.f151141a;
        char[] cArr2 = eVar.f151141a;
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            char c7 = cArr[i8];
            char c8 = cArr2[i8];
            if (c7 != c8 && Character.toUpperCase(c7) != Character.toUpperCase(c8)) {
                return false;
            }
        }
        return true;
    }

    public e t1() {
        int i7 = this.f151142b;
        if (i7 == 0) {
            return this;
        }
        char[] cArr = this.f151141a;
        int i8 = 0;
        while (i8 < i7 && cArr[i8] <= ' ') {
            i8++;
        }
        while (i8 < i7 && cArr[i7 - 1] <= ' ') {
            i7--;
        }
        int i9 = this.f151142b;
        if (i7 < i9) {
            h0(i7, i9);
        }
        if (i8 > 0) {
            h0(0, i8);
        }
        return this;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.f151141a, 0, this.f151142b);
    }

    public e u(int i7, int i8, char c7) {
        return v(String.valueOf(i7), i8, c7);
    }

    public char[] u0(char[] cArr) {
        int length = length();
        if (cArr == null || cArr.length < length) {
            cArr = new char[length];
        }
        System.arraycopy(this.f151141a, 0, cArr, 0, length);
        return cArr;
    }

    protected void u1(int i7) {
        if (i7 < 0 || i7 > this.f151142b) {
            throw new StringIndexOutOfBoundsException(i7);
        }
    }

    public e v(Object obj, int i7, char c7) {
        if (i7 > 0) {
            r0(this.f151142b + i7);
            String strW0 = obj == null ? w0() : obj.toString();
            if (strW0 == null) {
                strW0 = "";
            }
            int length = strW0.length();
            if (length >= i7) {
                strW0.getChars(length - i7, length, this.f151141a, this.f151142b);
            } else {
                int i8 = i7 - length;
                for (int i9 = 0; i9 < i8; i9++) {
                    this.f151141a[this.f151142b + i9] = c7;
                }
                strW0.getChars(0, length, this.f151141a, this.f151142b + i8);
            }
            this.f151142b += i7;
        }
        return this;
    }

    public String v0() {
        return this.f151143c;
    }

    protected int v1(int i7, int i8) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        int i9 = this.f151142b;
        if (i8 > i9) {
            i8 = i9;
        }
        if (i7 <= i8) {
            return i8;
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    public e w(int i7, int i8, char c7) {
        return x(String.valueOf(i7), i8, c7);
    }

    public String w0() {
        return this.f151144d;
    }

    public e x(Object obj, int i7, char c7) {
        if (i7 > 0) {
            r0(this.f151142b + i7);
            String strW0 = obj == null ? w0() : obj.toString();
            if (strW0 == null) {
                strW0 = "";
            }
            int length = strW0.length();
            if (length >= i7) {
                strW0.getChars(0, i7, this.f151141a, this.f151142b);
            } else {
                int i8 = i7 - length;
                strW0.getChars(0, length, this.f151141a, this.f151142b);
                for (int i9 = 0; i9 < i8; i9++) {
                    this.f151141a[this.f151142b + length + i9] = c7;
                }
            }
            this.f151142b += i7;
        }
        return this;
    }

    public int x0(char c7) {
        return y0(c7, 0);
    }

    public e y() {
        String str = this.f151143c;
        if (str != null) {
            return i(str);
        }
        i(u.f151283L);
        return this;
    }

    public int y0(char c7, int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 >= this.f151142b) {
            return -1;
        }
        char[] cArr = this.f151141a;
        while (i7 < this.f151142b) {
            if (cArr[i7] == c7) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public e z() {
        String str = this.f151144d;
        return str == null ? this : i(str);
    }

    public int z0(String str) {
        return A0(str, 0);
    }

    class a extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f151145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f151146b;

        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Reader
        public void mark(int i7) {
            this.f151146b = this.f151145a;
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.Reader
        public int read() {
            if (!ready()) {
                return -1;
            }
            e eVar = e.this;
            int i7 = this.f151145a;
            this.f151145a = i7 + 1;
            return eVar.charAt(i7);
        }

        @Override // java.io.Reader
        public boolean ready() {
            return this.f151145a < e.this.m1();
        }

        @Override // java.io.Reader
        public void reset() {
            this.f151145a = this.f151146b;
        }

        @Override // java.io.Reader
        public long skip(long j7) {
            if (((long) this.f151145a) + j7 > e.this.m1()) {
                j7 = e.this.m1() - this.f151145a;
            }
            if (j7 < 0) {
                return 0L;
            }
            this.f151145a = (int) (((long) this.f151145a) + j7);
            return j7;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i7, int i8) {
            int i9;
            if (i7 < 0 || i8 < 0 || i7 > cArr.length || (i9 = i7 + i8) > cArr.length || i9 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i8 == 0) {
                return 0;
            }
            if (this.f151145a >= e.this.m1()) {
                return -1;
            }
            if (this.f151145a + i8 > e.this.m1()) {
                i8 = e.this.m1() - this.f151145a;
            }
            e eVar = e.this;
            int i10 = this.f151145a;
            eVar.getChars(i10, i10 + i8, cArr, i7);
            this.f151145a += i8;
            return i8;
        }
    }

    public e(int i7) {
        this.f151141a = new char[i7 <= 0 ? 32 : i7];
    }

    public e(String str) {
        if (str == null) {
            this.f151141a = new char[32];
        } else {
            this.f151141a = new char[str.length() + 32];
            i(str);
        }
    }
}
