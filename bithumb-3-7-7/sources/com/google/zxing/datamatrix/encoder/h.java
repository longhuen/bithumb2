package com.google.zxing.datamatrix.encoder;

import java.nio.charset.Charset;
import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f103906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f103907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.zxing.e f103908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.zxing.e f103909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f103910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f103911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f103912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f103913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f103914i;

    h(String str) {
        byte[] bytes = str.getBytes(Charset.forName("ISO-8859-1"));
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i7 = 0; i7 < length; i7++) {
            char c7 = (char) (bytes[i7] & w0.f144910d);
            if (c7 == '?' && str.charAt(i7) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c7);
        }
        this.f103906a = sb.toString();
        this.f103907b = l.FORCE_NONE;
        this.f103910e = new StringBuilder(str.length());
        this.f103912g = -1;
    }

    private int i() {
        return this.f103906a.length() - this.f103914i;
    }

    public int a() {
        return this.f103910e.length();
    }

    public StringBuilder b() {
        return this.f103910e;
    }

    public char c() {
        return this.f103906a.charAt(this.f103911f);
    }

    public char d() {
        return this.f103906a.charAt(this.f103911f);
    }

    public String e() {
        return this.f103906a;
    }

    public int f() {
        return this.f103912g;
    }

    public int g() {
        return i() - this.f103911f;
    }

    public k h() {
        return this.f103913h;
    }

    public boolean j() {
        return this.f103911f < i();
    }

    public void k() {
        this.f103912g = -1;
    }

    public void l() {
        this.f103913h = null;
    }

    public void m(com.google.zxing.e eVar, com.google.zxing.e eVar2) {
        this.f103908c = eVar;
        this.f103909d = eVar2;
    }

    public void n(int i7) {
        this.f103914i = i7;
    }

    public void o(l lVar) {
        this.f103907b = lVar;
    }

    public void p(int i7) {
        this.f103912g = i7;
    }

    public void q() {
        r(a());
    }

    public void r(int i7) {
        k kVar = this.f103913h;
        if (kVar == null || i7 > kVar.b()) {
            this.f103913h = k.o(i7, this.f103907b, this.f103908c, this.f103909d, true);
        }
    }

    public void s(char c7) {
        this.f103910e.append(c7);
    }

    public void t(String str) {
        this.f103910e.append(str);
    }
}
