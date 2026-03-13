package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.android.installreferrer.commons.InstallReferrerCommons;
import com.google.android.finsky.externalreferrer.a;
import com.gun0912.tedpermission.TedPermissionActivity;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class InstallReferrerClientImpl extends InstallReferrerClient {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f36561e = "InstallReferrerClient";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f36562f = 80837300;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f36563g = "com.android.vending";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f36564h = "com.google.android.finsky.externalreferrer.GetInstallReferrerService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f36565i = "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36566a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f36567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.finsky.externalreferrer.a f36568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f36569d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ClientState {
        public static final int CLOSED = 3;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int DISCONNECTED = 0;
    }

    private final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InstallReferrerStateListener f36570a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InstallReferrerCommons.logVerbose(InstallReferrerClientImpl.f36561e, "Install Referrer service connected.");
            InstallReferrerClientImpl.this.f36568c = a.AbstractBinderC0848a.y(iBinder);
            InstallReferrerClientImpl.this.f36566a = 2;
            this.f36570a.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            InstallReferrerCommons.logWarn(InstallReferrerClientImpl.f36561e, "Install Referrer service disconnected.");
            InstallReferrerClientImpl.this.f36568c = null;
            InstallReferrerClientImpl.this.f36566a = 0;
            this.f36570a.onInstallReferrerServiceDisconnected();
        }

        private b(InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f36570a = installReferrerStateListener;
        }
    }

    public InstallReferrerClientImpl(Context context) {
        this.f36567b = context.getApplicationContext();
    }

    private boolean c() {
        return this.f36567b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= f36562f;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        this.f36566a = 3;
        if (this.f36569d != null) {
            InstallReferrerCommons.logVerbose(f36561e, "Unbinding from service.");
            this.f36567b.unbindService(this.f36569d);
            this.f36569d = null;
        }
        this.f36568c = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() throws RemoteException {
        if (!isReady()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString(TedPermissionActivity.f104516g1, this.f36567b.getPackageName());
        try {
            return new ReferrerDetails(this.f36568c.m(bundle));
        } catch (RemoteException e7) {
            InstallReferrerCommons.logWarn(f36561e, "RemoteException getting install referrer information");
            this.f36566a = 0;
            throw e7;
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        return (this.f36566a != 2 || this.f36568c == null || this.f36569d == null) ? false : true;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void startConnection(InstallReferrerStateListener installReferrerStateListener) {
        ServiceInfo serviceInfo;
        if (isReady()) {
            InstallReferrerCommons.logVerbose(f36561e, "Service connection is valid. No need to re-initialize.");
            installReferrerStateListener.onInstallReferrerSetupFinished(0);
            return;
        }
        int i7 = this.f36566a;
        if (i7 == 1) {
            InstallReferrerCommons.logWarn(f36561e, "Client is already in the process of connecting to the service.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i7 == 3) {
            InstallReferrerCommons.logWarn(f36561e, "Client was already closed and can't be reused. Please create another instance.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        InstallReferrerCommons.logVerbose(f36561e, "Starting install referrer service setup.");
        Intent intent = new Intent(f36565i);
        intent.setComponent(new ComponentName("com.android.vending", f36564h));
        List<ResolveInfo> listQueryIntentServices = this.f36567b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f36566a = 0;
            InstallReferrerCommons.logVerbose(f36561e, "Install Referrer service unavailable on device.");
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !c()) {
            InstallReferrerCommons.logWarn(f36561e, "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f36566a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        b bVar = new b(installReferrerStateListener);
        this.f36569d = bVar;
        try {
            if (this.f36567b.bindService(intent2, bVar, 1)) {
                InstallReferrerCommons.logVerbose(f36561e, "Service was bonded successfully.");
                return;
            }
            InstallReferrerCommons.logWarn(f36561e, "Connection to service is blocked.");
            this.f36566a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(1);
        } catch (SecurityException unused) {
            InstallReferrerCommons.logWarn(f36561e, "No permission to connect to service.");
            this.f36566a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(4);
        }
    }
}
