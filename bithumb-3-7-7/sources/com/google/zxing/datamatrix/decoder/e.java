package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import org.spongycastle.crypto.tls.CipherSuite;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final e[] f103885h = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f103887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f103888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f103889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f103890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f103891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f103892g;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f103893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f103894b;

        int a() {
            return this.f103893a;
        }

        int b() {
            return this.f103894b;
        }

        private b(int i7, int i8) {
            this.f103893a = i7;
            this.f103894b = i8;
        }
    }

    private e(int i7, int i8, int i9, int i10, int i11, c cVar) {
        this.f103886a = i7;
        this.f103887b = i8;
        this.f103888c = i9;
        this.f103889d = i10;
        this.f103890e = i11;
        this.f103891f = cVar;
        int iB = cVar.b();
        int iA = 0;
        for (b bVar : cVar.a()) {
            iA += bVar.a() * (bVar.b() + iB);
        }
        this.f103892g = iA;
    }

    private static e[] a() {
        int i7 = 1;
        int i8 = 5;
        e eVar = new e(1, 10, 10, 8, 8, new c(i8, new b(i7, 3)));
        int i9 = 12;
        e eVar2 = new e(2, 12, 12, 10, 10, new c(7, new b(i7, i8)));
        e eVar3 = new e(3, 14, 14, 12, 12, new c(10, new b(i7, 8)));
        e eVar4 = new e(4, 16, 16, 14, 14, new c(i9, new b(i7, i9)));
        int i10 = 18;
        e eVar5 = new e(5, 18, 18, 16, 16, new c(14, new b(i7, i10)));
        e eVar6 = new e(6, 20, 20, 18, 18, new c(i10, new b(i7, 22)));
        e eVar7 = new e(7, 22, 22, 20, 20, new c(20, new b(i7, 30)));
        int i11 = 36;
        e eVar8 = new e(8, 24, 24, 22, 22, new c(24, new b(i7, i11)));
        e eVar9 = new e(9, 26, 26, 24, 24, new c(28, new b(i7, 44)));
        e eVar10 = new e(10, 32, 32, 14, 14, new c(i11, new b(i7, 62)));
        e eVar11 = new e(11, 36, 36, 16, 16, new c(42, new b(i7, 86)));
        e eVar12 = new e(12, 40, 40, 18, 18, new c(48, new b(i7, 114)));
        e eVar13 = new e(13, 44, 44, 20, 20, new c(56, new b(i7, 144)));
        e eVar14 = new e(14, 48, 48, 22, 22, new c(68, new b(i7, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256)));
        int i12 = 2;
        e eVar15 = new e(15, 52, 52, 24, 24, new c(42, new b(i12, 102)));
        e eVar16 = new e(16, 64, 64, 14, 14, new c(56, new b(i12, 140)));
        int i13 = 4;
        e eVar17 = new e(17, 72, 72, 16, 16, new c(36, new b(i13, 92)));
        e eVar18 = new e(18, 80, 80, 18, 18, new c(48, new b(i13, 114)));
        e eVar19 = new e(19, 88, 88, 20, 20, new c(56, new b(i13, 144)));
        e eVar20 = new e(20, 96, 96, 22, 22, new c(68, new b(i13, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256)));
        int i14 = 6;
        return new e[]{eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14, eVar15, eVar16, eVar17, eVar18, eVar19, eVar20, new e(21, 104, 104, 24, 24, new c(56, new b(i14, 136))), new e(22, 120, 120, 18, 18, new c(68, new b(i14, 175))), new e(23, 132, 132, 20, 20, new c(62, new b(8, 163))), new e(24, 144, 144, 22, 22, new c(62, new b(8, 156), new b(2, 155))), new e(25, 8, 18, 6, 16, new c(7, new b(1, 5))), new e(26, 8, 32, 6, 14, new c(11, new b(1, 10))), new e(27, 12, 26, 10, 24, new c(14, new b(1, 16))), new e(28, 12, 36, 10, 16, new c(18, new b(1, 22))), new e(29, 16, 36, 14, 16, new c(24, new b(1, 32))), new e(30, 16, 48, 14, 22, new c(28, new b(1, 49)))};
    }

    public static e h(int i7, int i8) throws FormatException {
        if ((i7 & 1) != 0 || (i8 & 1) != 0) {
            throw FormatException.a();
        }
        for (e eVar : f103885h) {
            if (eVar.f103887b == i7 && eVar.f103888c == i8) {
                return eVar;
            }
        }
        throw FormatException.a();
    }

    public int b() {
        return this.f103890e;
    }

    public int c() {
        return this.f103889d;
    }

    c d() {
        return this.f103891f;
    }

    public int e() {
        return this.f103888c;
    }

    public int f() {
        return this.f103887b;
    }

    public int g() {
        return this.f103892g;
    }

    public int i() {
        return this.f103886a;
    }

    public String toString() {
        return String.valueOf(this.f103886a);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f103895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f103896b;

        b[] a() {
            return this.f103896b;
        }

        int b() {
            return this.f103895a;
        }

        private c(int i7, b bVar) {
            this.f103895a = i7;
            this.f103896b = new b[]{bVar};
        }

        private c(int i7, b bVar, b bVar2) {
            this.f103895a = i7;
            this.f103896b = new b[]{bVar, bVar2};
        }
    }
}
