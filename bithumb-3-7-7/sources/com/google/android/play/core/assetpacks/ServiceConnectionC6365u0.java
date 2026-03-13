package com.google.android.play.core.assetpacks;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.play.core.internal.C6421h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class ServiceConnectionC6365u0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C6421h f100876a = new C6421h("ExtractionForegroundServiceConnection");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f100877b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f100878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.P
    private ExtractionForegroundService f100879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.P
    private Notification f100880g;

    ServiceConnectionC6365u0(Context context) {
        this.f100878e = context;
    }

    private final void d() {
        ArrayList arrayList;
        synchronized (this.f100877b) {
            arrayList = new ArrayList(this.f100877b);
            this.f100877b.clear();
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            try {
                ((com.google.android.play.core.internal.P0) arrayList.get(i7)).d2(new Bundle(), new Bundle());
            } catch (RemoteException unused) {
                this.f100876a.b("Could not resolve Play Store service state update callback.", new Object[0]);
            }
        }
    }

    final void a(Notification notification) {
        this.f100880g = notification;
    }

    final void b() {
        this.f100876a.a("Stopping foreground installation service.", new Object[0]);
        this.f100878e.unbindService(this);
        ExtractionForegroundService extractionForegroundService = this.f100879f;
        if (extractionForegroundService != null) {
            extractionForegroundService.a();
        }
        d();
    }

    final void c(com.google.android.play.core.internal.P0 p02) {
        synchronized (this.f100877b) {
            this.f100877b.add(p02);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f100876a.a("Starting foreground installation service.", new Object[0]);
        ExtractionForegroundService extractionForegroundService = ((BinderC6362t0) iBinder).f100867l;
        this.f100879f = extractionForegroundService;
        extractionForegroundService.startForeground(-1883842196, this.f100880g);
        d();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
