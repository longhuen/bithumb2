package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.AbstractC6304d;

/* JADX INFO: loaded from: classes4.dex */
final class y extends AbstractC6304d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f100460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f100461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f100462c;

    y() {
    }

    @Override // com.google.android.play.core.appupdate.AbstractC6304d.a
    public final AbstractC6304d a() {
        if (this.f100462c == 3) {
            return new A(this.f100460a, this.f100461b, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f100462c & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.f100462c & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.play.core.appupdate.AbstractC6304d.a
    public final AbstractC6304d.a b(boolean z7) {
        this.f100461b = z7;
        this.f100462c = (byte) (this.f100462c | 2);
        return this;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC6304d.a
    public final AbstractC6304d.a c(int i7) {
        this.f100460a = i7;
        this.f100462c = (byte) (this.f100462c | 1);
        return this;
    }
}
