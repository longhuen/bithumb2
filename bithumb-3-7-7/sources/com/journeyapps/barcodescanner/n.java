package com.journeyapps.barcodescanner;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f106401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WindowManager f106402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OrientationEventListener f106403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f106404d;

    class a extends OrientationEventListener {
        a(Context context, int i7) {
            super(context, i7);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i7) {
            int rotation;
            WindowManager windowManager = n.this.f106402b;
            m mVar = n.this.f106404d;
            if (n.this.f106402b == null || mVar == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == n.this.f106401a) {
                return;
            }
            n.this.f106401a = rotation;
            mVar.a(rotation);
        }
    }

    public void e(Context context, m mVar) {
        f();
        Context applicationContext = context.getApplicationContext();
        this.f106404d = mVar;
        this.f106402b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.f106403c = aVar;
        aVar.enable();
        this.f106401a = this.f106402b.getDefaultDisplay().getRotation();
    }

    public void f() {
        OrientationEventListener orientationEventListener = this.f106403c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f106403c = null;
        this.f106402b = null;
        this.f106404d = null;
    }
}
