package com.scichart.charting.utility;

import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f124061e = ViewConfiguration.getDoubleTapTimeout() + 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f124062a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f124063b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f124064c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f124065d;

    public interface a {
        void k();
    }

    public p(a aVar) {
        this.f124065d = aVar;
    }

    private void b(long j7) {
        this.f124062a = j7;
        this.f124063b = false;
        this.f124064c = (byte) 0;
    }

    public boolean a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.f124062a != 0 && motionEvent.getEventTime() - this.f124062a <= f124061e) {
                return false;
            }
            b(motionEvent.getDownTime());
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked != 6) {
                return false;
            }
            if (motionEvent.getPointerCount() == 2) {
                this.f124064c = (byte) (this.f124064c + 1);
                return false;
            }
            this.f124062a = 0L;
            return false;
        }
        if (!this.f124063b) {
            this.f124063b = true;
            return false;
        }
        if (this.f124064c != 2 || motionEvent.getEventTime() - this.f124062a >= f124061e) {
            return false;
        }
        this.f124065d.k();
        this.f124062a = 0L;
        return true;
    }
}
