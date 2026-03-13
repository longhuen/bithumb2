package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.android.gms.common.internal.A;
import com.google.android.gms.common.internal.C5851t;
import com.google.android.gms.common.internal.C5853v;
import com.google.android.gms.common.util.B;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseOptions {
    private static final String API_KEY_RESOURCE_NAME = "google_api_key";
    private static final String APP_ID_RESOURCE_NAME = "google_app_id";
    private static final String DATABASE_URL_RESOURCE_NAME = "firebase_database_url";
    private static final String GA_TRACKING_ID_RESOURCE_NAME = "ga_trackingId";
    private static final String GCM_SENDER_ID_RESOURCE_NAME = "gcm_defaultSenderId";
    private static final String PROJECT_ID_RESOURCE_NAME = "project_id";
    private static final String STORAGE_BUCKET_RESOURCE_NAME = "google_storage_bucket";
    private final String apiKey;
    private final String applicationId;
    private final String databaseUrl;
    private final String gaTrackingId;
    private final String gcmSenderId;
    private final String projectId;
    private final String storageBucket;

    public static final class Builder {
        private String apiKey;
        private String applicationId;
        private String databaseUrl;
        private String gaTrackingId;
        private String gcmSenderId;
        private String projectId;
        private String storageBucket;

        public Builder() {
        }

        @NonNull
        public FirebaseOptions build() {
            return new FirebaseOptions(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
        }

        @NonNull
        public Builder setApiKey(@NonNull String str) {
            this.apiKey = C5853v.m(str, "ApiKey must be set.");
            return this;
        }

        @NonNull
        public Builder setApplicationId(@NonNull String str) {
            this.applicationId = C5853v.m(str, "ApplicationId must be set.");
            return this;
        }

        @NonNull
        public Builder setDatabaseUrl(@P String str) {
            this.databaseUrl = str;
            return this;
        }

        @NonNull
        @InterfaceC7851a
        public Builder setGaTrackingId(@P String str) {
            this.gaTrackingId = str;
            return this;
        }

        @NonNull
        public Builder setGcmSenderId(@P String str) {
            this.gcmSenderId = str;
            return this;
        }

        @NonNull
        public Builder setProjectId(@P String str) {
            this.projectId = str;
            return this;
        }

        @NonNull
        public Builder setStorageBucket(@P String str) {
            this.storageBucket = str;
            return this;
        }

        public Builder(@NonNull FirebaseOptions firebaseOptions) {
            this.applicationId = firebaseOptions.applicationId;
            this.apiKey = firebaseOptions.apiKey;
            this.databaseUrl = firebaseOptions.databaseUrl;
            this.gaTrackingId = firebaseOptions.gaTrackingId;
            this.gcmSenderId = firebaseOptions.gcmSenderId;
            this.storageBucket = firebaseOptions.storageBucket;
            this.projectId = firebaseOptions.projectId;
        }
    }

    @P
    public static FirebaseOptions fromResource(@NonNull Context context) {
        A a7 = new A(context);
        String strA = a7.a(APP_ID_RESOURCE_NAME);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new FirebaseOptions(strA, a7.a(API_KEY_RESOURCE_NAME), a7.a(DATABASE_URL_RESOURCE_NAME), a7.a(GA_TRACKING_ID_RESOURCE_NAME), a7.a(GCM_SENDER_ID_RESOURCE_NAME), a7.a(STORAGE_BUCKET_RESOURCE_NAME), a7.a(PROJECT_ID_RESOURCE_NAME));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions firebaseOptions = (FirebaseOptions) obj;
        return C5851t.b(this.applicationId, firebaseOptions.applicationId) && C5851t.b(this.apiKey, firebaseOptions.apiKey) && C5851t.b(this.databaseUrl, firebaseOptions.databaseUrl) && C5851t.b(this.gaTrackingId, firebaseOptions.gaTrackingId) && C5851t.b(this.gcmSenderId, firebaseOptions.gcmSenderId) && C5851t.b(this.storageBucket, firebaseOptions.storageBucket) && C5851t.b(this.projectId, firebaseOptions.projectId);
    }

    @NonNull
    public String getApiKey() {
        return this.apiKey;
    }

    @NonNull
    public String getApplicationId() {
        return this.applicationId;
    }

    @P
    public String getDatabaseUrl() {
        return this.databaseUrl;
    }

    @P
    @InterfaceC7851a
    public String getGaTrackingId() {
        return this.gaTrackingId;
    }

    @P
    public String getGcmSenderId() {
        return this.gcmSenderId;
    }

    @P
    public String getProjectId() {
        return this.projectId;
    }

    @P
    public String getStorageBucket() {
        return this.storageBucket;
    }

    public int hashCode() {
        return C5851t.c(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
    }

    public String toString() {
        return C5851t.d(this).a("applicationId", this.applicationId).a("apiKey", this.apiKey).a("databaseUrl", this.databaseUrl).a("gcmSenderId", this.gcmSenderId).a("storageBucket", this.storageBucket).a("projectId", this.projectId).toString();
    }

    private FirebaseOptions(@NonNull String str, @NonNull String str2, @P String str3, @P String str4, @P String str5, @P String str6, @P String str7) {
        C5853v.y(!B.b(str), "ApplicationId must be set.");
        this.applicationId = str;
        this.apiKey = str2;
        this.databaseUrl = str3;
        this.gaTrackingId = str4;
        this.gcmSenderId = str5;
        this.storageBucket = str6;
        this.projectId = str7;
    }
}
