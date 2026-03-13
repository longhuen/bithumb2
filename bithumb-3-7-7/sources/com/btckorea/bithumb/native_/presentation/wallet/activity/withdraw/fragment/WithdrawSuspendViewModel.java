package com.btckorea.bithumb.native_.presentation.wallet.activity.withdraw.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/btckorea/bithumb/native_/presentation/wallet/activity/withdraw/fragment/WithdrawSuspendViewModel;", "Lcom/btckorea/bithumb/native_/y;", "<init>", "()V", "", "V", "W", "Lcom/btckorea/bithumb/native_/utils/v0;", "t", "Lcom/btckorea/bithumb/native_/utils/v0;", "T", "()Lcom/btckorea/bithumb/native_/utils/v0;", "backEvent", "u", "U", "confirmEvent", "app_release"}, k = 1, mv = {2, 0, 0})
@dagger.hilt.android.lifecycle.b
public final class WithdrawSuspendViewModel extends com.btckorea.bithumb.native_.y {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.btckorea.bithumb.native_.utils.v0<Unit> backEvent = new com.btckorea.bithumb.native_.utils.v0<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.btckorea.bithumb.native_.utils.v0<Unit> confirmEvent = new com.btckorea.bithumb.native_.utils.v0<>();

    @B5.a
    public WithdrawSuspendViewModel() {
    }

    @NotNull
    public final com.btckorea.bithumb.native_.utils.v0<Unit> T() {
        return this.backEvent;
    }

    @NotNull
    public final com.btckorea.bithumb.native_.utils.v0<Unit> U() {
        return this.confirmEvent;
    }

    public final void V() {
        this.backEvent.r(Unit.f139888a);
    }

    public final void W() {
        this.confirmEvent.r(Unit.f139888a);
    }
}
