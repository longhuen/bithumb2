package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.internal.C6421h;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.google.android.play.core.listener.d {
    public g(Context context) {
        super(new C6421h("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), context);
    }

    @Override // com.google.android.play.core.listener.d
    protected final void a(Context context, Intent intent) {
        if (!context.getPackageName().equals(intent.getStringExtra("package.name"))) {
            this.f101153a.a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
            return;
        }
        this.f101153a.a("List of extras in received intent:", new Object[0]);
        for (String str : intent.getExtras().keySet()) {
            this.f101153a.a("Key: %s; value: %s", str, intent.getExtras().get(str));
        }
        InstallState installStateG = InstallState.g(intent, this.f101153a);
        this.f101153a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", installStateG);
        g(installStateG);
    }
}
