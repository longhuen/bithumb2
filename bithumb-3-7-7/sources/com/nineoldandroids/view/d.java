package com.nineoldandroids.view;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import com.nineoldandroids.animation.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f118273c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<ViewPropertyAnimator> f118274b;

    class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0971a f118275a;

        a(a.InterfaceC0971a interfaceC0971a) {
            this.f118275a = interfaceC0971a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f118275a.a(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f118275a.d(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.f118275a.b(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f118275a.c(null);
        }
    }

    d(View view) {
        this.f118274b = new WeakReference<>(view.animate());
    }

    @Override // com.nineoldandroids.view.b
    public b A(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.xBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b B(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.y(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b C(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.yBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b a(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.alpha(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b b(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.alphaBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public void d() {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // com.nineoldandroids.view.b
    public long e() {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            return viewPropertyAnimator.getDuration();
        }
        return -1L;
    }

    @Override // com.nineoldandroids.view.b
    public long f() {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            return viewPropertyAnimator.getStartDelay();
        }
        return -1L;
    }

    @Override // com.nineoldandroids.view.b
    public b g(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotation(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b h(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b i(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationX(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b j(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationXBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b k(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationY(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b l(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationYBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b m(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleX(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b n(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleXBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b o(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleY(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b p(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleYBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b q(long j7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setDuration(j7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b r(Interpolator interpolator) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setInterpolator(interpolator);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b s(a.InterfaceC0971a interfaceC0971a) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            if (interfaceC0971a == null) {
                viewPropertyAnimator.setListener(null);
            } else {
                viewPropertyAnimator.setListener(new a(interfaceC0971a));
            }
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b t(long j7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setStartDelay(j7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public void u() {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.start();
        }
    }

    @Override // com.nineoldandroids.view.b
    public b v(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationX(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b w(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationXBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b x(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationY(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b y(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationYBy(f7);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.b
    public b z(float f7) {
        ViewPropertyAnimator viewPropertyAnimator = this.f118274b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.x(f7);
        }
        return this;
    }
}
