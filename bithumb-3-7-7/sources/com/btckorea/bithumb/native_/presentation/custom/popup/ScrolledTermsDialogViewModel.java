package com.btckorea.bithumb.native_.presentation.custom.popup;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/btckorea/bithumb/native_/presentation/custom/popup/ScrolledTermsDialogViewModel;", "Lcom/btckorea/bithumb/native_/y;", "<init>", "()V", "", "end", "", "U", "(Z)V", "Lcom/btckorea/bithumb/native_/utils/v0;", "t", "Lcom/btckorea/bithumb/native_/utils/v0;", "T", "()Lcom/btckorea/bithumb/native_/utils/v0;", "isScrollEnd", "app_release"}, k = 1, mv = {2, 0, 0})
@dagger.hilt.android.lifecycle.b
public final class ScrolledTermsDialogViewModel extends com.btckorea.bithumb.native_.y {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.btckorea.bithumb.native_.utils.v0<Boolean> isScrollEnd = new com.btckorea.bithumb.native_.utils.v0<>(Boolean.FALSE);

    @B5.a
    public ScrolledTermsDialogViewModel() {
    }

    @NotNull
    public final com.btckorea.bithumb.native_.utils.v0<Boolean> T() {
        return this.isScrollEnd;
    }

    public final void U(boolean end) {
        this.isScrollEnd.r(Boolean.valueOf(end));
    }
}
