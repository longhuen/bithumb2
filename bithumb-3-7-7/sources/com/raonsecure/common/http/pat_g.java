package com.raonsecure.common.http;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
class pat_g extends Thread {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f122117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f122118f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f122119r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final /* synthetic */ Context f122120t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ Handler f122121x;

    pat_g(Context context, String str, String str2, String str3, Handler handler) {
        this.f122120t = context;
        this.f122119r = str;
        this.f122118f = str2;
        this.f122117e = str3;
        this.f122121x = handler;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        Bundle bundleResponseToSync = RaonHttpRequest.responseToSync(this.f122120t, this.f122119r, this.f122118f, this.f122117e);
        Message message = new Message();
        message.setData(bundleResponseToSync);
        this.f122121x.sendMessage(message);
    }
}
