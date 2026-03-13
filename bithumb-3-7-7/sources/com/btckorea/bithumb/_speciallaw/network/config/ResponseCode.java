package com.btckorea.bithumb._speciallaw.network.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/btckorea/bithumb/_speciallaw/network/config/ResponseCode;", "", "<init>", "()V", "SUCCESS", "", "NOT_RESULT_INQUIRY", "HTTP_SUCCESS", "NOT_CONNECTED", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ResponseCode {
    public static final int HTTP_SUCCESS = 200;

    @NotNull
    public static final ResponseCode INSTANCE = new ResponseCode();
    public static final int NOT_CONNECTED = 901;
    public static final int NOT_RESULT_INQUIRY = 601;
    public static final int SUCCESS = 0;

    private ResponseCode() {
    }
}
