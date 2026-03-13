package com.google.zxing.datamatrix.encoder;

import com.google.api.C6528v;
import org.spongycastle.crypto.tls.CipherSuite;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final k[] f103940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static k[] f103941j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f103942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f103943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f103944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f103945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f103946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f103947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f103948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f103949h;

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, 114, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256, 68, 22, 22, 4), new k(false, 204, 84, 24, 24, 4, 102, 42), new k(false, 280, 112, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, 114, 48), new k(false, 576, 224, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256, 68), new k(false, 816, 336, 24, 24, 16, 136, 56), new k(false, C6528v.f101685e, com.posicube.reader.d.f118725b0, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        f103940i = kVarArr;
        f103941j = kVarArr;
    }

    public k(boolean z7, int i7, int i8, int i9, int i10, int i11) {
        this(z7, i7, i8, i9, i10, i11, i7, i8);
    }

    private int f() {
        int i7 = this.f103947f;
        int i8 = 1;
        if (i7 != 1) {
            i8 = 2;
            if (i7 != 2 && i7 != 4) {
                if (i7 == 16) {
                    return 4;
                }
                if (i7 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i8;
    }

    private int l() {
        int i7 = this.f103947f;
        if (i7 == 1 || i7 == 2) {
            return 1;
        }
        if (i7 == 4) {
            return 2;
        }
        if (i7 == 16) {
            return 4;
        }
        if (i7 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k m(int i7) {
        return p(i7, l.FORCE_NONE, true);
    }

    public static k n(int i7, l lVar) {
        return p(i7, lVar, true);
    }

    public static k o(int i7, l lVar, com.google.zxing.e eVar, com.google.zxing.e eVar2, boolean z7) {
        for (k kVar : f103941j) {
            if (!(lVar == l.FORCE_SQUARE && kVar.f103942a) && ((lVar != l.FORCE_RECTANGLE || kVar.f103942a) && ((eVar == null || (kVar.k() >= eVar.b() && kVar.j() >= eVar.a())) && ((eVar2 == null || (kVar.k() <= eVar2.b() && kVar.j() <= eVar2.a())) && i7 <= kVar.f103943b)))) {
                return kVar;
            }
        }
        if (!z7) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i7);
    }

    private static k p(int i7, l lVar, boolean z7) {
        return o(i7, lVar, null, null, z7);
    }

    public static k q(int i7, boolean z7, boolean z8) {
        return p(i7, z7 ? l.FORCE_NONE : l.FORCE_SQUARE, z8);
    }

    public static void r(k[] kVarArr) {
        f103941j = kVarArr;
    }

    public int a() {
        return this.f103943b + this.f103944c;
    }

    public final int b() {
        return this.f103943b;
    }

    public int c(int i7) {
        return this.f103948g;
    }

    public final int d() {
        return this.f103944c;
    }

    public final int e(int i7) {
        return this.f103949h;
    }

    public int g() {
        return this.f103943b / this.f103948g;
    }

    public final int h() {
        return l() * this.f103946e;
    }

    public final int i() {
        return f() * this.f103945d;
    }

    public final int j() {
        return h() + (l() << 1);
    }

    public final int k() {
        return i() + (f() << 1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f103942a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f103945d);
        sb.append('x');
        sb.append(this.f103946e);
        sb.append(", symbol size ");
        sb.append(k());
        sb.append('x');
        sb.append(j());
        sb.append(", symbol data size ");
        sb.append(i());
        sb.append('x');
        sb.append(h());
        sb.append(", codewords ");
        sb.append(this.f103943b);
        sb.append('+');
        sb.append(this.f103944c);
        return sb.toString();
    }

    k(boolean z7, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f103942a = z7;
        this.f103943b = i7;
        this.f103944c = i8;
        this.f103945d = i9;
        this.f103946e = i10;
        this.f103947f = i11;
        this.f103948g = i12;
        this.f103949h = i13;
    }
}
