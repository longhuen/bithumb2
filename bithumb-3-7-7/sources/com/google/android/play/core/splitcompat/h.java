package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class h implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f101198a;

    h(i iVar) {
        this.f101198a = iVar;
    }

    @Override // com.google.android.play.core.splitcompat.m
    public final void a(n nVar, File file, boolean z7) throws IOException {
        this.f101198a.f101200b.add(file);
        if (z7) {
            return;
        }
        this.f101198a.f101201c.set(false);
    }
}
