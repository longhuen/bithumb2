package com.scichart.drawing.utility;

import android.graphics.PointF;
import android.graphics.RectF;
import com.scichart.core.common.Size;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f125997a;

    public c(RectF rectF) {
        this.f125997a = rectF;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(android.graphics.PointF r20, android.graphics.PointF r21, byte r22, byte r23) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 1
            if (r22 != 0) goto Lc
            if (r23 != 0) goto Lc
            return r3
        Lc:
            float r4 = r1.x
            double r4 = (double) r4
            float r6 = r1.y
            double r6 = (double) r6
            float r8 = r2.x
            double r8 = (double) r8
            float r10 = r2.y
            double r10 = (double) r10
            r12 = r22
            r13 = r23
        L1c:
            r14 = r12 | r13
            if (r14 != 0) goto L21
            goto L26
        L21:
            r14 = r12 & r13
            if (r14 == 0) goto L27
            r3 = 0
        L26:
            return r3
        L27:
            if (r12 == 0) goto L2b
            r14 = r12
            goto L2c
        L2b:
            r14 = r13
        L2c:
            r15 = r14 & 8
            if (r15 == 0) goto L45
            double r15 = r8 - r4
            android.graphics.RectF r3 = r0.f125997a
            float r3 = r3.top
            double r1 = (double) r3
            double r1 = r1 - r6
            double r15 = r15 * r1
            double r1 = r10 - r6
            double r15 = r15 / r1
            double r15 = r15 + r4
            double r1 = (double) r3
            r22 = r12
            r23 = r13
        L43:
            r12 = r15
            goto L85
        L45:
            r1 = r14 & 4
            if (r1 == 0) goto L5e
            double r1 = r8 - r4
            android.graphics.RectF r3 = r0.f125997a
            float r3 = r3.bottom
            r22 = r12
            r23 = r13
            double r12 = (double) r3
            double r12 = r12 - r6
            double r1 = r1 * r12
            double r12 = r10 - r6
            double r1 = r1 / r12
            double r15 = r4 + r1
            double r1 = (double) r3
            goto L43
        L5e:
            r22 = r12
            r23 = r13
            r1 = r14 & 2
            if (r1 == 0) goto L76
            double r1 = r10 - r6
            android.graphics.RectF r3 = r0.f125997a
            float r3 = r3.right
        L6c:
            double r12 = (double) r3
            double r12 = r12 - r4
            double r1 = r1 * r12
            double r12 = r8 - r4
            double r1 = r1 / r12
            double r1 = r1 + r6
            double r12 = (double) r3
            goto L85
        L76:
            r1 = r14 & 1
            if (r1 == 0) goto L81
            double r1 = r10 - r6
            android.graphics.RectF r3 = r0.f125997a
            float r3 = r3.left
            goto L6c
        L81:
            r15 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r1 = r15
            r12 = r1
        L85:
            float r3 = (float) r12
            float r1 = (float) r1
            r2 = r22
            if (r14 != r2) goto L99
            r12 = r20
            r12.set(r3, r1)
            byte r1 = r0.c(r3, r1)
            r13 = r21
            r2 = r23
            goto La9
        L99:
            r12 = r20
            r13 = r21
            r13.set(r3, r1)
            byte r1 = r0.c(r3, r1)
            r17 = r2
            r2 = r1
            r1 = r17
        La9:
            r3 = 1
            r17 = r12
            r12 = r1
            r1 = r17
            r18 = r13
            r13 = r2
            r2 = r18
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scichart.drawing.utility.c.b(android.graphics.PointF, android.graphics.PointF, byte, byte):boolean");
    }

    public final boolean a(PointF pointF, PointF pointF2) {
        return b(pointF, pointF2, c(pointF.x, pointF.y), c(pointF2.x, pointF2.y));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final byte c(float r3, float r4) {
        /*
            r2 = this;
            android.graphics.RectF r0 = r2.f125997a
            float r1 = r0.left
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto Lb
            r3 = 1
        L9:
            byte r3 = (byte) r3
            goto L14
        Lb:
            float r1 = r0.right
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 <= 0) goto L13
            r3 = 2
            goto L9
        L13:
            r3 = 0
        L14:
            float r1 = r0.bottom
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1e
            r3 = r3 | 4
        L1c:
            byte r3 = (byte) r3
            goto L27
        L1e:
            float r0 = r0.top
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 >= 0) goto L27
            r3 = r3 | 8
            goto L1c
        L27:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scichart.drawing.utility.c.c(float, float):byte");
    }

    public c(Size size) {
        this(new RectF(0.0f, 0.0f, size.f125457a, size.f125458b));
    }
}
