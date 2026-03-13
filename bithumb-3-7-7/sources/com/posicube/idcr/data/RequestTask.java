package com.posicube.idcr.data;

/* JADX INFO: loaded from: classes4.dex */
public class RequestTask {
    private ScanConfig scanConfig;
    private long timeout = 30000;
    private long requestTime = System.currentTimeMillis();
    private Callbacks callbacks = null;
    private boolean clearBuffer = false;
    private FrameConfig frameConfig = new FrameConfig();

    private interface CallbackInterface {
        void onAfterProcess();

        void onBeforeProcess();
    }

    public static class Callbacks implements CallbackInterface {
        @Override // com.posicube.idcr.data.RequestTask.CallbackInterface
        public void onAfterProcess() {
        }

        @Override // com.posicube.idcr.data.RequestTask.CallbackInterface
        public void onBeforeProcess() {
        }
    }

    public RequestTask(ScanConfig scanConfig) {
        this.scanConfig = null;
        this.scanConfig = scanConfig;
    }

    public Callbacks getCallbacks() {
        return this.callbacks;
    }

    public FrameConfig getFrameConfig() {
        return this.frameConfig;
    }

    public long getRequestTime() {
        return this.requestTime;
    }

    public ScanConfig getScanConfig() {
        return this.scanConfig;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public boolean isClearBuffer() {
        return this.clearBuffer;
    }

    public void setCallbacks(Callbacks callbacks) {
        this.callbacks = callbacks;
    }

    public void setClearBuffer(boolean z7) {
        this.clearBuffer = z7;
    }

    public void setFrameConfig(FrameConfig frameConfig) {
        this.frameConfig = frameConfig;
    }

    public void setRequestTime(long j7) {
        this.requestTime = j7;
    }

    public void setScanConfig(ScanConfig scanConfig) {
        this.scanConfig = scanConfig;
    }

    public void setTimeout(long j7) {
        this.timeout = j7;
    }
}
