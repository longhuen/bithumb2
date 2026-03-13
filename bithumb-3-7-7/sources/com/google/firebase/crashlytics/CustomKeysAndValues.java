package com.google.firebase.crashlytics;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CustomKeysAndValues {
    final Map<String, String> keysAndValues;

    public static class Builder {
        private Map<String, String> keysAndValues = new HashMap();

        @NonNull
        public CustomKeysAndValues build() {
            return new CustomKeysAndValues(this);
        }

        @NonNull
        public Builder putBoolean(@NonNull String str, boolean z7) {
            this.keysAndValues.put(str, Boolean.toString(z7));
            return this;
        }

        @NonNull
        public Builder putDouble(@NonNull String str, double d7) {
            this.keysAndValues.put(str, Double.toString(d7));
            return this;
        }

        @NonNull
        public Builder putFloat(@NonNull String str, float f7) {
            this.keysAndValues.put(str, Float.toString(f7));
            return this;
        }

        @NonNull
        public Builder putInt(@NonNull String str, int i7) {
            this.keysAndValues.put(str, Integer.toString(i7));
            return this;
        }

        @NonNull
        public Builder putLong(@NonNull String str, long j7) {
            this.keysAndValues.put(str, Long.toString(j7));
            return this;
        }

        @NonNull
        public Builder putString(@NonNull String str, @NonNull String str2) {
            this.keysAndValues.put(str, str2);
            return this;
        }
    }

    CustomKeysAndValues(@NonNull Builder builder) {
        this.keysAndValues = builder.keysAndValues;
    }
}
