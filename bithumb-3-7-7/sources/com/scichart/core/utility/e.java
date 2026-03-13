package com.scichart.core.utility;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f125556a = new Handler(Looper.getMainLooper());

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f125557a;

        public a(View view) {
            this.f125557a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f125557a.requestLayout();
            this.f125557a.invalidate();
        }
    }

    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f125558a;

        public b(View view) {
            this.f125558a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f125558a.setVisibility(4);
        }
    }

    public static final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f125559a;

        public c(View view) {
            this.f125559a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f125559a.requestLayout();
        }
    }

    public static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f125560a;

        public d(View view) {
            this.f125560a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f125560a.setVisibility(0);
            this.f125560a.requestLayout();
        }
    }

    public static void a(Runnable runnable) {
        f125556a.removeCallbacks(runnable);
    }

    public static boolean b() {
        return Thread.currentThread().equals(f125556a.getLooper().getThread());
    }

    public static void c(Runnable runnable, long j7) {
        f125556a.postDelayed(runnable, j7);
    }

    public static void d(Runnable runnable) {
        f125556a.post(runnable);
    }

    public static void e(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            d(runnable);
        }
    }
}
