package com.softsecurity.transkey;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.softsecurity.transkey.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6912p extends ImageView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f126894g = "TransKey";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f126895h = "CursorView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f126896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f126897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f126898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f126899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f126900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f126901f;

    /* JADX INFO: renamed from: com.softsecurity.transkey.p$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6912p.this.a();
            if (C6912p.this.f126900e) {
                C6912p.this.f126898c.postDelayed(this, 500L);
            }
        }
    }

    public C6912p(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126897b = true;
        this.f126900e = false;
        this.f126898c = null;
        this.f126899d = false;
        this.f126896a = 500;
        this.f126901f = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        if (this.f126897b) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
        this.f126897b = !this.f126897b;
        invalidate();
    }

    private /* synthetic */ void c() {
        com.softsecurity.transkey.util.d.c(f126895h, com.softsecurity.transkey.util.c.c("\u001fT.R3S\nH9V|\f|H2H(b)S/N.w5D+"));
        this.f126900e = true;
        if (!this.f126899d) {
            setBackgroundColor(-16777216);
        }
        this.f126898c.postDelayed(this.f126901f, 500L);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        com.softsecurity.transkey.util.d.c(com.softsecurity.transkey.util.c.c("+I7H1"), com.softsecurity.transkey.util.c.c("\u001fT.R3S\nH9V|\f|N2`(U=B4D8u3v5O8N+"));
        super.onAttachedToWindow();
        if (this.f126898c == null) {
            this.f126898c = new Handler();
        }
        c();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        com.softsecurity.transkey.util.d.c(com.softsecurity.transkey.util.c.c("+I7H1"), com.softsecurity.transkey.util.c.c("\u001fT.R3S\nH9V|\f|N2e9U=B4D8g.N1v5O8N+"));
        super.onDetachedFromWindow();
        this.f126900e = false;
        this.f126898c = null;
    }

    public C6912p(Context context) {
        super(context);
        this.f126897b = true;
        this.f126900e = false;
        this.f126898c = null;
        this.f126899d = false;
        this.f126896a = 500;
        this.f126901f = new a();
    }
}
