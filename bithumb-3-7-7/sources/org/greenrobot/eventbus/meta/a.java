package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;
import org.greenrobot.eventbus.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f151481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<? extends c> f151482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f151483c;

    protected a(Class cls, Class<? extends c> cls2, boolean z7) {
        this.f151481a = cls;
        this.f151482b = cls2;
        this.f151483c = z7;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public Class b() {
        return this.f151481a;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public c c() {
        Class<? extends c> cls = this.f151482b;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e7) {
            throw new RuntimeException(e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // org.greenrobot.eventbus.meta.c
    public boolean d() {
        return this.f151483c;
    }

    protected n e(String str, Class<?> cls) {
        return g(str, cls, ThreadMode.POSTING, 0, false);
    }

    protected n f(String str, Class<?> cls, ThreadMode threadMode) {
        return g(str, cls, threadMode, 0, false);
    }

    protected n g(String str, Class<?> cls, ThreadMode threadMode, int i7, boolean z7) {
        try {
            return new n(this.f151481a.getDeclaredMethod(str, cls), cls, threadMode, i7, z7);
        } catch (NoSuchMethodException e7) {
            throw new EventBusException("Could not find subscriber method in " + this.f151481a + ". Maybe a missing ProGuard rule?", e7);
        }
    }
}
