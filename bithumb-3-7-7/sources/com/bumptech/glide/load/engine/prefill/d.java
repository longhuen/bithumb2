package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.P;
import androidx.annotation.l0;
import com.bumptech.glide.util.k;
import com.xshield.dc;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l0
    static final Bitmap.Config f92088e = Bitmap.Config.RGB_565;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f92089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f92091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f92092d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f92093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f92094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f92095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f92096d;

        public a(int i7) {
            this(i7, i7);
        }

        d a() {
            return new d(this.f92093a, this.f92094b, this.f92095c, this.f92096d);
        }

        Bitmap.Config b() {
            return this.f92095c;
        }

        public a c(@P Bitmap.Config config) {
            this.f92095c = config;
            return this;
        }

        public a d(int i7) {
            if (i7 <= 0) {
                throw new IllegalArgumentException(dc.m991(-622161538));
            }
            this.f92096d = i7;
            return this;
        }

        public a(int i7, int i8) {
            this.f92096d = 1;
            if (i7 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            }
            if (i8 <= 0) {
                throw new IllegalArgumentException("Height must be > 0");
            }
            this.f92093a = i7;
            this.f92094b = i8;
        }
    }

    d(int i7, int i8, Bitmap.Config config, int i9) {
        this.f92091c = (Bitmap.Config) k.e(config, dc.m991(-622161890));
        this.f92089a = i7;
        this.f92090b = i8;
        this.f92092d = i9;
    }

    Bitmap.Config a() {
        return this.f92091c;
    }

    int b() {
        return this.f92090b;
    }

    int c() {
        return this.f92092d;
    }

    int d() {
        return this.f92089a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f92090b == dVar.f92090b && this.f92089a == dVar.f92089a && this.f92092d == dVar.f92092d && this.f92091c == dVar.f92091c;
    }

    public int hashCode() {
        return (((((this.f92089a * 31) + this.f92090b) * 31) + this.f92091c.hashCode()) * 31) + this.f92092d;
    }

    public String toString() {
        return dc.m986(1246753928) + this.f92089a + dc.m992(-874694581) + this.f92090b + dc.m985(-83960724) + this.f92091c + dc.m997(-720969971) + this.f92092d + '}';
    }
}
