package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f104035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f104036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p[] f104038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f104039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<o, Object> f104040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f104041g;

    public n(String str, byte[] bArr, p[] pVarArr, a aVar) {
        this(str, bArr, pVarArr, aVar, System.currentTimeMillis());
    }

    public void a(p[] pVarArr) {
        p[] pVarArr2 = this.f104038d;
        if (pVarArr2 == null) {
            this.f104038d = pVarArr;
            return;
        }
        if (pVarArr == null || pVarArr.length <= 0) {
            return;
        }
        p[] pVarArr3 = new p[pVarArr2.length + pVarArr.length];
        System.arraycopy(pVarArr2, 0, pVarArr3, 0, pVarArr2.length);
        System.arraycopy(pVarArr, 0, pVarArr3, pVarArr2.length, pVarArr.length);
        this.f104038d = pVarArr3;
    }

    public a b() {
        return this.f104039e;
    }

    public int c() {
        return this.f104037c;
    }

    public byte[] d() {
        return this.f104036b;
    }

    public Map<o, Object> e() {
        return this.f104040f;
    }

    public p[] f() {
        return this.f104038d;
    }

    public String g() {
        return this.f104035a;
    }

    public long h() {
        return this.f104041g;
    }

    public void i(Map<o, Object> map) {
        if (map != null) {
            Map<o, Object> map2 = this.f104040f;
            if (map2 == null) {
                this.f104040f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void j(o oVar, Object obj) {
        if (this.f104040f == null) {
            this.f104040f = new EnumMap(o.class);
        }
        this.f104040f.put(oVar, obj);
    }

    public String toString() {
        return this.f104035a;
    }

    public n(String str, byte[] bArr, p[] pVarArr, a aVar, long j7) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, pVarArr, aVar, j7);
    }

    public n(String str, byte[] bArr, int i7, p[] pVarArr, a aVar, long j7) {
        this.f104035a = str;
        this.f104036b = bArr;
        this.f104037c = i7;
        this.f104038d = pVarArr;
        this.f104039e = aVar;
        this.f104040f = null;
        this.f104041g = j7;
    }
}
