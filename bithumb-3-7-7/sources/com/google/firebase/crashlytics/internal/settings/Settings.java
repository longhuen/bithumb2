package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: loaded from: classes4.dex */
public class Settings {
    public final int cacheDuration;
    public final long expiresAtMillis;
    public final FeatureFlagData featureFlagData;
    public final double onDemandBackoffBase;
    public final int onDemandBackoffStepDurationSeconds;
    public final double onDemandUploadRatePerMinute;
    public final SessionData sessionData;
    public final int settingsVersion;

    public static class FeatureFlagData {
        public final boolean collectAnrs;
        public final boolean collectBuildIds;
        public final boolean collectReports;

        public FeatureFlagData(boolean z7, boolean z8, boolean z9) {
            this.collectReports = z7;
            this.collectAnrs = z8;
            this.collectBuildIds = z9;
        }
    }

    public static class SessionData {
        public final int maxCompleteSessionsCount;
        public final int maxCustomExceptionEvents;

        public SessionData(int i7, int i8) {
            this.maxCustomExceptionEvents = i7;
            this.maxCompleteSessionsCount = i8;
        }
    }

    public Settings(long j7, SessionData sessionData, FeatureFlagData featureFlagData, int i7, int i8, double d7, double d8, int i9) {
        this.expiresAtMillis = j7;
        this.sessionData = sessionData;
        this.featureFlagData = featureFlagData;
        this.settingsVersion = i7;
        this.cacheDuration = i8;
        this.onDemandUploadRatePerMinute = d7;
        this.onDemandBackoffBase = d8;
        this.onDemandBackoffStepDurationSeconds = i9;
    }

    public boolean isExpired(long j7) {
        return this.expiresAtMillis < j7;
    }
}
