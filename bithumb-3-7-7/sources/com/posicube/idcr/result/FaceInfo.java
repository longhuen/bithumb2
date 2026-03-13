package com.posicube.idcr.result;

import com.posicube.idcr.data.Rect;

/* JADX INFO: loaded from: classes4.dex */
public class FaceInfo {
    Rect bbox;
    float score;
    boolean valid;

    public FaceInfo() {
        this.valid = false;
        this.score = 0.0f;
        this.bbox = new Rect();
    }

    public float getScore() {
        return this.score;
    }

    public boolean isValid() {
        return this.valid;
    }

    public FaceInfo(boolean z7, float f7, Rect rect) {
        this.valid = z7;
        this.score = f7;
        this.bbox = rect;
    }
}
