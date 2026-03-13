package fr.castorflex.android.circularprogressbar;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.xshield.dc;
import fr.castorflex.android.circularprogressbar.d;

/* JADX INFO: loaded from: classes5.dex */
public class c extends Drawable implements Animatable {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int f130496C = 2000;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f130497D = 600;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int f130498E = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RectF f130501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ValueAnimator f130502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ValueAnimator f130503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f130504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f130505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f130506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f130507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f130508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f130509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f130510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f130511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f130512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f130513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f130514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f130515o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Interpolator f130516p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Interpolator f130517q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f130518r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f130519s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f130520t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f130521u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f130522v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f130523w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f130524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ArgbEvaluator f130499y = new ArgbEvaluator();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Interpolator f130500z = new LinearInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Interpolator f130494A = new LinearInterpolator();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Interpolator f130495B = new DecelerateInterpolator();

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            c.this.C(fr.castorflex.android.circularprogressbar.b.g(valueAnimator) * 360.0f);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f7;
            float fG = fr.castorflex.android.circularprogressbar.b.g(valueAnimator);
            if (c.this.f130524x) {
                f7 = fG * c.this.f130523w;
            } else {
                f7 = (fG * (c.this.f130523w - c.this.f130522v)) + c.this.f130522v;
            }
            c.this.D(f7);
        }
    }

    /* JADX INFO: renamed from: fr.castorflex.android.circularprogressbar.c$c, reason: collision with other inner class name */
    class C1034c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f130527a = false;

        C1034c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f130527a = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f130527a) {
                return;
            }
            c.this.f130524x = false;
            c.this.E();
            c.this.f130503c.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f130527a = false;
            c.this.f130507g = true;
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fG = fr.castorflex.android.circularprogressbar.b.g(valueAnimator);
            c.this.D(r1.f130523w - (fG * (c.this.f130523w - c.this.f130522v)));
            float currentPlayTime = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
            if (c.this.f130519s.length <= 1 || currentPlayTime <= 0.7f) {
                return;
            }
            c.this.f130508h.setColor(((Integer) c.f130499y.evaluate((currentPlayTime - 0.7f) / 0.3f, Integer.valueOf(c.this.f130510j), Integer.valueOf(c.this.f130519s[(c.this.f130511k + 1) % c.this.f130519s.length]))).intValue());
        }
    }

    class e implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f130530a;

        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f130530a = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f130530a) {
                return;
            }
            c.this.B();
            c cVar = c.this;
            cVar.f130511k = (cVar.f130511k + 1) % c.this.f130519s.length;
            c cVar2 = c.this;
            cVar2.f130510j = cVar2.f130519s[c.this.f130511k];
            c.this.f130508h.setColor(c.this.f130510j);
            c.this.f130502b.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f130530a = false;
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            c.this.F(1.0f - fr.castorflex.android.circularprogressbar.b.g(valueAnimator));
        }
    }

    class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f130533a;

        g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f130533a = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.this.F(0.0f);
            if (this.f130533a) {
                return;
            }
            c.this.stop();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f130533a = false;
        }
    }

    class h implements Animator.AnimatorListener {
        h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.this.f130505e.removeListener(this);
            if (c.this.f130506f != null) {
                c.this.f130506f.a(c.this);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f130536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f130537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f130538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f130539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f130540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f130541f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private k f130542g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Interpolator f130543h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Interpolator f130544i;

        public i(Context context) {
            this(context, false);
        }

        private void e(Context context, boolean z7) {
            this.f130539d = context.getResources().getDimension(d.c.f130557a);
            this.f130537b = 1.0f;
            this.f130538c = 1.0f;
            if (z7) {
                this.f130536a = new int[]{com.scichart.drawing.utility.d.f126027f};
                this.f130540e = 20;
                this.f130541f = 300;
            } else {
                this.f130536a = new int[]{context.getResources().getColor(d.b.f130556a)};
                this.f130540e = context.getResources().getInteger(d.C1035d.f130559b);
                this.f130541f = context.getResources().getInteger(d.C1035d.f130558a);
            }
            this.f130542g = k.ROUNDED;
        }

        public i a(Interpolator interpolator) {
            fr.castorflex.android.circularprogressbar.b.c(interpolator, dc.m996(-59932182));
            this.f130544i = interpolator;
            return this;
        }

        public c b() {
            return new c(this.f130536a, this.f130539d, this.f130537b, this.f130538c, this.f130540e, this.f130541f, this.f130542g, this.f130544i, this.f130543h, null);
        }

        public i c(int i7) {
            this.f130536a = new int[]{i7};
            return this;
        }

        public i d(int[] iArr) {
            fr.castorflex.android.circularprogressbar.b.b(iArr);
            this.f130536a = iArr;
            return this;
        }

        public i f(int i7) {
            fr.castorflex.android.circularprogressbar.b.a(i7);
            this.f130541f = i7;
            return this;
        }

        public i g(int i7) {
            fr.castorflex.android.circularprogressbar.b.a(i7);
            this.f130540e = i7;
            return this;
        }

        public i h(float f7) {
            fr.castorflex.android.circularprogressbar.b.f(f7);
            this.f130538c = f7;
            return this;
        }

        public i i(float f7) {
            fr.castorflex.android.circularprogressbar.b.e(f7, dc.m992(-872455501));
            this.f130539d = f7;
            return this;
        }

        public i j(k kVar) {
            fr.castorflex.android.circularprogressbar.b.c(kVar, dc.m997(-719027459));
            this.f130542g = kVar;
            return this;
        }

        public i k(Interpolator interpolator) {
            fr.castorflex.android.circularprogressbar.b.c(interpolator, dc.m985(-86212276));
            this.f130543h = interpolator;
            return this;
        }

        public i l(float f7) {
            fr.castorflex.android.circularprogressbar.b.f(f7);
            this.f130537b = f7;
            return this;
        }

        public i(Context context, boolean z7) {
            this.f130543h = c.f130495B;
            this.f130544i = c.f130494A;
            e(context, z7);
        }
    }

    public interface j {
        void a(c cVar);
    }

    public enum k {
        NORMAL,
        ROUNDED
    }

    /* synthetic */ c(int[] iArr, float f7, float f8, float f9, int i7, int i8, k kVar, Interpolator interpolator, Interpolator interpolator2, a aVar) {
        this(iArr, f7, f8, f9, i7, i8, kVar, interpolator, interpolator2);
    }

    private void A() {
        this.f130524x = true;
        this.f130515o = 1.0f;
        this.f130508h.setColor(this.f130510j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        this.f130507g = true;
        this.f130513m += this.f130522v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f130507g = false;
        this.f130513m += 360 - this.f130523w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(float f7) {
        this.f130515o = f7;
        invalidateSelf();
    }

    private void G() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f130504d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.f130516p);
        this.f130504d.setDuration((long) (2000.0f / this.f130521u));
        this.f130504d.addUpdateListener(new a());
        this.f130504d.setRepeatCount(-1);
        this.f130504d.setRepeatMode(1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.f130522v, this.f130523w);
        this.f130502b = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setInterpolator(this.f130517q);
        this.f130502b.setDuration((long) (600.0f / this.f130520t));
        this.f130502b.addUpdateListener(new b());
        this.f130502b.addListener(new C1034c());
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.f130523w, this.f130522v);
        this.f130503c = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setInterpolator(this.f130517q);
        this.f130503c.setDuration((long) (600.0f / this.f130520t));
        this.f130503c.addUpdateListener(new d());
        this.f130503c.addListener(new e());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f130505e = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setInterpolator(f130500z);
        this.f130505e.setDuration(200L);
        this.f130505e.addUpdateListener(new f());
        this.f130505e.addListener(new g());
    }

    private void H() {
        this.f130504d.cancel();
        this.f130502b.cancel();
        this.f130503c.cancel();
        this.f130505e.cancel();
    }

    public void C(float f7) {
        this.f130514n = f7;
        invalidateSelf();
    }

    public void D(float f7) {
        this.f130512l = f7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f7;
        float f8;
        float f9 = this.f130514n - this.f130513m;
        float f10 = this.f130512l;
        if (!this.f130507g) {
            f9 += 360.0f - f10;
        }
        float f11 = f9 % 360.0f;
        float f12 = this.f130515o;
        if (f12 < 1.0f) {
            float f13 = f12 * f10;
            f7 = (f11 + (f10 - f13)) % 360.0f;
            f8 = f13;
        } else {
            f7 = f11;
            f8 = f10;
        }
        canvas.drawArc(this.f130501a, f7, f8, false, this.f130508h);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f130509i;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.f130501a;
        float f7 = rect.left;
        float f8 = this.f130518r;
        rectF.left = f7 + (f8 / 2.0f) + 0.5f;
        rectF.right = (rect.right - (f8 / 2.0f)) - 0.5f;
        rectF.top = rect.top + (f8 / 2.0f) + 0.5f;
        rectF.bottom = (rect.bottom - (f8 / 2.0f)) - 0.5f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f130508h.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f130508h.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            return;
        }
        this.f130509i = true;
        A();
        this.f130504d.start();
        this.f130502b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            this.f130509i = false;
            H();
            invalidateSelf();
        }
    }

    public void y() {
        z(null);
    }

    public void z(j jVar) {
        if (!isRunning() || this.f130505e.isRunning()) {
            return;
        }
        this.f130506f = jVar;
        this.f130505e.addListener(new h());
        this.f130505e.start();
    }

    private c(int[] iArr, float f7, float f8, float f9, int i7, int i8, k kVar, Interpolator interpolator, Interpolator interpolator2) {
        this.f130501a = new RectF();
        this.f130513m = 0.0f;
        this.f130514n = 0.0f;
        this.f130515o = 1.0f;
        this.f130517q = interpolator2;
        this.f130516p = interpolator;
        this.f130518r = f7;
        this.f130511k = 0;
        this.f130519s = iArr;
        this.f130510j = iArr[0];
        this.f130520t = f8;
        this.f130521u = f9;
        this.f130522v = i7;
        this.f130523w = i8;
        Paint paint = new Paint();
        this.f130508h = paint;
        paint.setAntiAlias(true);
        this.f130508h.setStyle(Paint.Style.STROKE);
        this.f130508h.setStrokeWidth(f7);
        this.f130508h.setStrokeCap(kVar == k.ROUNDED ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        this.f130508h.setColor(this.f130519s[0]);
        G();
    }
}
