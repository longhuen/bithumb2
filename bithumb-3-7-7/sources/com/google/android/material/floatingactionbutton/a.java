package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @P
    private Animator f98466a;

    a() {
    }

    public void a() {
        Animator animator = this.f98466a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b() {
        this.f98466a = null;
    }

    public void c(Animator animator) {
        a();
        this.f98466a = animator;
    }
}
