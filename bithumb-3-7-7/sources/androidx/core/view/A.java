package androidx.core.view;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f18972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View.OnLongClickListener f18977f = new View.OnLongClickListener() { // from class: androidx.core.view.y
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return this.f19673a.d(view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View.OnTouchListener f18978g = new View.OnTouchListener() { // from class: androidx.core.view.z
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f19676a.e(view, motionEvent);
        }
    };

    public interface a {
        boolean a(@NonNull View view, @NonNull A a7);
    }

    public A(@NonNull View view, @NonNull a aVar) {
        this.f18972a = view;
        this.f18973b = aVar;
    }

    public void a() {
        this.f18972a.setOnLongClickListener(this.f18977f);
        this.f18972a.setOnTouchListener(this.f18978g);
    }

    public void b() {
        this.f18972a.setOnLongClickListener(null);
        this.f18972a.setOnTouchListener(null);
    }

    public void c(@NonNull Point point) {
        point.set(this.f18974c, this.f18975d);
    }

    public boolean d(@NonNull View view) {
        if (this.f18976e) {
            return true;
        }
        boolean zA = this.f18973b.a(view, this);
        this.f18976e = zA;
        return zA;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(@androidx.annotation.NonNull android.view.View r7, @androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
            r6 = this;
            float r0 = r8.getX()
            int r0 = (int) r0
            float r1 = r8.getY()
            int r1 = (int) r1
            int r2 = r8.getAction()
            r3 = 0
            if (r2 == 0) goto L49
            r4 = 1
            if (r2 == r4) goto L46
            r5 = 2
            if (r2 == r5) goto L1b
            r7 = 3
            if (r2 == r7) goto L46
            goto L4d
        L1b:
            r2 = 8194(0x2002, float:1.1482E-41)
            boolean r2 = androidx.core.view.T.l(r8, r2)
            if (r2 == 0) goto L4d
            int r8 = r8.getButtonState()
            r8 = r8 & r4
            if (r8 != 0) goto L2b
            goto L4d
        L2b:
            boolean r8 = r6.f18976e
            if (r8 == 0) goto L30
            goto L4d
        L30:
            int r8 = r6.f18974c
            if (r8 != r0) goto L39
            int r8 = r6.f18975d
            if (r8 != r1) goto L39
            goto L4d
        L39:
            r6.f18974c = r0
            r6.f18975d = r1
            androidx.core.view.A$a r8 = r6.f18973b
            boolean r7 = r8.a(r7, r6)
            r6.f18976e = r7
            return r7
        L46:
            r6.f18976e = r3
            goto L4d
        L49:
            r6.f18974c = r0
            r6.f18975d = r1
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.A.e(android.view.View, android.view.MotionEvent):boolean");
    }
}
