package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
final class i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f101199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Set f101200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AtomicBoolean f101201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ o f101202d;

    i(o oVar, u uVar, Set set, AtomicBoolean atomicBoolean) {
        this.f101202d = oVar;
        this.f101199a = uVar;
        this.f101200b = set;
        this.f101201c = atomicBoolean;
    }

    @Override // com.google.android.play.core.splitcompat.l
    public final void a(ZipFile zipFile, Set set) throws IOException {
        this.f101202d.f(this.f101199a, set, new h(this));
    }
}
