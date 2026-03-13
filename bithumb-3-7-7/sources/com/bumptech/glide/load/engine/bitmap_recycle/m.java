package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
interface m {
    String a(Bitmap bitmap);

    String b(int i7, int i8, Bitmap.Config config);

    int c(Bitmap bitmap);

    void d(Bitmap bitmap);

    @P
    Bitmap f(int i7, int i8, Bitmap.Config config);

    @P
    Bitmap removeLast();
}
