package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6396o extends IntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f101043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f101044b;

    C6396o() {
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest build() {
        String str = this.f101043a;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: nonce");
        }
        C6397p c6397p = null;
        return new C6398q(str, this.f101044b, c6397p, c6397p);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setCloudProjectNumber(long j7) {
        this.f101044b = Long.valueOf(j7);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setNonce(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f101043a = str;
        return this;
    }
}
