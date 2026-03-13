package com.posicube.idcr.types;

import com.btckorea.bithumb.native_.presentation.members.ocr.Step23NewOCRActivity;

/* JADX INFO: loaded from: classes4.dex */
public enum ScannerType {
    ID(0, Step23NewOCRActivity.f75581I4),
    PASSPORT(1, "passport"),
    RESIDENCE(2, "alien"),
    RESIDENCE_BACK(3, "alienb"),
    FAKE_DETECTION(4),
    GIRO(5, "giro"),
    CAPTURE(6, "capture"),
    BARCODE(7, "barcode"),
    DOCUMENT(8),
    CREDIT(9, "credit"),
    ID_EXPANSION(10, "idcard_ex"),
    VID(11, "vid"),
    VIETNAM_ID(12, "viet_id"),
    ACCOUNT(13, "account"),
    DRIVER_BACK(14, "driver_back"),
    ESIM(15, "esim"),
    WELFARE(16, "welfare");

    private String scannerName;
    private int value;

    ScannerType(int i7) {
        this.value = i7;
        this.scannerName = null;
    }

    public static ScannerType fromName(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException();
        }
        for (ScannerType scannerType : values()) {
            if (str.equalsIgnoreCase(scannerType.getScannerName())) {
                return scannerType;
            }
        }
        throw new IllegalArgumentException();
    }

    public String getScannerName() {
        return this.scannerName;
    }

    public int value() {
        return this.value;
    }

    public static ScannerType valueOf(int i7) {
        for (ScannerType scannerType : values()) {
            if (scannerType.value() == i7) {
                return scannerType;
            }
        }
        throw new IllegalArgumentException();
    }

    ScannerType(int i7, String str) {
        this.value = i7;
        this.scannerName = str;
    }
}
