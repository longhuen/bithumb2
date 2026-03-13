package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicReferenceArray<io.reactivex.disposables.c> implements io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f132702a = 2746389416410565408L;

    public a(int i7) {
        super(i7);
    }

    public io.reactivex.disposables.c a(int i7, io.reactivex.disposables.c cVar) {
        io.reactivex.disposables.c cVar2;
        do {
            cVar2 = get(i7);
            if (cVar2 == d.DISPOSED) {
                cVar.h();
                return null;
            }
        } while (!compareAndSet(i7, cVar2, cVar));
        return cVar2;
    }

    @Override // io.reactivex.disposables.c
    public boolean b() {
        return get(0) == d.DISPOSED;
    }

    public boolean c(int i7, io.reactivex.disposables.c cVar) {
        io.reactivex.disposables.c cVar2;
        do {
            cVar2 = get(i7);
            if (cVar2 == d.DISPOSED) {
                cVar.h();
                return false;
            }
        } while (!compareAndSet(i7, cVar2, cVar));
        if (cVar2 == null) {
            return true;
        }
        cVar2.h();
        return true;
    }

    @Override // io.reactivex.disposables.c
    public void h() {
        io.reactivex.disposables.c andSet;
        if (get(0) != d.DISPOSED) {
            int length = length();
            for (int i7 = 0; i7 < length; i7++) {
                io.reactivex.disposables.c cVar = get(i7);
                d dVar = d.DISPOSED;
                if (cVar != dVar && (andSet = getAndSet(i7, dVar)) != dVar && andSet != null) {
                    andSet.h();
                }
            }
        }
    }
}
