package com.google.firebase.analytics.connector;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import androidx.annotation.d0;
import androidx.annotation.m0;
import com.google.firebase.annotations.DeferredApi;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
public interface AnalyticsConnector {

    @InterfaceC7851a
    public interface AnalyticsConnectorHandle {
        @InterfaceC7851a
        void registerEventNames(@NonNull Set<String> set);

        @InterfaceC7851a
        void unregister();

        @InterfaceC7851a
        void unregisterEventNames();
    }

    @InterfaceC7851a
    public interface AnalyticsConnectorListener {
        @InterfaceC7851a
        void onMessageTriggered(int i7, @P Bundle bundle);
    }

    @InterfaceC7851a
    public static class ConditionalUserProperty {

        @InterfaceC7851a
        public boolean active;

        @InterfaceC7851a
        public long creationTimestamp;

        @P
        @InterfaceC7851a
        public String expiredEventName;

        @P
        @InterfaceC7851a
        public Bundle expiredEventParams;

        @NonNull
        @InterfaceC7851a
        public String name;

        @NonNull
        @InterfaceC7851a
        public String origin;

        @InterfaceC7851a
        public long timeToLive;

        @P
        @InterfaceC7851a
        public String timedOutEventName;

        @P
        @InterfaceC7851a
        public Bundle timedOutEventParams;

        @P
        @InterfaceC7851a
        public String triggerEventName;

        @InterfaceC7851a
        public long triggerTimeout;

        @P
        @InterfaceC7851a
        public String triggeredEventName;

        @P
        @InterfaceC7851a
        public Bundle triggeredEventParams;

        @InterfaceC7851a
        public long triggeredTimestamp;

        @P
        @InterfaceC7851a
        public Object value;
    }

    @InterfaceC7851a
    void clearConditionalUserProperty(@NonNull @d0(max = 24, min = 1) String str, @P String str2, @P Bundle bundle);

    @NonNull
    @m0
    @InterfaceC7851a
    List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @P @d0(max = 23, min = 1) String str2);

    @m0
    @InterfaceC7851a
    int getMaxUserProperties(@NonNull @d0(min = 1) String str);

    @NonNull
    @m0
    @InterfaceC7851a
    Map<String, Object> getUserProperties(boolean z7);

    @InterfaceC7851a
    void logEvent(@NonNull String str, @NonNull String str2, @P Bundle bundle);

    @P
    @InterfaceC7851a
    @DeferredApi
    AnalyticsConnectorHandle registerAnalyticsConnectorListener(@NonNull String str, @NonNull AnalyticsConnectorListener analyticsConnectorListener);

    @InterfaceC7851a
    void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty);

    @InterfaceC7851a
    void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull Object obj);
}
