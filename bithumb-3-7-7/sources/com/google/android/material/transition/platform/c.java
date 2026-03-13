package com.google.android.material.transition.platform;

import androidx.annotation.W;

/* JADX INFO: loaded from: classes4.dex */
@W(21)
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f100169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f100170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f100171c;

    private c(int i7, int i8, boolean z7) {
        this.f100169a = i7;
        this.f100170b = i8;
        this.f100171c = z7;
    }

    static c a(int i7, int i8) {
        return new c(i7, i8, true);
    }

    static c b(int i7, int i8) {
        return new c(i7, i8, false);
    }
}
