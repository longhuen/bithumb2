package com.posicube.idcr.types;

import androidx.core.os.C1717i;
import com.posicube.idcr.types.ResultKeyType;

/* JADX INFO: loaded from: classes4.dex */
public enum CardType {
    UNKNOWN(0, C1717i.f18602b, false),
    ID(1, ResultKeyType.ID, "korId", true),
    DRIVER(2, ResultKeyType.DRIVER, "drvId", true),
    RESIDENCE(3, ResultKeyType.RESIDENCE, "residence", true),
    RESIDENCE_BACK(4, ResultKeyType.RESIDENCE_BACK, "residenceBack", true),
    PASSPORT(5, ResultKeyType.PASSPORT, "passport", true),
    GIRO(6, ResultKeyType.GIRO, "giro", false),
    CAPTURE(7, "capture", false),
    BARCODE(8, ResultKeyType.BARCODE, "barcode", false),
    DOCUMENT(9, "document", false),
    CREDIT(10, ResultKeyType.CREDIT, "credit", true),
    VID(11, ResultKeyType.VID, "veteranId", true),
    VIETNAM_ID(12, ResultKeyType.VIETNAM_ID, "vietnamId", true),
    ACCOUNT(13, ResultKeyType.ACCOUNT, "account", true),
    DRIVER_BACK(14, ResultKeyType.DRIVER_BACK, "driverBack", true),
    ESIM(15, ResultKeyType.ESIM, "esim", true),
    WELFARE_A(16, ResultKeyType.WELFARE, "welfareA", true),
    WELFARE_B(17, ResultKeyType.WELFARE, "welfareB", true);

    private ResultKeyType.ResultKey resultKey;
    private String uploadKey;
    private boolean uploadable;
    private int value;

    CardType(int i7) {
        this.value = i7;
        this.resultKey = null;
        this.uploadKey = null;
        this.uploadable = false;
    }

    public ResultKeyType.ResultKey getResultKey() {
        return this.resultKey;
    }

    public String getUploadKey() {
        return this.uploadKey;
    }

    public boolean isUploadable() {
        return this.uploadable;
    }

    public int value() {
        return this.value;
    }

    public static CardType valueOf(int i7) {
        for (CardType cardType : values()) {
            if (cardType.value() == i7) {
                return cardType;
            }
        }
        return UNKNOWN;
    }

    CardType(int i7, ResultKeyType.ResultKey resultKey) {
        this.value = i7;
        this.resultKey = resultKey;
        this.uploadKey = null;
        this.uploadable = false;
    }

    CardType(int i7, String str, boolean z7) {
        this.value = i7;
        this.resultKey = null;
        this.uploadKey = str;
        this.uploadable = z7;
    }

    CardType(int i7, ResultKeyType.ResultKey resultKey, String str, boolean z7) {
        this.value = i7;
        this.resultKey = resultKey;
        this.uploadKey = str;
        this.uploadable = z7;
    }
}
