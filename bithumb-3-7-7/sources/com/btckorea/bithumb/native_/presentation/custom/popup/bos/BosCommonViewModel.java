package com.btckorea.bithumb.native_.presentation.custom.popup.bos;

import androidx.lifecycle.U;
import androidx.lifecycle.n0;
import com.raonsecure.oms.auth.o.oms_db;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/btckorea/bithumb/native_/presentation/custom/popup/bos/BosCommonViewModel;", "Landroidx/lifecycle/n0;", "<init>", "()V", "", "A", "B", "C", "D", "Landroidx/lifecycle/U;", "d", "Landroidx/lifecycle/U;", "w", "()Landroidx/lifecycle/U;", "closeEvent", com.ahnlab.v3mobileplus.secureview.e.f33751a, "x", "hideEvent", "f", "y", "leftPressedEvent", oms_db.f122480o, "z", "rightPressedEvent", "app_release"}, k = 1, mv = {2, 0, 0})
@dagger.hilt.android.lifecycle.b
public final class BosCommonViewModel extends n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final U<Unit> closeEvent = new U<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final U<Unit> hideEvent = new U<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final U<Unit> leftPressedEvent = new U<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final U<Unit> rightPressedEvent = new U<>();

    @B5.a
    public BosCommonViewModel() {
    }

    public final void A() {
        this.closeEvent.r(Unit.f139888a);
    }

    public final void B() {
        this.hideEvent.r(Unit.f139888a);
    }

    public final void C() {
        this.leftPressedEvent.r(Unit.f139888a);
    }

    public final void D() {
        this.rightPressedEvent.r(Unit.f139888a);
    }

    @NotNull
    public final U<Unit> w() {
        return this.closeEvent;
    }

    @NotNull
    public final U<Unit> x() {
        return this.hideEvent;
    }

    @NotNull
    public final U<Unit> y() {
        return this.leftPressedEvent;
    }

    @NotNull
    public final U<Unit> z() {
        return this.rightPressedEvent;
    }
}
