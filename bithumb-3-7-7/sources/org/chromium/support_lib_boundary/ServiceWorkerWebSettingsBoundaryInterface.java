package org.chromium.support_lib_boundary;

/* JADX INFO: loaded from: classes6.dex */
public interface ServiceWorkerWebSettingsBoundaryInterface {
    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkLoads();

    int getCacheMode();

    void setAllowContentAccess(boolean z7);

    void setAllowFileAccess(boolean z7);

    void setBlockNetworkLoads(boolean z7);

    void setCacheMode(int i7);
}
