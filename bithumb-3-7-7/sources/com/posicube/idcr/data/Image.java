package com.posicube.idcr.data;

import com.posicube.idcr.types.BufferType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class Image {
    byte[] buffer;
    int height;
    BufferType type;
    int width;

    public Image(int i7, int i8, byte[] bArr, BufferType bufferType) {
        this.width = i7;
        this.height = i8;
        this.buffer = bArr;
        this.type = bufferType;
    }

    public void clear() {
        byte[] bArr = this.buffer;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        this.width = 0;
        this.height = 0;
        this.type = null;
        this.buffer = null;
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    public int getHeight() {
        return this.height;
    }

    public BufferType getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }
}
