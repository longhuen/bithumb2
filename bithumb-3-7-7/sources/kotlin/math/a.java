package kotlin.math;

import I5.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f140525a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @f
    public static final double f140526b = Math.log(2.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @f
    public static final double f140527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @f
    public static final double f140528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @f
    public static final double f140529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @f
    public static final double f140530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @f
    public static final double f140531g;

    static {
        double dUlp = Math.ulp(1.0d);
        f140527c = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        f140528d = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        f140529e = dSqrt2;
        double d7 = 1;
        f140530f = d7 / dSqrt;
        f140531g = d7 / dSqrt2;
    }

    private a() {
    }
}
