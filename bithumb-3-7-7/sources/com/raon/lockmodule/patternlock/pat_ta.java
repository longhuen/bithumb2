package com.raon.lockmodule.patternlock;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.raon.lockmodule.g.pat_ob;

/* JADX INFO: loaded from: classes4.dex */
class pat_ta {
    private /* synthetic */ pat_ta() {
    }

    @TargetApi(23)
    public static void H(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.announceForAccessibility(charSequence);
            return;
        }
        Context context = view.getContext();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService(pat_ob.H("\u0013)\u0011/\u00019\u001b(\u001b&\u001b>\u000b"));
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(64);
            accessibilityEventObtain.setSource(view);
            accessibilityEventObtain.setClassName(view.getClass().getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            accessibilityEventObtain.setEnabled(view.isEnabled());
            accessibilityEventObtain.getText().add(charSequence);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }
}
