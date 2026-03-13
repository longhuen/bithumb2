package com.posicube.idcr.types;

/* JADX INFO: loaded from: classes4.dex */
public enum BufferType {
    BGR(0),
    BGRA(1),
    RGB(2),
    RGBA(3),
    NV21(4),
    NV12(5),
    JPG(16),
    PNG(17);

    private int value;

    BufferType(int i7) {
        this.value = i7;
    }

    public int value() {
        return this.value;
    }

    public static BufferType valueOf(int i7) {
        for (BufferType bufferType : values()) {
            if (bufferType.value() == i7) {
                return bufferType;
            }
        }
        throw new IllegalArgumentException();
    }
}
