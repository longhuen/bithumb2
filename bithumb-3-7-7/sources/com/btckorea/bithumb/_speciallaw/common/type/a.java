package com.btckorea.bithumb._speciallaw.common.type;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import v1.C8253a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.btckorea.bithumb._speciallaw.common.type.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0321a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49163a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.f49172b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.f49173c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.f49174d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.f49175e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.f49176f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f49163a = iArr;
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final String a() {
        int i7 = C0321a.f49163a[C8253a.f160303a.c().ordinal()];
        if (i7 == 1) {
            return c();
        }
        if (i7 == 2) {
            return e();
        }
        if (i7 == 3) {
            return f();
        }
        if (i7 == 4) {
            return b();
        }
        if (i7 == 5) {
            return d();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public abstract String b();

    @NotNull
    public abstract String c();

    @NotNull
    public abstract String d();

    @NotNull
    public abstract String e();

    @NotNull
    public abstract String f();

    private a() {
    }
}
