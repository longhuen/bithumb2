package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.h;
import com.google.zxing.qrcode.decoder.j;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f104499f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f104500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.zxing.qrcode.decoder.f f104501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f104502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f104503d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f104504e;

    public static boolean f(int i7) {
        return i7 >= 0 && i7 < 8;
    }

    public com.google.zxing.qrcode.decoder.f a() {
        return this.f104501b;
    }

    public int b() {
        return this.f104503d;
    }

    public b c() {
        return this.f104504e;
    }

    public h d() {
        return this.f104500a;
    }

    public j e() {
        return this.f104502c;
    }

    public void g(com.google.zxing.qrcode.decoder.f fVar) {
        this.f104501b = fVar;
    }

    public void h(int i7) {
        this.f104503d = i7;
    }

    public void i(b bVar) {
        this.f104504e = bVar;
    }

    public void j(h hVar) {
        this.f104500a = hVar;
    }

    public void k(j jVar) {
        this.f104502c = jVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f104500a);
        sb.append("\n ecLevel: ");
        sb.append(this.f104501b);
        sb.append("\n version: ");
        sb.append(this.f104502c);
        sb.append("\n maskPattern: ");
        sb.append(this.f104503d);
        if (this.f104504e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f104504e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
