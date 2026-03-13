package com.btckorea.bithumb.native_.domain.model.order;

import java.math.BigDecimal;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/btckorea/bithumb/native_/domain/model/order/BaseOrderDataBehavior;", "", "getMinFee", "Ljava/math/BigDecimal;", "getFeeRate", "minOrderAmtString", "", "minOrderAmt", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BaseOrderDataBehavior {
    @NotNull
    BigDecimal getFeeRate();

    @NotNull
    BigDecimal getMinFee();

    @NotNull
    BigDecimal minOrderAmt();

    @NotNull
    String minOrderAmtString();
}
