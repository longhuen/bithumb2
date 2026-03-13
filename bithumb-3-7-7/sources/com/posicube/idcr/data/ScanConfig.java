package com.posicube.idcr.data;

import com.posicube.idcr.c;
import com.posicube.idcr.types.BufferType;
import com.posicube.idcr.types.EdgeType;
import com.posicube.idcr.types.ScannerType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ScanConfig {
    public long handle = 0;
    public ScannerType scannerType = ScannerType.ID;
    public EdgeType edgeType = EdgeType.CARD;
    public byte[] imageBuffer = null;
    public int width = 0;
    public int height = 0;
    public BufferType bufferType = BufferType.JPG;
    public boolean continuous = false;
    public boolean releaseIfDone = false;
    public List<ExtraOptions> extraOptionsList = new ArrayList();
    public int outputImageQuality = 95;

    public void addExtraOption(ExtraOptions extraOptions) {
        for (int i7 = 0; i7 < this.extraOptionsList.size(); i7++) {
            if (this.extraOptionsList.get(i7).name.equalsIgnoreCase(extraOptions.name)) {
                return;
            }
        }
        this.extraOptionsList.add(extraOptions);
    }

    public void clearBuffer() {
        byte[] bArr = this.imageBuffer;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            this.imageBuffer = null;
        }
    }

    public void clearExtraOptions() {
        this.extraOptionsList.clear();
    }

    public void set(byte[] bArr, int i7, int i8, BufferType bufferType, boolean z7, boolean z8) {
        this.imageBuffer = bArr;
        this.width = i7;
        this.height = i8;
        this.bufferType = bufferType;
        this.continuous = z7;
        this.releaseIfDone = z8;
    }

    public void setBuffer(String str) {
        this.imageBuffer = c.d(str);
        this.width = 0;
        this.height = 0;
        this.bufferType = BufferType.JPG;
    }

    public void setEdgeType(EdgeType edgeType) {
        this.edgeType = edgeType;
    }
}
