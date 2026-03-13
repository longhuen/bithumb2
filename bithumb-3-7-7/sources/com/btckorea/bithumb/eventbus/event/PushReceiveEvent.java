package com.btckorea.bithumb.eventbus.event;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001f\b\u0016\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0007R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/btckorea/bithumb/eventbus/event/PushReceiveEvent;", "", "<init>", "()V", "pushMessageMap", "", "", "(Ljava/util/Map;)V", "getPushMessageMap", "()Ljava/util/Map;", "setPushMessageMap", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushReceiveEvent {

    @Nullable
    private Map<String, String> pushMessageMap;

    public PushReceiveEvent() {
    }

    @Nullable
    public final Map<String, String> getPushMessageMap() {
        return this.pushMessageMap;
    }

    public final void setPushMessageMap(@Nullable Map<String, String> map) {
        this.pushMessageMap = map;
    }

    public PushReceiveEvent(@Nullable Map<String, String> map) {
        this();
        this.pushMessageMap = map;
    }
}
