package com.google.zxing.aztec.encoder;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f103495e = new f(g.f103500b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f103497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f103498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f103499d;

    private f(g gVar, int i7, int i8, int i9) {
        this.f103497b = gVar;
        this.f103496a = i7;
        this.f103498c = i8;
        this.f103499d = i9;
    }

    f a(int i7) {
        g gVarA = this.f103497b;
        int i8 = this.f103496a;
        int i9 = this.f103499d;
        if (i8 == 4 || i8 == 2) {
            int i10 = d.f103488h[i8][0];
            int i11 = 65535 & i10;
            int i12 = i10 >> 16;
            gVarA = gVarA.a(i11, i12);
            i9 += i12;
            i8 = 0;
        }
        int i13 = this.f103498c;
        f fVar = new f(gVarA, i8, i13 + 1, i9 + ((i13 == 0 || i13 == 31) ? 18 : i13 == 62 ? 9 : 8));
        return fVar.f103498c == 2078 ? fVar.b(i7 + 1) : fVar;
    }

    f b(int i7) {
        int i8 = this.f103498c;
        return i8 == 0 ? this : new f(this.f103497b.b(i7 - i8, i8), this.f103496a, 0, this.f103499d);
    }

    int c() {
        return this.f103498c;
    }

    int d() {
        return this.f103499d;
    }

    int e() {
        return this.f103496a;
    }

    g f() {
        return this.f103497b;
    }

    boolean g(f fVar) {
        int i7;
        int i8 = this.f103499d + (d.f103488h[this.f103496a][fVar.f103496a] >> 16);
        int i9 = fVar.f103498c;
        if (i9 > 0 && ((i7 = this.f103498c) == 0 || i7 > i9)) {
            i8 += 10;
        }
        return i8 <= fVar.f103499d;
    }

    f h(int i7, int i8) {
        int i9 = this.f103499d;
        g gVarA = this.f103497b;
        int i10 = this.f103496a;
        if (i7 != i10) {
            int i11 = d.f103488h[i10][i7];
            int i12 = 65535 & i11;
            int i13 = i11 >> 16;
            gVarA = gVarA.a(i12, i13);
            i9 += i13;
        }
        int i14 = i7 == 2 ? 4 : 5;
        return new f(gVarA.a(i8, i14), i7, 0, i9 + i14);
    }

    f i(int i7, int i8) {
        g gVar = this.f103497b;
        int i9 = this.f103496a;
        int i10 = i9 == 2 ? 4 : 5;
        return new f(gVar.a(d.f103490j[i9][i7], i10).a(i8, 5), this.f103496a, 0, this.f103499d + i10 + 5);
    }

    com.google.zxing.common.a j(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f103497b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        com.google.zxing.common.a aVar = new com.google.zxing.common.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f103482b[this.f103496a], Integer.valueOf(this.f103499d), Integer.valueOf(this.f103498c));
    }
}
