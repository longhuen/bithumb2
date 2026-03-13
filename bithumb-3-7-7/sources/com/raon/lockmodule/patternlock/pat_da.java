package com.raon.lockmodule.patternlock;

import android.graphics.Rect;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.e0;
import androidx.customview.widget.a;
import com.raon.lockmodule.g.pat_ob;
import com.raonsecure.common.logger.OnePassLogger;
import h3.C6995a;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class pat_da extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<Integer, pat_la> f121986i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ PatternView f121987o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f121988q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pat_da(PatternView patternView, View view) {
        super(view);
        this.f121987o = patternView;
        this.f121988q = new Rect();
        this.f121986i = new HashMap<>();
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    private /* synthetic */ boolean m477H(int i7) {
        if (i7 != Integer.MIN_VALUE) {
            int i8 = i7 - 1;
            int i9 = i8 / this.f121987o.mColumnCount;
            if (!this.f121987o.mPatternDrawLookup[i9][i8 % this.f121987o.mColumnCount]) {
                return true;
            }
        }
        return false;
    }

    boolean M(int i7) {
        invalidateVirtualView(i7);
        sendEventForVirtualView(i7, 1);
        return true;
    }

    @Override // androidx.customview.widget.a
    protected int getVirtualViewAt(float f7, float f8) {
        return H(f7, f8);
    }

    @Override // androidx.customview.widget.a
    protected void getVisibleVirtualViews(List<Integer> list) {
        if (this.f121987o.mPatternInProgress) {
            for (int i7 = 1; i7 < (this.f121987o.mRowCount * this.f121987o.mColumnCount) + 1; i7++) {
                if (!this.f121986i.containsKey(Integer.valueOf(i7))) {
                    this.f121986i.put(Integer.valueOf(i7), new pat_la(this, m476H(i7)));
                }
                list.add(Integer.valueOf(i7));
            }
        }
    }

    @Override // androidx.customview.widget.a
    protected boolean onPerformActionForVirtualView(int i7, int i8, Bundle bundle) {
        if (i8 != 16) {
            return false;
        }
        return M(i7);
    }

    @Override // androidx.core.view.C1748a
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        if (this.f121987o.mPatternInProgress) {
            return;
        }
        if (this.f121987o.isStarted) {
            this.f121987o.isStarted = false;
        } else {
            accessibilityEvent.setContentDescription(this.f121987o.getContext().getText(this.f121987o.getResourceId(pat_ob.H("9\u00068\u001b$\u0015"), C6995a.a("d\u007fK{pTdj`\u007fqyzTuyqj"))));
        }
    }

    @Override // androidx.customview.widget.a
    protected void onPopulateEventForVirtualView(int i7, AccessibilityEvent accessibilityEvent) {
        if (this.f121986i.containsKey(Integer.valueOf(i7))) {
            accessibilityEvent.getText().add(this.f121986i.get(Integer.valueOf(i7)).f122001o);
        }
    }

    @Override // androidx.customview.widget.a
    protected void onPopulateNodeForVirtualView(int i7, e0 e0Var) {
        e0Var.d2(m476H(i7));
        e0Var.o1(m476H(i7));
        if (this.f121987o.mPatternInProgress) {
            e0Var.w1(true);
            if (m477H(i7)) {
                e0Var.b(e0.a.f19393j);
                e0Var.k1(m477H(i7));
            }
        }
        e0Var.d1(H(i7));
    }

    private /* synthetic */ Rect H(int i7) {
        int i8 = i7 - 1;
        Rect rect = this.f121988q;
        int i9 = i8 / this.f121987o.mColumnCount;
        float centerXForColumn = this.f121987o.getCenterXForColumn(i8 % this.f121987o.mColumnCount);
        float centerYForRow = this.f121987o.getCenterYForRow(i9);
        float f7 = this.f121987o.mSquareHeight * this.f121987o.mHitFactor * 0.5f;
        float f8 = this.f121987o.mSquareWidth * this.f121987o.mHitFactor * 0.5f;
        rect.left = (int) (centerXForColumn - f8);
        rect.right = (int) (centerXForColumn + f8);
        rect.top = (int) (centerYForRow - f7);
        rect.bottom = (int) (centerYForRow + f7);
        return rect;
    }

    private /* synthetic */ boolean H() {
        return (Settings.Secure.getInt(this.f121987o.getContext().getContentResolver(), C6995a.a("g{qj\u007fTdjgxcdfo"), 0) != 0) || (this.f121987o.mAudioManager != null && (this.f121987o.mAudioManager.isWiredHeadsetOn() || this.f121987o.mAudioManager.isBluetoothA2dpOn()));
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    private /* synthetic */ CharSequence m476H(int i7) {
        this.f121987o.getResources();
        return "";
    }

    private /* synthetic */ int H(float f7, float f8) {
        int columnHit;
        int rowHit = this.f121987o.getRowHit(f8);
        if (rowHit < 0 || (columnHit = this.f121987o.getColumnHit(f7)) < 0) {
            return Integer.MIN_VALUE;
        }
        boolean z7 = this.f121987o.mPatternDrawLookup[rowHit][columnHit];
        int i7 = z7 ? (rowHit * this.f121987o.mColumnCount) + columnHit + 1 : Integer.MIN_VALUE;
        OnePassLogger.i("PatternView", pat_ob.H("-\u0017>$#\u0000>\u0007+\u001e\u001c\u001b/\u0005\u0003\u0016\f\u001d8:#\u0006"), f7 + C6995a.a("'") + f8 + pat_ob.H("[jOtR") + i7 + C6995a.a("jbj}g46") + z7);
        return i7;
    }
}
