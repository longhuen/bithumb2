package com.posicube.idcr.types;

/* JADX INFO: loaded from: classes4.dex */
public enum EdgeType {
    CARD(0),
    PASSPORT(1),
    A4(2);

    private int value;

    EdgeType(int i7) {
        this.value = i7;
    }

    public int value() {
        return this.value;
    }

    public static EdgeType valueOf(int i7) {
        for (EdgeType edgeType : values()) {
            if (edgeType.value() == i7) {
                return edgeType;
            }
        }
        throw new IllegalArgumentException();
    }
}
