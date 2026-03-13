package androidx.core.util;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public interface F<T> {
    @SuppressLint({"MissingNullability"})
    F<T> a(@SuppressLint({"MissingNullability"}) F<? super T> f7);

    @SuppressLint({"MissingNullability"})
    F<T> b(@SuppressLint({"MissingNullability"}) F<? super T> f7);

    @SuppressLint({"MissingNullability"})
    F<T> negate();

    boolean test(T t7);
}
