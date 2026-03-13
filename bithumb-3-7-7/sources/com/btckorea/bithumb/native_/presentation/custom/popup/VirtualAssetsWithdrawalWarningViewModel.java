package com.btckorea.bithumb.native_.presentation.custom.popup;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/btckorea/bithumb/native_/presentation/custom/popup/VirtualAssetsWithdrawalWarningViewModel;", "Lcom/btckorea/bithumb/native_/y;", "<init>", "()V", "", "U", "Lcom/btckorea/bithumb/native_/utils/v0;", "t", "Lcom/btckorea/bithumb/native_/utils/v0;", "T", "()Lcom/btckorea/bithumb/native_/utils/v0;", "showCryptoMisdepositDialog", "app_release"}, k = 1, mv = {2, 0, 0})
@dagger.hilt.android.lifecycle.b
public final class VirtualAssetsWithdrawalWarningViewModel extends com.btckorea.bithumb.native_.y {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.btckorea.bithumb.native_.utils.v0<Unit> showCryptoMisdepositDialog = new com.btckorea.bithumb.native_.utils.v0<>();

    @B5.a
    public VirtualAssetsWithdrawalWarningViewModel() {
    }

    @NotNull
    public final com.btckorea.bithumb.native_.utils.v0<Unit> T() {
        return this.showCryptoMisdepositDialog;
    }

    public final void U() {
        this.showCryptoMisdepositDialog.r(Unit.f139888a);
    }
}
