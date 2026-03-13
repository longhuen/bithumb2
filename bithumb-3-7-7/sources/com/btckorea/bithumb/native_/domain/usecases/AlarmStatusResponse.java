package com.btckorea.bithumb.native_.domain.usecases;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/btckorea/bithumb/native_/domain/usecases/AlarmStatusResponse;", "", "status", "", "<init>", "(Z)V", "getStatus", "()Z", "Lcom/btckorea/bithumb/native_/domain/usecases/MarketingAlarmStatusResponse;", "Lcom/btckorea/bithumb/native_/domain/usecases/NotiAlarmStatusResponse;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AlarmStatusResponse {
    private final boolean status;

    public /* synthetic */ AlarmStatusResponse(boolean z7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z7);
    }

    public final boolean getStatus() {
        return this.status;
    }

    private AlarmStatusResponse(boolean z7) {
        this.status = z7;
    }
}
