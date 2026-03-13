package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.h f35931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.d f35932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35933d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public h(a aVar, com.airbnb.lottie.model.animatable.h hVar, com.airbnb.lottie.model.animatable.d dVar, boolean z7) {
        this.f35930a = aVar;
        this.f35931b = hVar;
        this.f35932c = dVar;
        this.f35933d = z7;
    }

    public a a() {
        return this.f35930a;
    }

    public com.airbnb.lottie.model.animatable.h b() {
        return this.f35931b;
    }

    public com.airbnb.lottie.model.animatable.d c() {
        return this.f35932c;
    }

    public boolean d() {
        return this.f35933d;
    }
}
