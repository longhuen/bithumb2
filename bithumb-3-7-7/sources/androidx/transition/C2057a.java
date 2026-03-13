package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.transition.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C2057a {

    /* JADX INFO: renamed from: androidx.transition.a$a, reason: collision with other inner class name */
    interface InterfaceC0240a {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    private C2057a() {
    }

    static void a(@NonNull Animator animator, @NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    static void b(@NonNull Animator animator) {
        animator.pause();
    }

    static void c(@NonNull Animator animator) {
        animator.resume();
    }
}
