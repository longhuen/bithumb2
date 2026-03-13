package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends ReviewInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f101182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f101183b;

    zza(PendingIntent pendingIntent, boolean z7) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f101182a = pendingIntent;
        this.f101183b = z7;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final PendingIntent a() {
        return this.f101182a;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean b() {
        return this.f101183b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f101182a.equals(reviewInfo.a()) && this.f101183b == reviewInfo.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f101182a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f101183b ? 1237 : 1231);
    }

    public final String toString() {
        String string = this.f101182a.toString();
        boolean z7 = this.f101183b;
        StringBuilder sb = new StringBuilder(string.length() + 40);
        sb.append("ReviewInfo{pendingIntent=");
        sb.append(string);
        sb.append(", isNoOp=");
        sb.append(z7);
        sb.append("}");
        return sb.toString();
    }
}
