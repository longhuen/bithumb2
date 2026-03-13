package com.nineoldandroids.animation;

/* JADX INFO: loaded from: classes4.dex */
public class o extends q {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private a f118175N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f118176O = -1;

    public interface a {
        void a(o oVar, long j7, long j8);
    }

    @Override // com.nineoldandroids.animation.q
    void G(float f7) {
    }

    @Override // com.nineoldandroids.animation.q
    boolean H(long j7) {
        if (this.f118203i == 0) {
            this.f118203i = 1;
            long j8 = this.f118197c;
            if (j8 < 0) {
                this.f118196b = j7;
            } else {
                this.f118196b = j7 - j8;
                this.f118197c = -1L;
            }
        }
        a aVar = this.f118175N;
        if (aVar == null) {
            return false;
        }
        long j9 = j7 - this.f118196b;
        long j10 = this.f118176O;
        long j11 = j10 >= 0 ? j7 - j10 : 0L;
        this.f118176O = j7;
        aVar.a(this, j9, j11);
        return false;
    }

    @Override // com.nineoldandroids.animation.q
    void W() {
    }

    public void r0(a aVar) {
        this.f118175N = aVar;
    }
}
