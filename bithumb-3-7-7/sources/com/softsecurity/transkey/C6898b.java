package com.softsecurity.transkey;

import java.io.Serializable;

/* JADX INFO: renamed from: com.softsecurity.transkey.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6898b implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f126418g = -4464447683895753100L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f126420b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f126422d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f126424f = com.softsecurity.transkey.util.f.a("\u000b\u0016$\u0010").getBytes();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f126419a = com.softsecurity.transkey.util.f.a("*\u001c\u0012\u000b").getBytes();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f126423e = com.softsecurity.transkey.util.f.a("'\u001752").getBytes();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f126421c = com.softsecurity.transkey.util.f.a("#\u0000wI").getBytes();

    protected byte[] a() {
        byte[] bArr = new byte[16];
        System.arraycopy(this.f126424f, 0, bArr, 0, 4);
        System.arraycopy(this.f126419a, 0, bArr, 4, 4);
        System.arraycopy(this.f126423e, 0, bArr, 8, 4);
        System.arraycopy(this.f126421c, 0, bArr, 12, 4);
        return bArr;
    }
}
