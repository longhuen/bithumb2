package com.btckorea.bithumb.native_.network.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/btckorea/bithumb/native_/network/config/ApiValueConstants;", "", "<init>", "()V", "API_V1", "", "API_V2", "API_V3", "API_V4", "OS_TYPE_AOS", "APP_ID_V", "CHANNEL_ID_V", "PAGE_TYPE_NUM", "", "PAGE_TYPE_SEQ", "PAGE_COUNT_DEFAULT", "PAGE_COUNT_30", "PAGE_COUNT_40", "COIN", "TYPE", "NOTICE_COUNT", "PENDING_ORDER_COUNT", "PAGE_TYPE", "PAGE_COUNT_15", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApiValueConstants {

    @NotNull
    public static final String API_V1 = "v1";

    @NotNull
    public static final String API_V2 = "v2";

    @NotNull
    public static final String API_V3 = "v3";

    @NotNull
    public static final String API_V4 = "v4";

    @NotNull
    public static final String APP_ID_V = "00003";

    @NotNull
    public static final String CHANNEL_ID_V = "native";

    @NotNull
    public static final String COIN = "C0102";

    @NotNull
    public static final ApiValueConstants INSTANCE = new ApiValueConstants();
    public static final int NOTICE_COUNT = 4;

    @NotNull
    public static final String OS_TYPE_AOS = "2";
    public static final int PAGE_COUNT_15 = 15;
    public static final int PAGE_COUNT_30 = 30;
    public static final int PAGE_COUNT_40 = 40;
    public static final int PAGE_COUNT_DEFAULT = 180;
    public static final int PAGE_TYPE = 1;
    public static final int PAGE_TYPE_NUM = 1;
    public static final int PAGE_TYPE_SEQ = 2;
    public static final int PENDING_ORDER_COUNT = 15;

    @NotNull
    public static final String TYPE = "custom";

    private ApiValueConstants() {
    }
}
