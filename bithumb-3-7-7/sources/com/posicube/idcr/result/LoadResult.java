package com.posicube.idcr.result;

import com.posicube.idcr.types.ScannerType;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class LoadResult implements Cloneable {
    ResultCode code = ResultCode.ERR_EXPIRED;
    long handle = 0;
    ScannerType scannerType = ScannerType.ID;
    long time = 0;
    AtomicBoolean running = new AtomicBoolean(false);

    public ResultCode getCode() {
        return this.code;
    }

    public long getHandle() {
        return this.handle;
    }

    public AtomicBoolean getRunning() {
        return this.running;
    }

    public ScannerType getScannerType() {
        return this.scannerType;
    }

    public long getTime() {
        return this.time;
    }

    public synchronized boolean isRunning() {
        return this.running.get();
    }

    public void setCode(ResultCode resultCode) {
        this.code = resultCode;
    }

    public void setHandle(long j7) {
        this.handle = j7;
    }

    public void setRunning(AtomicBoolean atomicBoolean) {
        this.running = atomicBoolean;
    }

    public synchronized void setRunningState(boolean z7) {
        this.running.set(z7);
    }

    public void setTime(long j7) {
        this.time = j7;
    }

    public synchronized void toggleRunningState() {
        this.running.set(!r0.get());
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LoadResult m107clone() {
        LoadResult loadResult;
        try {
            loadResult = (LoadResult) super.clone();
        } catch (CloneNotSupportedException unused) {
            loadResult = new LoadResult();
        }
        loadResult.code = this.code;
        loadResult.handle = this.handle;
        loadResult.scannerType = this.scannerType;
        loadResult.time = this.time;
        loadResult.running = new AtomicBoolean(this.running.get());
        return loadResult;
    }
}
