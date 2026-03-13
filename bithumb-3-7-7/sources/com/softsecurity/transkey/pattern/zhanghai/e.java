package com.softsecurity.transkey.pattern.zhanghai;

import android.graphics.Rect;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.e0;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class e extends androidx.customview.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<Integer, l> f127031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f127032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f127033c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, View view) {
        super(view);
        this.f127032b = bVar;
        this.f127033c = new Rect();
        this.f127031a = new HashMap<>();
    }

    private /* synthetic */ boolean t(int i7) {
        if (i7 != Integer.MIN_VALUE) {
            int i8 = i7 - 1;
            int i9 = i8 / this.f127032b.f126969c;
            if (!this.f127032b.f126990x[i9][i8 % this.f127032b.f126969c]) {
                return true;
            }
        }
        return false;
    }

    private /* synthetic */ int u(float f7, float f8) {
        int iZ;
        int iO = this.f127032b.o(f8);
        if (iO < 0 || (iZ = this.f127032b.z(f7)) < 0) {
            return Integer.MIN_VALUE;
        }
        boolean z7 = this.f127032b.f126990x[iO][iZ];
        int i7 = (iO * this.f127032b.f126969c) + iZ + 1;
        if (z7) {
            return i7;
        }
        return Integer.MIN_VALUE;
    }

    private /* synthetic */ Rect v(int i7) {
        int i8 = i7 - 1;
        Rect rect = this.f127033c;
        int i9 = i8 / this.f127032b.f126969c;
        float fL = this.f127032b.l(i8 % this.f127032b.f126969c);
        float fW = this.f127032b.w(i9);
        float f7 = this.f127032b.f126992z * this.f127032b.f126976j * 0.5f;
        float f8 = this.f127032b.f126965M * this.f127032b.f126976j * 0.5f;
        rect.left = (int) (fL - f8);
        rect.right = (int) (fL + f8);
        rect.top = (int) (fW - f7);
        rect.bottom = (int) (fW + f7);
        return rect;
    }

    private /* synthetic */ boolean x() {
        return (Settings.Secure.getInt(this.f127032b.getContext().getContentResolver(), com.softsecurity.transkey.util.c.c("R,D=J\u0003Q=R/V3S8"), 0) != 0) || (this.f127032b.f126959G != null && (this.f127032b.f126959G.isWiredHeadsetOn() || this.f127032b.f126959G.isBluetoothA2dpOn()));
    }

    @Override // androidx.customview.widget.a
    protected int getVirtualViewAt(float f7, float f8) {
        return u(f7, f8);
    }

    @Override // androidx.customview.widget.a
    protected void getVisibleVirtualViews(List<Integer> list) {
        if (this.f127032b.f126966N) {
            for (int i7 = 1; i7 < (this.f127032b.f126956D * this.f127032b.f126969c) + 1; i7++) {
                if (!this.f127031a.containsKey(Integer.valueOf(i7))) {
                    this.f127031a.put(Integer.valueOf(i7), new l(this, w(i7)));
                }
                list.add(Integer.valueOf(i7));
            }
        }
    }

    @Override // androidx.customview.widget.a, androidx.core.view.C1748a
    public void onInitializeAccessibilityNodeInfo(View view, e0 e0Var) {
        super.onInitializeAccessibilityNodeInfo(view, e0Var);
        e0Var.V0(e0.a.f19393j);
    }

    @Override // androidx.customview.widget.a
    protected boolean onPerformActionForVirtualView(int i7, int i8, Bundle bundle) {
        if (i8 != 16) {
            return false;
        }
        return y(i7);
    }

    @Override // androidx.core.view.C1748a
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        if (this.f127032b.f126966N) {
            return;
        }
        accessibilityEvent.setContentDescription(com.softsecurity.transkey.util.f.a("퍑텲윽f궁맪닭f외얫쟼늎늝"));
    }

    @Override // androidx.customview.widget.a
    protected void onPopulateEventForVirtualView(int i7, AccessibilityEvent accessibilityEvent) {
        if (this.f127031a.containsKey(Integer.valueOf(i7))) {
            accessibilityEvent.getText().add(this.f127031a.get(Integer.valueOf(i7)).f127056a);
        }
    }

    @Override // androidx.customview.widget.a
    protected void onPopulateNodeForVirtualView(int i7, e0 e0Var) {
        e0Var.d2(w(i7));
        e0Var.o1(w(i7));
        if (this.f127032b.f126966N) {
            e0Var.w1(true);
            if (t(i7)) {
                e0Var.b(e0.a.f19393j);
                e0Var.k1(t(i7));
            }
        }
        e0Var.d1(v(i7));
    }

    public CharSequence w(int i7) {
        String str;
        StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a(":#\u0015*Y"));
        if (this.f127032b.f126957E) {
            str = i7 + com.softsecurity.transkey.util.c.c("벩|");
        } else {
            str = "";
        }
        sbInsert.append(str);
        sbInsert.append(com.softsecurity.transkey.util.f.a("f췭걆둑"));
        return sbInsert.toString();
    }

    boolean y(int i7) {
        invalidateVirtualView(i7);
        sendEventForVirtualView(i7, 1);
        return true;
    }
}
