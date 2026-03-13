package com.btckorea.bithumb._speciallaw.model.noti;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/btckorea/bithumb/_speciallaw/model/noti/TypeCd;", "", "<init>", "()V", TypeCd.FAVORITE_INCREASE, "", TypeCd.FAVORITE_DECREASE, TypeCd.ASSET_INCREASE, TypeCd.ASSET_DECREASE, "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypeCd {

    @NotNull
    public static final String ASSET_DECREASE = "ASSET_DECREASE";

    @NotNull
    public static final String ASSET_INCREASE = "ASSET_INCREASE";

    @NotNull
    public static final String FAVORITE_DECREASE = "FAVORITE_DECREASE";

    @NotNull
    public static final String FAVORITE_INCREASE = "FAVORITE_INCREASE";

    @NotNull
    public static final TypeCd INSTANCE = new TypeCd();

    private TypeCd() {
    }
}
