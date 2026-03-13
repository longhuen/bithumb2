package com.ahnlab.v3mobileplus.interfaces.parser.json;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f33556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f33558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f33559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private char f33560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Reader f33561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f33564i;

    public p(Reader reader) {
        this.f33561f = reader.markSupported() ? reader : new BufferedReader(reader);
        this.f33557b = false;
        this.f33562g = false;
        this.f33560e = (char) 0;
        this.f33558c = 0L;
        this.f33556a = 1L;
        this.f33563h = 0L;
        this.f33559d = 1L;
    }

    private void c() {
        this.f33558c--;
        char c7 = this.f33560e;
        if (c7 == '\r' || c7 == '\n') {
            this.f33559d--;
            this.f33556a = this.f33563h;
        } else {
            long j7 = this.f33556a;
            if (j7 > 0) {
                this.f33556a = j7 - 1;
            }
        }
    }

    public static int d(char c7) {
        if (c7 >= '0' && c7 <= '9') {
            return c7 - '0';
        }
        if (c7 >= 'A' && c7 <= 'F') {
            return c7 - '7';
        }
        if (c7 < 'a' || c7 > 'f') {
            return -1;
        }
        return c7 - 'W';
    }

    private void h(int i7) {
        if (i7 > 0) {
            this.f33558c++;
            if (i7 == 13) {
                this.f33559d++;
                this.f33563h = this.f33556a;
                this.f33556a = 0L;
            } else {
                if (i7 != 10) {
                    this.f33556a++;
                    return;
                }
                if (this.f33560e != '\r') {
                    this.f33559d++;
                    this.f33563h = this.f33556a;
                }
                this.f33556a = 0L;
            }
        }
    }

    public void a() throws JSONException {
        if (this.f33562g || this.f33558c <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        c();
        this.f33562g = true;
        this.f33557b = false;
    }

    public void b() throws IOException {
        Reader reader = this.f33561f;
        if (reader != null) {
            reader.close();
        }
    }

    public boolean e() {
        return this.f33557b && !this.f33562g;
    }

    public j f() {
        return this.f33564i;
    }

    protected char g() {
        return this.f33560e;
    }

    public boolean i() throws JSONException {
        if (this.f33562g) {
            return true;
        }
        try {
            this.f33561f.mark(1);
            try {
                if (this.f33561f.read() <= 0) {
                    this.f33557b = true;
                    return false;
                }
                this.f33561f.reset();
                return true;
            } catch (IOException e7) {
                throw new JSONException("Unable to read the next character from the stream", e7);
            }
        } catch (IOException e8) {
            throw new JSONException("Unable to preserve stream position", e8);
        }
    }

    public char j() throws JSONException {
        int i7;
        if (this.f33562g) {
            this.f33562g = false;
            i7 = this.f33560e;
        } else {
            try {
                i7 = this.f33561f.read();
            } catch (IOException e7) {
                throw new JSONException(e7);
            }
        }
        if (i7 <= 0) {
            this.f33557b = true;
            return (char) 0;
        }
        h(i7);
        char c7 = (char) i7;
        this.f33560e = c7;
        return c7;
    }

    public char k(char c7) throws JSONException {
        char cJ = j();
        if (cJ == c7) {
            return cJ;
        }
        if (cJ <= 0) {
            throw u("Expected '" + c7 + "' and instead saw ''");
        }
        throw u("Expected '" + c7 + "' and instead saw '" + cJ + "'");
    }

    public String l(int i7) throws JSONException {
        if (i7 == 0) {
            return "";
        }
        char[] cArr = new char[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            cArr[i8] = j();
            if (e()) {
                throw u("Substring bounds error");
            }
        }
        return new String(cArr);
    }

    public char m() throws JSONException {
        char cJ;
        do {
            cJ = j();
            if (cJ == 0) {
                break;
            }
        } while (cJ <= ' ');
        return cJ;
    }

    Object n(char c7) {
        j jVar = this.f33564i;
        if (jVar != null && jVar.h() && c7 == '\'') {
            throw u("Strict mode error: Single quoted strings are not allowed");
        }
        if (c7 == '\"' || c7 == '\'') {
            return o(c7);
        }
        StringBuilder sb = new StringBuilder();
        while (c7 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c7) < 0) {
            sb.append(c7);
            c7 = j();
        }
        if (!this.f33557b) {
            a();
        }
        String strTrim = sb.toString().trim();
        if ("".equals(strTrim)) {
            throw u("Missing value");
        }
        Object objT0 = i.T0(strTrim);
        j jVar2 = this.f33564i;
        if (jVar2 != null && jVar2.h() && (objT0 instanceof String)) {
            throw u(String.format("Strict mode error: Value '%s' is not surrounded by quotes", objT0));
        }
        return objT0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
    
        throw u("Unterminated string. Character with int code " + ((int) r1) + " is not allowed within a quoted string.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String o(char r7) throws com.ahnlab.v3mobileplus.interfaces.parser.json.JSONException {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahnlab.v3mobileplus.interfaces.parser.json.p.o(char):java.lang.String");
    }

    public String p(char c7) throws JSONException {
        char cJ;
        StringBuilder sb = new StringBuilder();
        while (true) {
            cJ = j();
            if (cJ == c7 || cJ == 0 || cJ == '\n' || cJ == '\r') {
                break;
            }
            sb.append(cJ);
        }
        if (cJ != 0) {
            a();
        }
        return sb.toString().trim();
    }

    public String q(String str) throws JSONException {
        char cJ;
        StringBuilder sb = new StringBuilder();
        while (true) {
            cJ = j();
            if (str.indexOf(cJ) >= 0 || cJ == 0 || cJ == '\n' || cJ == '\r') {
                break;
            }
            sb.append(cJ);
        }
        if (cJ != 0) {
            a();
        }
        return sb.toString().trim();
    }

    public Object r() throws JSONException {
        char cM = m();
        if (cM == '[') {
            a();
            try {
                return new f(this, this.f33564i);
            } catch (StackOverflowError e7) {
                throw new JSONException("JSON Array or Object depth too large to process.", e7);
            }
        }
        if (cM != '{') {
            return n(cM);
        }
        a();
        try {
            return new i(this, this.f33564i);
        } catch (StackOverflowError e8) {
            throw new JSONException("JSON Array or Object depth too large to process.", e8);
        }
    }

    public void s(j jVar) {
        this.f33564i = jVar;
    }

    public char t(char c7) throws JSONException {
        char cJ;
        try {
            long j7 = this.f33558c;
            long j8 = this.f33556a;
            long j9 = this.f33559d;
            this.f33561f.mark(kotlin.time.f.f144870a);
            do {
                cJ = j();
                if (cJ == 0) {
                    this.f33561f.reset();
                    this.f33558c = j7;
                    this.f33556a = j8;
                    this.f33559d = j9;
                    return (char) 0;
                }
            } while (cJ != c7);
            this.f33561f.mark(1);
            a();
            return cJ;
        } catch (IOException e7) {
            throw new JSONException(e7);
        }
    }

    public String toString() {
        return " at " + this.f33558c + " [character " + this.f33556a + " line " + this.f33559d + "]";
    }

    public JSONException u(String str) {
        return new JSONException(str + toString());
    }

    public JSONException v(String str, Throwable th) {
        return new JSONException(str + toString(), th);
    }

    public p(InputStream inputStream) {
        this(new InputStreamReader(inputStream, Charset.forName("UTF-8")));
    }

    public p(String str) {
        this(new StringReader(str));
    }
}
