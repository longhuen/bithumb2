package androidx.core.util;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E {
    @SuppressLint({"MissingNullability"})
    public static F a(final F f7, @SuppressLint({"MissingNullability"}) final F f8) {
        Objects.requireNonNull(f8);
        return new F() { // from class: androidx.core.util.C
            @Override // androidx.core.util.F
            public /* synthetic */ F a(F f9) {
                return E.a(this, f9);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F b(F f9) {
                return E.c(this, f9);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F negate() {
                return E.b(this);
            }

            @Override // androidx.core.util.F
            public final boolean test(Object obj) {
                return E.d(f7, f8, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    public static F b(final F f7) {
        return new F() { // from class: androidx.core.util.D
            @Override // androidx.core.util.F
            public /* synthetic */ F a(F f8) {
                return E.a(this, f8);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F b(F f8) {
                return E.c(this, f8);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F negate() {
                return E.b(this);
            }

            @Override // androidx.core.util.F
            public final boolean test(Object obj) {
                return E.e(f7, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    public static F c(final F f7, @SuppressLint({"MissingNullability"}) final F f8) {
        Objects.requireNonNull(f8);
        return new F() { // from class: androidx.core.util.z
            @Override // androidx.core.util.F
            public /* synthetic */ F a(F f9) {
                return E.a(this, f9);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F b(F f9) {
                return E.c(this, f9);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F negate() {
                return E.b(this);
            }

            @Override // androidx.core.util.F
            public final boolean test(Object obj) {
                return E.f(f7, f8, obj);
            }
        };
    }

    public static /* synthetic */ boolean d(F f7, F f8, Object obj) {
        return f7.test(obj) && f8.test(obj);
    }

    public static /* synthetic */ boolean e(F f7, Object obj) {
        return !f7.test(obj);
    }

    public static /* synthetic */ boolean f(F f7, F f8, Object obj) {
        return f7.test(obj) || f8.test(obj);
    }

    @SuppressLint({"MissingNullability"})
    public static <T> F<T> g(@SuppressLint({"MissingNullability"}) final Object obj) {
        return obj == null ? new F() { // from class: androidx.core.util.A
            @Override // androidx.core.util.F
            public /* synthetic */ F a(F f7) {
                return E.a(this, f7);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F b(F f7) {
                return E.c(this, f7);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F negate() {
                return E.b(this);
            }

            @Override // androidx.core.util.F
            public final boolean test(Object obj2) {
                return y.a(obj2);
            }
        } : new F() { // from class: androidx.core.util.B
            @Override // androidx.core.util.F
            public /* synthetic */ F a(F f7) {
                return E.a(this, f7);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F b(F f7) {
                return E.c(this, f7);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ F negate() {
                return E.b(this);
            }

            @Override // androidx.core.util.F
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    public static <T> F<T> j(@SuppressLint({"MissingNullability"}) F<? super T> f7) {
        Objects.requireNonNull(f7);
        return f7.negate();
    }
}
