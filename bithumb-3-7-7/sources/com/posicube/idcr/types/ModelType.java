package com.posicube.idcr.types;

/* JADX INFO: loaded from: classes4.dex */
public enum ModelType {
    RD(0),
    TD(1),
    TR(2),
    FD(3),
    FKD(4),
    TD_SUB1(5),
    TD_SUB2(6),
    TR_SUB1(7),
    TR_SUB2(8),
    TD_SUB3(9),
    TR_SUB3(10),
    TD_SUB4(11),
    TR_SUB4(12);

    private int value;

    ModelType(int i7) {
        this.value = i7;
    }

    public int value() {
        return this.value;
    }

    public static ModelType valueOf(int i7) {
        for (ModelType modelType : values()) {
            if (modelType.value() == i7) {
                return modelType;
            }
        }
        throw new IllegalArgumentException();
    }
}
