package com.google.android.play.core.internal;

import com.btckorea.bithumb.native_.presentation.wallet.fragment.WalletHistoryDepositDetailFragment;
import java.io.File;

/* JADX INFO: renamed from: com.google.android.play.core.internal.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6430l0 {
    public static String a(File file) {
        if (!file.getName().endsWith(".apk")) {
            throw new IllegalArgumentException("Non-apk found in splits directory.");
        }
        String strReplaceFirst = file.getName().replaceFirst("(_\\d+)?\\.apk", "");
        return (strReplaceFirst.equals("base-master") || strReplaceFirst.equals("base-main")) ? "" : strReplaceFirst.startsWith("base-") ? strReplaceFirst.replace("base-", "config.") : strReplaceFirst.replace(WalletHistoryDepositDetailFragment.f84427V4, ".config.").replace(".config.master", "").replace(".config.main", "");
    }
}
