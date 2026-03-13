package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes4.dex */
final class X extends AbstractC6308b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f100647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f100648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f100649d;

    X(int i7, @androidx.annotation.P String str, @androidx.annotation.P String str2) {
        this.f100647b = i7;
        this.f100648c = str;
        this.f100649d = str2;
    }

    @Override // com.google.android.play.core.assetpacks.AbstractC6308b
    @androidx.annotation.P
    public final String a() {
        return this.f100649d;
    }

    @Override // com.google.android.play.core.assetpacks.AbstractC6308b
    @M3.c
    public final int b() {
        return this.f100647b;
    }

    @Override // com.google.android.play.core.assetpacks.AbstractC6308b
    @androidx.annotation.P
    public final String c() {
        return this.f100648c;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6308b) {
            AbstractC6308b abstractC6308b = (AbstractC6308b) obj;
            if (this.f100647b == abstractC6308b.b() && ((str = this.f100648c) != null ? str.equals(abstractC6308b.c()) : abstractC6308b.c() == null) && ((str2 = this.f100649d) != null ? str2.equals(abstractC6308b.a()) : abstractC6308b.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = (this.f100647b ^ 1000003) * 1000003;
        String str = this.f100648c;
        int iHashCode = (i7 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f100649d;
        return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        int i7 = this.f100647b;
        String str = this.f100648c;
        String str2 = this.f100649d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str2).length());
        sb.append("AssetPackLocation{packStorageMethod=");
        sb.append(i7);
        sb.append(", path=");
        sb.append(str);
        sb.append(", assetsPath=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }
}
