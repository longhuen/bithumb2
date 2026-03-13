package com.btckorea.bithumb.native_.domain.model.smartview;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/btckorea/bithumb/native_/domain/model/smartview/ISmartViewCoinPriceViewItem;", "", "coinType", "", "getCoinType", "()Ljava/lang/String;", "coinName", "getCoinName", "coinSymbol", "getCoinSymbol", "closePriceText", "getClosePriceText", "chgRateText", "getChgRateText", "chgRateTextColor", "", "getChgRateTextColor", "()I", "chgRateBackground", "getChgRateBackground", "playAnim", "", "getPlayAnim", "()Z", "playAnimTextColor", "getPlayAnimTextColor", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ISmartViewCoinPriceViewItem {
    int getChgRateBackground();

    @NotNull
    String getChgRateText();

    int getChgRateTextColor();

    @NotNull
    String getClosePriceText();

    @NotNull
    String getCoinName();

    @NotNull
    String getCoinSymbol();

    @NotNull
    String getCoinType();

    boolean getPlayAnim();

    int getPlayAnimTextColor();
}
