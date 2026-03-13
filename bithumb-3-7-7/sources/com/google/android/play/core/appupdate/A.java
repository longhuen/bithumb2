package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
final class A extends AbstractC6304d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f100400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f100401b;

    /* synthetic */ A(int i7, boolean z7, z zVar) {
        this.f100400a = i7;
        this.f100401b = z7;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC6304d
    public final boolean a() {
        return this.f100401b;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC6304d
    @O3.b
    public final int b() {
        return this.f100400a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6304d) {
            AbstractC6304d abstractC6304d = (AbstractC6304d) obj;
            if (this.f100400a == abstractC6304d.b() && this.f100401b == abstractC6304d.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f100400a ^ 1000003) * 1000003) ^ (true != this.f100401b ? 1237 : 1231);
    }

    public final String toString() {
        int i7 = this.f100400a;
        boolean z7 = this.f100401b;
        StringBuilder sb = new StringBuilder(73);
        sb.append("AppUpdateOptions{appUpdateType=");
        sb.append(i7);
        sb.append(", allowAssetPackDeletion=");
        sb.append(z7);
        sb.append("}");
        return sb.toString();
    }
}
