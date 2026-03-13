package com.google.android.play.core.assetpacks;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6371w0 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f100889a;

    C6371w0(String str) {
        super(str);
        this.f100889a = -1;
    }

    C6371w0(String str, int i7) {
        super(str);
        this.f100889a = i7;
    }

    C6371w0(String str, Exception exc) {
        super(str, exc);
        this.f100889a = -1;
    }

    C6371w0(String str, Exception exc, int i7) {
        super(str, exc);
        this.f100889a = i7;
    }
}
