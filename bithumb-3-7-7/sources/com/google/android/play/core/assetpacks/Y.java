package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes4.dex */
final class Y extends AssetPackState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f100654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f100655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f100656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f100657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f100658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f100659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f100660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f100661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f100662i;

    Y(String str, int i7, int i8, long j7, long j8, int i9, int i10, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f100654a = str;
        this.f100655b = i7;
        this.f100656c = i8;
        this.f100657d = j7;
        this.f100658e = j8;
        this.f100659f = i9;
        this.f100660g = i10;
        if (str2 == null) {
            throw new NullPointerException("Null availableVersionTag");
        }
        this.f100661h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null installedVersionTag");
        }
        this.f100662i = str3;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long a() {
        return this.f100657d;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    @M3.a
    public final int b() {
        return this.f100656c;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String c() {
        return this.f100654a;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    @M3.b
    public final int d() {
        return this.f100655b;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long e() {
        return this.f100658e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackState) {
            AssetPackState assetPackState = (AssetPackState) obj;
            if (this.f100654a.equals(assetPackState.c()) && this.f100655b == assetPackState.d() && this.f100656c == assetPackState.b() && this.f100657d == assetPackState.a() && this.f100658e == assetPackState.e() && this.f100659f == assetPackState.f() && this.f100660g == assetPackState.g() && this.f100661h.equals(assetPackState.j()) && this.f100662i.equals(assetPackState.k())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int f() {
        return this.f100659f;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int g() {
        return this.f100660g;
    }

    public final int hashCode() {
        int iHashCode = this.f100654a.hashCode();
        int i7 = this.f100655b;
        int i8 = this.f100656c;
        long j7 = this.f100657d;
        long j8 = this.f100658e;
        return ((((((((((((((((iHashCode ^ 1000003) * 1000003) ^ i7) * 1000003) ^ i8) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003) ^ this.f100659f) * 1000003) ^ this.f100660g) * 1000003) ^ this.f100661h.hashCode()) * 1000003) ^ this.f100662i.hashCode();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String j() {
        return this.f100661h;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String k() {
        return this.f100662i;
    }

    public final String toString() {
        String str = this.f100654a;
        int i7 = this.f100655b;
        int i8 = this.f100656c;
        long j7 = this.f100657d;
        long j8 = this.f100658e;
        int i9 = this.f100659f;
        int i10 = this.f100660g;
        String str2 = this.f100661h;
        String str3 = this.f100662i;
        StringBuilder sb = new StringBuilder(str.length() + 261 + str2.length() + str3.length());
        sb.append("AssetPackState{name=");
        sb.append(str);
        sb.append(", status=");
        sb.append(i7);
        sb.append(", errorCode=");
        sb.append(i8);
        sb.append(", bytesDownloaded=");
        sb.append(j7);
        sb.append(", totalBytesToDownload=");
        sb.append(j8);
        sb.append(", transferProgressPercentage=");
        sb.append(i9);
        sb.append(", updateAvailability=");
        sb.append(i10);
        sb.append(", availableVersionTag=");
        sb.append(str2);
        sb.append(", installedVersionTag=");
        sb.append(str3);
        sb.append("}");
        return sb.toString();
    }
}
