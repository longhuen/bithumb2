package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6015n4 extends C6033p4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f96183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f96184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f96185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f96186f;

    /* synthetic */ C6015n4(byte[] bArr, int i7, int i8, boolean z7, C6006m4 c6006m4) {
        super(null);
        this.f96186f = Integer.MAX_VALUE;
        this.f96183c = bArr;
        this.f96184d = 0;
    }

    public final int c(int i7) throws zzll {
        int i8 = this.f96186f;
        this.f96186f = 0;
        int i9 = this.f96184d + this.f96185e;
        this.f96184d = i9;
        if (i9 > 0) {
            this.f96185e = i9;
            this.f96184d = i9 - i9;
        } else {
            this.f96185e = 0;
        }
        return i8;
    }
}
