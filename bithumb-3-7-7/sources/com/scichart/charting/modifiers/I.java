package com.scichart.charting.modifiers;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes5.dex */
public final class I {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f123672a;

        static {
            int[] iArr = new int[z.values().length];
            f123672a = iArr;
            try {
                iArr[z.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f123672a[z.Top.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f123672a[z.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f123672a[z.Bottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f123672a[z.TopLeft.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f123672a[z.TopRight.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f123672a[z.BottomRight.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f123672a[z.BottomLeft.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static PointF a(float f7, float f8, float f9, float f10) {
        return new PointF((f7 + f9) / 2.0f, (f8 + f10) / 2.0f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void b(PointF pointF, com.scichart.charting.utility.g gVar, PointF pointF2, z zVar, float f7) {
        float fB;
        float fB2;
        if (pointF2 == null) {
            fB = gVar.b(f7);
            int i7 = a.f123672a[zVar.ordinal()];
            fB2 = 0.0f;
            switch (i7) {
                case 1:
                    fB = -fB;
                    fB2 = fB;
                    fB = 0.0f;
                    break;
                case 2:
                    fB = -fB;
                    break;
                case 3:
                    fB2 = fB;
                    fB = 0.0f;
                    break;
                case 4:
                    break;
                case 5:
                    fB2 = -fB;
                    fB = fB2;
                    break;
                case 6:
                    fB2 = fB;
                    fB = -fB;
                    break;
                case 7:
                    fB2 = fB;
                    break;
                case 8:
                    fB2 = -fB;
                    break;
                default:
                    fB = 0.0f;
                    break;
            }
        } else {
            fB2 = gVar.b(pointF2.x);
            fB = gVar.b(pointF2.y);
        }
        pointF.x += fB2;
        pointF.y += fB;
    }
}
