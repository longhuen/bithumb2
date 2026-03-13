package com.google.zxing.integration.android;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f103986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f103988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f103989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f103991f;

    b() {
        this(null, null, null, null, null, null);
    }

    public String a() {
        return this.f103991f;
    }

    public String b() {
        return this.f103986a;
    }

    public String c() {
        return this.f103990e;
    }

    public String d() {
        return this.f103987b;
    }

    public Integer e() {
        return this.f103989d;
    }

    public byte[] f() {
        return this.f103988c;
    }

    public String toString() {
        byte[] bArr = this.f103988c;
        return "Format: " + this.f103987b + "\nContents: " + this.f103986a + "\nRaw bytes: (" + (bArr == null ? 0 : bArr.length) + " bytes)\nOrientation: " + this.f103989d + "\nEC level: " + this.f103990e + "\nBarcode image: " + this.f103991f + '\n';
    }

    b(String str, String str2, byte[] bArr, Integer num, String str3, String str4) {
        this.f103986a = str;
        this.f103987b = str2;
        this.f103988c = bArr;
        this.f103989d = num;
        this.f103990e = str3;
        this.f103991f = str4;
    }
}
