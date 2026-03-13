package com.scichart.data.numerics.math;

import kotlin.jvm.internal.C7394o;

/* JADX INFO: loaded from: classes5.dex */
final class a implements f<Byte> {
    a() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Byte a(Byte b7, int i7) {
        return Byte.valueOf((byte) (b7.byteValue() * i7));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Byte l(Byte b7, Byte b8) {
        return Byte.valueOf((byte) (b7.byteValue() - b8.byteValue()));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Byte b7) {
        return b7.doubleValue();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Byte m(Byte b7, Byte b8) {
        return Byte.valueOf((byte) (b7.byteValue() + b8.byteValue()));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Byte b7, Byte b8) {
        return b7.compareTo(b8);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Byte f(Byte b7) {
        return Byte.valueOf((byte) (b7.byteValue() - 1));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Byte k(double d7) {
        if (com.scichart.core.utility.b.b(d7)) {
            return Byte.valueOf((byte) Math.round(d7));
        }
        return null;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Byte n() {
        return Byte.valueOf(C7394o.f140445c);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Byte h() {
        return Byte.valueOf(C7394o.f140444b);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Byte c() {
        return (byte) 0;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Byte d(Byte b7) {
        return Byte.valueOf((byte) (b7.byteValue() + 1));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Byte b7) {
        return false;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Byte i(Byte b7, Byte b8) {
        return b7.byteValue() > b8.byteValue() ? b7 : b8;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Byte g(Byte b7, Byte b8) {
        return b7.byteValue() < b8.byteValue() ? b7 : b8;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Byte b(Byte b7, double d7) {
        return Byte.valueOf((byte) (((double) b7.byteValue()) * d7));
    }
}
