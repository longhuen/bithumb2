package io.reactivex.internal.disposables;

import androidx.lifecycle.E;
import com.xshield.dc;
import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public enum d implements io.reactivex.disposables.c {
    DISPOSED;

    public static boolean a(AtomicReference<io.reactivex.disposables.c> atomicReference) {
        io.reactivex.disposables.c andSet;
        io.reactivex.disposables.c cVar = atomicReference.get();
        d dVar = DISPOSED;
        if (cVar == dVar || (andSet = atomicReference.getAndSet(dVar)) == dVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.h();
        return true;
    }

    public static boolean c(io.reactivex.disposables.c cVar) {
        return cVar == DISPOSED;
    }

    public static boolean d(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.disposables.c cVar) {
        io.reactivex.disposables.c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == DISPOSED) {
                if (cVar == null) {
                    return false;
                }
                cVar.h();
                return false;
            }
        } while (!E.a(atomicReference, cVar2, cVar));
        return true;
    }

    public static void e() {
        io.reactivex.plugins.a.Y(new ProtocolViolationException(dc.m990(1115398529)));
    }

    public static boolean f(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.disposables.c cVar) {
        io.reactivex.disposables.c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == DISPOSED) {
                if (cVar == null) {
                    return false;
                }
                cVar.h();
                return false;
            }
        } while (!E.a(atomicReference, cVar2, cVar));
        if (cVar2 == null) {
            return true;
        }
        cVar2.h();
        return true;
    }

    public static boolean g(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.disposables.c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "d is null");
        if (E.a(atomicReference, null, cVar)) {
            return true;
        }
        cVar.h();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        e();
        return false;
    }

    public static boolean i(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.disposables.c cVar) {
        if (E.a(atomicReference, null, cVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        cVar.h();
        return false;
    }

    public static boolean k(io.reactivex.disposables.c cVar, io.reactivex.disposables.c cVar2) {
        if (cVar2 == null) {
            io.reactivex.plugins.a.Y(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.h();
        e();
        return false;
    }

    @Override // io.reactivex.disposables.c
    public boolean b() {
        return true;
    }

    @Override // io.reactivex.disposables.c
    public void h() {
    }
}
