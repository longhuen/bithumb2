package com.btckorea.bithumb.native_.presentation.custom.popup;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/btckorea/bithumb/native_/presentation/custom/popup/FloatBottomExchangeSettingDialogViewModel;", "Lcom/btckorea/bithumb/native_/y;", "<init>", "()V", "Lcom/btckorea/bithumb/native_/utils/v0;", "", "t", "Lcom/btckorea/bithumb/native_/utils/v0;", "T", "()Lcom/btckorea/bithumb/native_/utils/v0;", "eventAlarmSetting", "u", "U", "eventExchangeSetting", "app_release"}, k = 1, mv = {2, 0, 0})
@dagger.hilt.android.lifecycle.b
public final class FloatBottomExchangeSettingDialogViewModel extends com.btckorea.bithumb.native_.y {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.btckorea.bithumb.native_.utils.v0<Unit> eventAlarmSetting = new com.btckorea.bithumb.native_.utils.v0<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.btckorea.bithumb.native_.utils.v0<Unit> eventExchangeSetting = new com.btckorea.bithumb.native_.utils.v0<>();

    @B5.a
    public FloatBottomExchangeSettingDialogViewModel() {
    }

    @NotNull
    public final com.btckorea.bithumb.native_.utils.v0<Unit> T() {
        return this.eventAlarmSetting;
    }

    @NotNull
    public final com.btckorea.bithumb.native_.utils.v0<Unit> U() {
        return this.eventExchangeSetting;
    }
}
