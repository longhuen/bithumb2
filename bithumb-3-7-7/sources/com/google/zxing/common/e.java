package com.google.zxing.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f103791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f103792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<byte[]> f103794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f103796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f103797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f103798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f103799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f103800j;

    public e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public List<byte[]> a() {
        return this.f103794d;
    }

    public String b() {
        return this.f103795e;
    }

    public Integer c() {
        return this.f103797g;
    }

    public Integer d() {
        return this.f103796f;
    }

    public int e() {
        return this.f103792b;
    }

    public Object f() {
        return this.f103798h;
    }

    public byte[] g() {
        return this.f103791a;
    }

    public int h() {
        return this.f103799i;
    }

    public int i() {
        return this.f103800j;
    }

    public String j() {
        return this.f103793c;
    }

    public boolean k() {
        return this.f103799i >= 0 && this.f103800j >= 0;
    }

    public void l(Integer num) {
        this.f103797g = num;
    }

    public void m(Integer num) {
        this.f103796f = num;
    }

    public void n(int i7) {
        this.f103792b = i7;
    }

    public void o(Object obj) {
        this.f103798h = obj;
    }

    public e(byte[] bArr, String str, List<byte[]> list, String str2, int i7, int i8) {
        this.f103791a = bArr;
        this.f103792b = bArr == null ? 0 : bArr.length * 8;
        this.f103793c = str;
        this.f103794d = list;
        this.f103795e = str2;
        this.f103799i = i8;
        this.f103800j = i7;
    }
}
