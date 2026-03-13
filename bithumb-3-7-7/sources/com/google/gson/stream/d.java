package com.google.gson.stream;

import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f102415j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f102416k = new String[128];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f102417l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f102418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f102419b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f102420c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f102421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f102422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f102423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f102424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f102425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f102426i;

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            f102416k[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = f102416k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f102417l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public d(Writer writer) {
        u(6);
        this.f102422e = ":";
        this.f102426i = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f102418a = writer;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void E(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f102424g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.google.gson.stream.d.f102417l
            goto L9
        L7:
            java.lang.String[] r0 = com.google.gson.stream.d.f102416k
        L9:
            java.io.Writer r1 = r8.f102418a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f102418a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f102418a
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f102418a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f102418a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.d.E(java.lang.String):void");
    }

    private void L() throws IOException {
        if (this.f102425h != null) {
            a();
            E(this.f102425h);
            this.f102425h = null;
        }
    }

    private void a() throws IOException {
        int iT = t();
        if (iT == 5) {
            this.f102418a.write(44);
        } else if (iT != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        q();
        v(4);
    }

    private void b() throws IOException {
        int iT = t();
        if (iT == 1) {
            v(2);
            q();
            return;
        }
        if (iT == 2) {
            this.f102418a.append(',');
            q();
        } else {
            if (iT == 4) {
                this.f102418a.append((CharSequence) this.f102422e);
                v(5);
                return;
            }
            if (iT != 6) {
                if (iT != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f102423f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            v(7);
        }
    }

    private d f(int i7, int i8, char c7) throws IOException {
        int iT = t();
        if (iT != i8 && iT != i7) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f102425h != null) {
            throw new IllegalStateException("Dangling name: " + this.f102425h);
        }
        this.f102420c--;
        if (iT == i8) {
            q();
        }
        this.f102418a.write(c7);
        return this;
    }

    private static boolean m(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void q() throws IOException {
        if (this.f102421d == null) {
            return;
        }
        this.f102418a.write(10);
        int i7 = this.f102420c;
        for (int i8 = 1; i8 < i7; i8++) {
            this.f102418a.write(this.f102421d);
        }
    }

    private d s(int i7, char c7) throws IOException {
        b();
        u(i7);
        this.f102418a.write(c7);
        return this;
    }

    private int t() {
        int i7 = this.f102420c;
        if (i7 != 0) {
            return this.f102419b[i7 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void u(int i7) {
        int i8 = this.f102420c;
        int[] iArr = this.f102419b;
        if (i8 == iArr.length) {
            this.f102419b = Arrays.copyOf(iArr, i8 * 2);
        }
        int[] iArr2 = this.f102419b;
        int i9 = this.f102420c;
        this.f102420c = i9 + 1;
        iArr2[i9] = i7;
    }

    private void v(int i7) {
        this.f102419b[this.f102420c - 1] = i7;
    }

    public final void D(boolean z7) {
        this.f102426i = z7;
    }

    public d F(double d7) throws IOException {
        L();
        if (this.f102423f || !(Double.isNaN(d7) || Double.isInfinite(d7))) {
            b();
            this.f102418a.append((CharSequence) Double.toString(d7));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d7);
    }

    public d G(long j7) throws IOException {
        L();
        b();
        this.f102418a.write(Long.toString(j7));
        return this;
    }

    public d H(Boolean bool) throws IOException {
        if (bool == null) {
            return r();
        }
        L();
        b();
        this.f102418a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public d I(Number number) throws IOException {
        if (number == null) {
            return r();
        }
        L();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!m(cls) && !f102415j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f102423f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        b();
        this.f102418a.append((CharSequence) string);
        return this;
    }

    public d J(String str) throws IOException {
        if (str == null) {
            return r();
        }
        L();
        b();
        E(str);
        return this;
    }

    public d K(boolean z7) throws IOException {
        L();
        b();
        this.f102418a.write(z7 ? "true" : "false");
        return this;
    }

    public d c() throws IOException {
        L();
        return s(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f102418a.close();
        int i7 = this.f102420c;
        if (i7 > 1 || (i7 == 1 && this.f102419b[i7 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f102420c = 0;
    }

    public d d() throws IOException {
        L();
        return s(3, '{');
    }

    public void flush() throws IOException {
        if (this.f102420c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f102418a.flush();
    }

    public d g() throws IOException {
        return f(1, 2, ']');
    }

    public d i() throws IOException {
        return f(3, 5, '}');
    }

    public final boolean j() {
        return this.f102426i;
    }

    public final boolean k() {
        return this.f102424g;
    }

    public boolean l() {
        return this.f102423f;
    }

    public d n(String str) throws IOException {
        if (str == null) {
            return r();
        }
        L();
        b();
        this.f102418a.append((CharSequence) str);
        return this;
    }

    public d p(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f102425h != null) {
            throw new IllegalStateException();
        }
        if (this.f102420c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f102425h = str;
        return this;
    }

    public d r() throws IOException {
        if (this.f102425h != null) {
            if (!this.f102426i) {
                this.f102425h = null;
                return this;
            }
            L();
        }
        b();
        this.f102418a.write(OPBioAuthKeyManager.f123414o);
        return this;
    }

    public final void w(boolean z7) {
        this.f102424g = z7;
    }

    public final void x(String str) {
        if (str.length() == 0) {
            this.f102421d = null;
            this.f102422e = ":";
        } else {
            this.f102421d = str;
            this.f102422e = ": ";
        }
    }

    public final void y(boolean z7) {
        this.f102423f = z7;
    }
}
