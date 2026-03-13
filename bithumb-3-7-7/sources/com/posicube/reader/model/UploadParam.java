package com.posicube.reader.model;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class UploadParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f121570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f121571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f121572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f121573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f121574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f121575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f121576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f121577h;

    public Bitmap getCropImage() {
        return this.f121570a;
    }

    public Bitmap getFullFrameImage() {
        return this.f121572c;
    }

    public byte[] getInfoJson() {
        return this.f121574e;
    }

    public Bitmap getMaskedCropImage() {
        return this.f121571b;
    }

    public Bitmap getPhotoImage() {
        return this.f121573d;
    }

    public boolean isEncFlag() {
        return this.f121576g;
    }

    public boolean isFdFlag() {
        return this.f121575f;
    }

    public boolean isWebManFlag() {
        return this.f121577h;
    }

    public void setCropImage(Bitmap bitmap) {
        this.f121570a = bitmap;
    }

    public void setEncFlag(boolean z7) {
        this.f121576g = z7;
    }

    public void setFdFlag(boolean z7) {
        this.f121575f = z7;
    }

    public void setFullFrameImage(Bitmap bitmap) {
        this.f121572c = bitmap;
    }

    public void setInfoJson(byte[] bArr) {
        this.f121574e = bArr;
    }

    public void setMaskedCropImage(Bitmap bitmap) {
        this.f121571b = bitmap;
    }

    public void setPhotoImage(Bitmap bitmap) {
        this.f121573d = bitmap;
    }

    public void setWebManFlag(boolean z7) {
        this.f121577h = z7;
    }
}
