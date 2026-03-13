package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
class SingleCircularProgressDrawable extends BaseSingleCircularProgressDrawable implements ShowBackgroundDrawable {
    private static final int LEVEL_MAX = 10000;
    private static final float START_ANGLE_MAX_DYNAMIC = 360.0f;
    private static final float START_ANGLE_MAX_NORMAL = 0.0f;
    private static final float SWEEP_ANGLE_MAX = 360.0f;
    private boolean mShowBackground;
    private final float mStartAngleMax;

    SingleCircularProgressDrawable(int i7) {
        if (i7 == 0) {
            this.mStartAngleMax = 0.0f;
        } else {
            if (i7 != 1) {
                throw new IllegalArgumentException(dc.m998(2054161927));
            }
            this.mStartAngleMax = 360.0f;
        }
    }

    @Override // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
        return this.mShowBackground;
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseSingleCircularProgressDrawable
    protected void onDrawRing(Canvas canvas, Paint paint) {
        int level = getLevel();
        if (level == 0) {
            return;
        }
        float f7 = level / 10000.0f;
        float f8 = this.mStartAngleMax * f7;
        float f9 = f7 * 360.0f;
        drawRing(canvas, paint, f8, f9);
        if (this.mShowBackground) {
            drawRing(canvas, paint, f8, f9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i7) {
        invalidateSelf();
        return true;
    }

    @Override // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean z7) {
        if (this.mShowBackground != z7) {
            this.mShowBackground = z7;
            invalidateSelf();
        }
    }
}
