package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IntegrityTokenRequest {

    public static abstract class Builder {
        public abstract IntegrityTokenRequest build();

        public abstract Builder setCloudProjectNumber(long j7);

        public abstract Builder setNonce(String str);
    }

    public static Builder builder() {
        return new C6396o();
    }

    @androidx.annotation.P
    public abstract Long a();

    public abstract String b();
}
