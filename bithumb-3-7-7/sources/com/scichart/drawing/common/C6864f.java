package com.scichart.drawing.common;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.Objects;

/* JADX INFO: renamed from: com.scichart.drawing.common.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6864f extends H {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C6864f f125808e = new C6864f(16.0f, -16777216);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f125809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f125810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f125811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f125812d;

    public C6864f(Typeface typeface, float f7, int i7, boolean z7) {
        this.f125809a = typeface;
        this.f125810b = f7;
        this.f125811c = i7;
        this.f125812d = z7;
    }

    @Override // com.scichart.drawing.common.H
    public boolean a() {
        return com.scichart.drawing.utility.d.a(this.f125811c) > 0;
    }

    public void b(Paint paint) {
        paint.setTypeface(this.f125809a);
        paint.setColor(this.f125811c);
        paint.setTextSize(this.f125810b);
        paint.setAntiAlias(this.f125812d);
    }

    public void c(TextView textView) {
        textView.setTextSize(0, this.f125810b);
        textView.setTextColor(this.f125811c);
        textView.setTypeface(this.f125809a);
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setAntiAlias(this.f125812d);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6864f c6864f = (C6864f) obj;
        return Float.compare(c6864f.f125810b, this.f125810b) == 0 && this.f125811c == c6864f.f125811c && this.f125812d == c6864f.f125812d && this.f125809a.equals(c6864f.f125809a);
    }

    public int hashCode() {
        return Objects.hash(this.f125809a, Float.valueOf(this.f125810b), Integer.valueOf(this.f125811c), Boolean.valueOf(this.f125812d));
    }

    public C6864f(float f7, int i7) {
        this(Typeface.DEFAULT, f7, i7, true);
    }
}
