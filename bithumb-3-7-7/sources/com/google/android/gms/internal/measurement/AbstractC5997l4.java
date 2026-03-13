package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5997l4 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC5997l4 f96142b = new C5961h4(U4.f95909d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator f96143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C5979j4 f96144d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f96145a = 0;

    static {
        int i7 = W3.f95957a;
        f96144d = new C5979j4(null);
        f96143c = new C5916c4();
    }

    AbstractC5997l4() {
    }

    static int r(int i7, int i8, int i9) {
        int i10 = i8 - i7;
        if ((i7 | i8 | i10 | (i9 - i8)) >= 0) {
            return i10;
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i7 + " < 0");
        }
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i7 + ", " + i8);
        }
        throw new IndexOutOfBoundsException("End index: " + i8 + " >= " + i9);
    }

    public static AbstractC5997l4 v(byte[] bArr, int i7, int i8) {
        r(i7, i7 + i8, bArr.length);
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        return new C5961h4(bArr2);
    }

    public abstract byte b(int i7);

    public abstract boolean equals(Object obj);

    abstract byte h(int i7);

    public final int hashCode() {
        int iJ = this.f96145a;
        if (iJ == 0) {
            int i7 = i();
            iJ = j(i7, 0, i7);
            if (iJ == 0) {
                iJ = 1;
            }
            this.f96145a = iJ;
        }
        return iJ;
    }

    public abstract int i();

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C5907b4(this);
    }

    protected abstract int j(int i7, int i8, int i9);

    public abstract AbstractC5997l4 l(int i7, int i8);

    protected abstract String o(Charset charset);

    abstract void p(C5898a4 c5898a4) throws IOException;

    public abstract boolean q();

    protected final int t() {
        return this.f96145a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(i()), i() <= 50 ? T5.a(this) : T5.a(l(0, 47)).concat("..."));
    }

    public final String y(Charset charset) {
        return i() == 0 ? "" : o(charset);
    }
}
