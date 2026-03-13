package com.posicube.face.core;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    SUCCESS(0),
    INITIALIZATION_FAILED(1),
    INVALID_DATA_PATH(2),
    INVALID_PARAMETERS(3),
    EMPTY_INPUT_IMAGE(4),
    NOT_FOUND_FACE(5),
    FAILED_TO_GET_ALIGNED_FACE(6),
    FAILED_TO_WRITE_OUTPUT(7),
    EXCEED_ANGLE_THRESHOLD(8);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f118335a;

    c(int i7) {
        this.f118335a = i7;
    }

    public int a() {
        return this.f118335a;
    }
}
