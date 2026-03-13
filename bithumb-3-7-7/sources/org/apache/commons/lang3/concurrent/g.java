package org.apache.commons.lang3.concurrent;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class g {

    static final class a<T> implements Future<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f150990a;

        a(T t7) {
            this.f150990a = t7;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z7) {
            return false;
        }

        @Override // java.util.concurrent.Future
        public T get() {
            return this.f150990a;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public T get(long j7, TimeUnit timeUnit) {
            return this.f150990a;
        }
    }

    private g() {
    }

    static Throwable a(Throwable th) {
        if (th != null && !(th instanceof RuntimeException) && !(th instanceof Error)) {
            return th;
        }
        throw new IllegalArgumentException("Not a checked exception: " + th);
    }

    public static <T> Future<T> b(T t7) {
        return new a(t7);
    }

    public static <K, V> V c(ConcurrentMap<K, V> concurrentMap, K k7, f<V> fVar) throws ConcurrentException {
        if (concurrentMap == null || fVar == null) {
            return null;
        }
        V v7 = concurrentMap.get(k7);
        return v7 == null ? (V) k(concurrentMap, k7, fVar.get()) : v7;
    }

    public static <K, V> V d(ConcurrentMap<K, V> concurrentMap, K k7, f<V> fVar) {
        try {
            return (V) c(concurrentMap, k7, fVar);
        } catch (ConcurrentException e7) {
            throw new ConcurrentRuntimeException(e7.getCause());
        }
    }

    public static ConcurrentException e(ExecutionException executionException) {
        if (executionException == null || executionException.getCause() == null) {
            return null;
        }
        l(executionException);
        return new ConcurrentException(executionException.getMessage(), executionException.getCause());
    }

    public static ConcurrentRuntimeException f(ExecutionException executionException) {
        if (executionException == null || executionException.getCause() == null) {
            return null;
        }
        l(executionException);
        return new ConcurrentRuntimeException(executionException.getMessage(), executionException.getCause());
    }

    public static void g(ExecutionException executionException) throws ConcurrentException {
        ConcurrentException concurrentExceptionE = e(executionException);
        if (concurrentExceptionE != null) {
            throw concurrentExceptionE;
        }
    }

    public static void h(ExecutionException executionException) {
        ConcurrentRuntimeException concurrentRuntimeExceptionF = f(executionException);
        if (concurrentRuntimeExceptionF != null) {
            throw concurrentRuntimeExceptionF;
        }
    }

    public static <T> T i(f<T> fVar) throws ConcurrentException {
        if (fVar != null) {
            return fVar.get();
        }
        return null;
    }

    public static <T> T j(f<T> fVar) {
        try {
            return (T) i(fVar);
        } catch (ConcurrentException e7) {
            throw new ConcurrentRuntimeException(e7.getCause());
        }
    }

    public static <K, V> V k(ConcurrentMap<K, V> concurrentMap, K k7, V v7) {
        if (concurrentMap == null) {
            return null;
        }
        V vPutIfAbsent = concurrentMap.putIfAbsent(k7, v7);
        return vPutIfAbsent != null ? vPutIfAbsent : v7;
    }

    private static void l(ExecutionException executionException) {
        if (executionException.getCause() instanceof RuntimeException) {
            throw ((RuntimeException) executionException.getCause());
        }
        if (executionException.getCause() instanceof Error) {
            throw ((Error) executionException.getCause());
        }
    }
}
