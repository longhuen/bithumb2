package com.google.android.play.core.assetpacks;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6306a0 extends A1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f100672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f100673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f100674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f100675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f100676e;

    C6306a0(int i7, @androidx.annotation.P String str, long j7, long j8, int i8) {
        this.f100672a = i7;
        this.f100673b = str;
        this.f100674c = j7;
        this.f100675d = j8;
        this.f100676e = i8;
    }

    @Override // com.google.android.play.core.assetpacks.A1
    final int a() {
        return this.f100672a;
    }

    @Override // com.google.android.play.core.assetpacks.A1
    final int b() {
        return this.f100676e;
    }

    @Override // com.google.android.play.core.assetpacks.A1
    final long c() {
        return this.f100674c;
    }

    @Override // com.google.android.play.core.assetpacks.A1
    final long d() {
        return this.f100675d;
    }

    @Override // com.google.android.play.core.assetpacks.A1
    @androidx.annotation.P
    final String e() {
        return this.f100673b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A1) {
            A1 a12 = (A1) obj;
            if (this.f100672a == a12.a() && ((str = this.f100673b) != null ? str.equals(a12.e()) : a12.e() == null) && this.f100674c == a12.c() && this.f100675d == a12.d() && this.f100676e == a12.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = (this.f100672a ^ 1000003) * 1000003;
        String str = this.f100673b;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j7 = this.f100674c;
        long j8 = this.f100675d;
        return ((((((i7 ^ iHashCode) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003) ^ this.f100676e;
    }

    public final String toString() {
        int i7 = this.f100672a;
        String str = this.f100673b;
        long j7 = this.f100674c;
        long j8 = this.f100675d;
        int i8 = this.f100676e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 157);
        sb.append("SliceCheckpoint{fileExtractionStatus=");
        sb.append(i7);
        sb.append(", filePath=");
        sb.append(str);
        sb.append(", fileOffset=");
        sb.append(j7);
        sb.append(", remainingBytes=");
        sb.append(j8);
        sb.append(", previousChunk=");
        sb.append(i8);
        sb.append("}");
        return sb.toString();
    }
}
