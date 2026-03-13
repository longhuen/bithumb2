package com.posicube.idcr.data;

import com.posicube.a;
import com.posicube.idcr.types.GpuPolicy;
import com.posicube.idcr.types.ScannerType;

/* JADX INFO: loaded from: classes4.dex */
public class EngineConfig {
    protected static final long DEFAULT_MODEL_SIZE = a.f118313e * 2;
    protected static final int[] DEFAULT_GPU_IDS = {0};
    protected static final GpuPolicy DEFAULT_GPU_POLICY = GpuPolicy.MEM_LARGEST;
    public ScannerType scannerType = ScannerType.ID;

    @Deprecated
    public ScannerType idcrScannerType = null;
    public int threadNum = 8;
    public Object verification = null;
    public String licenseKey = "";
    public long expectedModelSize = DEFAULT_MODEL_SIZE;
    public int[] availableGpuIds = DEFAULT_GPU_IDS;
    public GpuPolicy gpuPolicy = DEFAULT_GPU_POLICY;

    public ScannerType getScannerType() {
        ScannerType scannerType = this.idcrScannerType;
        return scannerType != null ? scannerType : this.scannerType;
    }

    public void setScannerType(ScannerType scannerType) {
        this.scannerType = scannerType;
        this.idcrScannerType = scannerType;
    }
}
