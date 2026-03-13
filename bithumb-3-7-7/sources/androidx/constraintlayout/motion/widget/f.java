package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String f13784A = "motionProgress";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String f13785B = "transitionEasing";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final String f13786C = "visibility";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f13787f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f13788g = "alpha";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f13789h = "elevation";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f13790i = "rotation";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f13791j = "rotationX";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f13792k = "rotationY";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f13793l = "transformPivotX";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f13794m = "transformPivotY";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f13795n = "transitionPathRotate";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f13796o = "scaleX";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f13797p = "scaleY";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f13798q = "wavePeriod";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f13799r = "waveOffset";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f13800s = "wavePhase";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f13801t = "waveVariesBy";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f13802u = "translationX";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f13803v = "translationY";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f13804w = "translationZ";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f13805x = "progress";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f13806y = "CUSTOM";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f13807z = "curveFit";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f13808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f13809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f13810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f13811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, androidx.constraintlayout.widget.a> f13812e;

    public f() {
        int i7 = f13787f;
        this.f13808a = i7;
        this.f13809b = i7;
        this.f13810c = null;
    }

    public abstract void a(HashMap<String, androidx.constraintlayout.motion.utils.c> splines);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract f clone();

    public f c(f src) {
        this.f13808a = src.f13808a;
        this.f13809b = src.f13809b;
        this.f13810c = src.f13810c;
        this.f13811d = src.f13811d;
        this.f13812e = src.f13812e;
        return this;
    }

    abstract void d(HashSet<String> attributes);

    public int e() {
        return this.f13808a;
    }

    abstract void f(Context context, AttributeSet attrs);

    boolean g(String constraintTag) {
        String str = this.f13810c;
        if (str == null || constraintTag == null) {
            return false;
        }
        return constraintTag.matches(str);
    }

    public void h(int pos) {
        this.f13808a = pos;
    }

    public void i(HashMap<String, Integer> interpolation) {
    }

    public abstract void j(String tag, Object value);

    public f k(int id) {
        this.f13809b = id;
        return this;
    }

    boolean l(Object value) {
        return value instanceof Boolean ? ((Boolean) value).booleanValue() : Boolean.parseBoolean(value.toString());
    }

    float m(Object value) {
        return value instanceof Float ? ((Float) value).floatValue() : Float.parseFloat(value.toString());
    }

    int n(Object value) {
        return value instanceof Integer ? ((Integer) value).intValue() : Integer.parseInt(value.toString());
    }
}
