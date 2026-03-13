package com.bumptech.glide.load.engine.cache;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f91825a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f91826b = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f91827a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f91828b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f91829b = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f91830a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f91830a) {
                aVarPoll = this.f91830a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f91830a) {
                try {
                    if (this.f91830a.size() < 10) {
                        this.f91830a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = this.f91825a.get(str);
                if (aVarA == null) {
                    aVarA = this.f91826b.a();
                    this.f91825a.put(str, aVarA);
                }
                aVarA.f91828b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f91827a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) com.bumptech.glide.util.k.d(this.f91825a.get(str));
                int i7 = aVar.f91828b;
                if (i7 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f91828b);
                }
                int i8 = i7 - 1;
                aVar.f91828b = i8;
                if (i8 == 0) {
                    a aVarRemove = this.f91825a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f91826b.b(aVarRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f91827a.unlock();
    }
}
