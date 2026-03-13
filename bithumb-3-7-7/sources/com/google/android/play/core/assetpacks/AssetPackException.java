package com.google.android.play.core.assetpacks;

import com.google.android.play.core.tasks.zzj;

/* JADX INFO: loaded from: classes4.dex */
public class AssetPackException extends zzj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @M3.a
    private final int f100465a;

    AssetPackException(@M3.a int i7) {
        super(String.format("Asset Pack Download Error(%d): %s", Integer.valueOf(i7), M3.d.a(i7)));
        if (i7 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
        this.f100465a = i7;
    }

    @Override // com.google.android.play.core.tasks.zzj
    @M3.a
    public int a() {
        return this.f100465a;
    }
}
