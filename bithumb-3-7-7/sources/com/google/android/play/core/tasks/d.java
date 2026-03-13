package com.google.android.play.core.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d<ResultT> {
    @NonNull
    public abstract d<ResultT> a(@NonNull a<ResultT> aVar);

    @NonNull
    public abstract d<ResultT> b(@NonNull Executor executor, @NonNull a<ResultT> aVar);

    @NonNull
    public abstract d<ResultT> c(@NonNull b bVar);

    @NonNull
    public abstract d<ResultT> d(@NonNull Executor executor, @NonNull b bVar);

    @NonNull
    public abstract d<ResultT> e(c<? super ResultT> cVar);

    @NonNull
    public abstract d<ResultT> f(@NonNull Executor executor, @NonNull c<? super ResultT> cVar);

    @P
    public abstract Exception g();

    @NonNull
    public abstract ResultT h();

    public abstract <X extends Throwable> ResultT i(Class<X> cls) throws Throwable;

    public abstract boolean j();

    public abstract boolean k();
}
