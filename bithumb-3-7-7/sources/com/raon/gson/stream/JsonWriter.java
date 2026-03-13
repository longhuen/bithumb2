package com.raon.gson.stream;

import com.scichart.core.utility.r;
import com.xshield.dc;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public class JsonWriter implements Closeable, Flushable {
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS;
    private static final String[] REPLACEMENT_CHARS = new String[128];
    private String deferredName;
    private boolean htmlSafe;
    private String indent;
    private boolean lenient;
    private final Writer out;
    private String separator;
    private boolean serializeNulls;
    private int[] stack = new int[32];
    private int stackSize = 0;

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            REPLACEMENT_CHARS[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        HTML_SAFE_REPLACEMENT_CHARS = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        push(6);
        this.separator = dc.m990(1113086457);
        this.serializeNulls = true;
        if (writer == null) {
            throw new NullPointerException(dc.m997(-719754851));
        }
        this.out = writer;
    }

    private void beforeName() throws IOException {
        int iPeek = peek();
        if (iPeek == 5) {
            this.out.write(44);
        } else if (iPeek != 3) {
            throw new IllegalStateException(dc.m990(1111932073));
        }
        newline();
        replaceTop(4);
    }

    private void beforeValue() throws IOException {
        int iPeek = peek();
        if (iPeek == 1) {
            replaceTop(2);
            newline();
            return;
        }
        if (iPeek == 2) {
            this.out.append(',');
            newline();
        } else {
            if (iPeek == 4) {
                this.out.append((CharSequence) this.separator);
                replaceTop(5);
                return;
            }
            if (iPeek != 6) {
                if (iPeek != 7) {
                    throw new IllegalStateException(dc.m990(1111932073));
                }
                if (!this.lenient) {
                    throw new IllegalStateException(dc.m991(-621468618));
                }
            }
            replaceTop(7);
        }
    }

    private JsonWriter close(int i7, int i8, String str) throws IOException {
        int iPeek = peek();
        if (iPeek != i8 && iPeek != i7) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException("Dangling name: " + this.deferredName);
        }
        this.stackSize--;
        if (iPeek == i8) {
            newline();
        }
        this.out.write(str);
        return this;
    }

    private void newline() throws IOException {
        if (this.indent == null) {
            return;
        }
        this.out.write(r.f125598a);
        int i7 = this.stackSize;
        for (int i8 = 1; i8 < i7; i8++) {
            this.out.write(this.indent);
        }
    }

    private JsonWriter open(int i7, String str) throws IOException {
        beforeValue();
        push(i7);
        this.out.write(str);
        return this;
    }

    private int peek() {
        int i7 = this.stackSize;
        if (i7 != 0) {
            return this.stack[i7 - 1];
        }
        throw new IllegalStateException(dc.m990(1111932553));
    }

    private void push(int i7) {
        int i8 = this.stackSize;
        int[] iArr = this.stack;
        if (i8 == iArr.length) {
            int[] iArr2 = new int[i8 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            this.stack = iArr2;
        }
        int[] iArr3 = this.stack;
        int i9 = this.stackSize;
        this.stackSize = i9 + 1;
        iArr3[i9] = i7;
    }

    private void replaceTop(int i7) {
        this.stack[this.stackSize - 1] = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void string(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.htmlSafe
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.raon.gson.stream.JsonWriter.HTML_SAFE_REPLACEMENT_CHARS
            goto L9
        L7:
            java.lang.String[] r0 = com.raon.gson.stream.JsonWriter.REPLACEMENT_CHARS
        L9:
            java.io.Writer r1 = r8.out
            r2 = 2052164119(0x7a518a17, float:2.719977E35)
            java.lang.String r2 = com.xshield.dc.m998(r2)
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L1b:
            if (r3 >= r1) goto L4f
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L2a
            r5 = r0[r5]
            if (r5 != 0) goto L3c
            goto L4c
        L2a:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L31
            java.lang.String r5 = "\\u2028"
            goto L3c
        L31:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L4c
            r5 = 1111932737(0x4246bf41, float:49.68677)
            java.lang.String r5 = com.xshield.dc.m990(r5)
        L3c:
            if (r4 >= r3) goto L45
            java.io.Writer r6 = r8.out
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L45:
            java.io.Writer r4 = r8.out
            r4.write(r5)
            int r4 = r3 + 1
        L4c:
            int r3 = r3 + 1
            goto L1b
        L4f:
            if (r4 >= r1) goto L57
            java.io.Writer r0 = r8.out
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L57:
            java.io.Writer r9 = r8.out
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.raon.gson.stream.JsonWriter.string(java.lang.String):void");
    }

    private void writeDeferredName() throws IOException {
        if (this.deferredName != null) {
            beforeName();
            string(this.deferredName);
            this.deferredName = null;
        }
    }

    public JsonWriter beginArray() throws IOException {
        writeDeferredName();
        return open(1, dc.m990(1113150625));
    }

    public JsonWriter beginObject() throws IOException {
        writeDeferredName();
        return open(3, dc.m985(-84684852));
    }

    public JsonWriter endArray() throws IOException {
        return close(1, 2, dc.m998(2052263175));
    }

    public JsonWriter endObject() throws IOException {
        return close(3, 5, dc.m986(1246707792));
    }

    public void flush() throws IOException {
        if (this.stackSize == 0) {
            throw new IllegalStateException(dc.m990(1111932553));
        }
        this.out.flush();
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        return this.lenient;
    }

    public JsonWriter jsonValue(String str) throws IOException {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.append((CharSequence) str);
        return this;
    }

    public JsonWriter name(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException(dc.m998(2051831391));
        }
        if (this.deferredName != null) {
            throw new IllegalStateException();
        }
        if (this.stackSize == 0) {
            throw new IllegalStateException(dc.m990(1111932553));
        }
        this.deferredName = str;
        return this;
    }

    public JsonWriter nullValue() throws IOException {
        if (this.deferredName != null) {
            if (!this.serializeNulls) {
                this.deferredName = null;
                return this;
            }
            writeDeferredName();
        }
        beforeValue();
        this.out.write(dc.m992(-875513709));
        return this;
    }

    public final void setHtmlSafe(boolean z7) {
        this.htmlSafe = z7;
    }

    public final void setIndent(String str) {
        if (str.length() == 0) {
            this.indent = null;
            this.separator = ":";
        } else {
            this.indent = str;
            this.separator = ": ";
        }
    }

    public final void setLenient(boolean z7) {
        this.lenient = z7;
    }

    public final void setSerializeNulls(boolean z7) {
        this.serializeNulls = z7;
    }

    public JsonWriter value(String str) throws IOException {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        string(str);
        return this;
    }

    public JsonWriter value(boolean z7) throws IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(z7 ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int i7 = this.stackSize;
        if (i7 <= 1 && (i7 != 1 || this.stack[i7 - 1] == 7)) {
            this.stackSize = 0;
            return;
        }
        throw new IOException(dc.m991(-621456138));
    }

    public JsonWriter value(Boolean bool) throws IOException {
        if (bool == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public JsonWriter value(double d7) throws IOException {
        if (!Double.isNaN(d7) && !Double.isInfinite(d7)) {
            writeDeferredName();
            beforeValue();
            this.out.append((CharSequence) Double.toString(d7));
            return this;
        }
        throw new IllegalArgumentException(dc.m990(1111932913) + d7);
    }

    public JsonWriter value(long j7) throws IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(Long.toString(j7));
        return this;
    }

    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            return nullValue();
        }
        writeDeferredName();
        String string = number.toString();
        if (!this.lenient && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException(dc.m990(1111932913) + number);
        }
        beforeValue();
        this.out.append((CharSequence) string);
        return this;
    }
}
