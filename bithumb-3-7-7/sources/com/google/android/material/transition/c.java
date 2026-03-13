package com.google.android.material.transition;

/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f100014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f100015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f100016c;

    private c(int i7, int i8, boolean z7) {
        this.f100014a = i7;
        this.f100015b = i8;
        this.f100016c = z7;
    }

    static c a(int i7, int i8) {
        return new c(i7, i8, true);
    }

    static c b(int i7, int i8) {
        return new c(i7, i8, false);
    }
}
