package com.btckorea.bithumb.native_.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class P extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Drawable f86481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f86483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f86484d;

    public P(@Nullable Drawable drawable, int i7, int i8, int i9) {
        this.f86481a = drawable;
        this.f86482b = i7;
        this.f86483c = i8;
        this.f86484d = i9;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NotNull Canvas canvas, @Nullable CharSequence charSequence, int i7, int i8, float f7, int i9, int i10, int i11, @NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        canvas.translate(f7 + this.f86484d, (((i11 - i9) - this.f86483c) / 2) + i9);
        Drawable drawable = this.f86481a;
        if (drawable != null) {
            drawable.setBounds(0, 0, this.f86482b, this.f86483c);
        }
        Drawable drawable2 = this.f86481a;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NotNull Paint paint, @Nullable CharSequence charSequence, int i7, int i8, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return this.f86482b + (this.f86484d * 2);
    }
}
