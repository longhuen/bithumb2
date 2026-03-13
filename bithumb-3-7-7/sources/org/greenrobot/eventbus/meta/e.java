package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f151485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f151486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f151487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f151488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f151489e;

    public e(String str, Class<?> cls, ThreadMode threadMode, int i7, boolean z7) {
        this.f151485a = str;
        this.f151486b = threadMode;
        this.f151487c = cls;
        this.f151488d = i7;
        this.f151489e = z7;
    }

    public e(String str, Class<?> cls) {
        this(str, cls, ThreadMode.POSTING, 0, false);
    }

    public e(String str, Class<?> cls, ThreadMode threadMode) {
        this(str, cls, threadMode, 0, false);
    }
}
