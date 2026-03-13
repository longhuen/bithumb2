package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f13685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13689e;

    public void a(View v7) {
        this.f13686b = v7.getLeft();
        this.f13687c = v7.getTop();
        this.f13688d = v7.getRight();
        this.f13689e = v7.getBottom();
        this.f13685a = v7.getRotation();
    }

    public int b() {
        return this.f13689e - this.f13687c;
    }

    public int c() {
        return this.f13688d - this.f13686b;
    }
}
