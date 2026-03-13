package com.scichart.charting.utility;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantReadWriteLock f124060a = new ReentrantReadWriteLock();

    @Override // com.scichart.charting.utility.h
    public void a() {
        this.f124060a.readLock().lock();
    }

    @Override // com.scichart.charting.utility.h
    public void b() {
        this.f124060a.writeLock().unlock();
    }

    @Override // com.scichart.charting.utility.h
    public void c() {
        this.f124060a.writeLock().lock();
    }

    @Override // com.scichart.charting.utility.h
    public void d() {
        this.f124060a.readLock().unlock();
    }
}
