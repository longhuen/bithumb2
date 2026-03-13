package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes4.dex */
final class W extends AbstractC6305a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f100642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f100643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f100644c;

    W(String str, long j7, long j8) {
        if (str == null) {
            throw new NullPointerException("Null path");
        }
        this.f100642a = str;
        this.f100643b = j7;
        this.f100644c = j8;
    }

    @Override // com.google.android.play.core.assetpacks.AbstractC6305a
    public final long a() {
        return this.f100643b;
    }

    @Override // com.google.android.play.core.assetpacks.AbstractC6305a
    public final String b() {
        return this.f100642a;
    }

    @Override // com.google.android.play.core.assetpacks.AbstractC6305a
    public final long c() {
        return this.f100644c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6305a) {
            AbstractC6305a abstractC6305a = (AbstractC6305a) obj;
            if (this.f100642a.equals(abstractC6305a.b()) && this.f100643b == abstractC6305a.a() && this.f100644c == abstractC6305a.c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f100642a.hashCode();
        long j7 = this.f100643b;
        long j8 = this.f100644c;
        return ((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8));
    }

    public final String toString() {
        String str = this.f100642a;
        long j7 = this.f100643b;
        long j8 = this.f100644c;
        StringBuilder sb = new StringBuilder(str.length() + 76);
        sb.append("AssetLocation{path=");
        sb.append(str);
        sb.append(", offset=");
        sb.append(j7);
        sb.append(", size=");
        sb.append(j8);
        sb.append("}");
        return sb.toString();
    }
}
