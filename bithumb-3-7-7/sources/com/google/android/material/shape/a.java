package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f99111a;

    public a(float f7) {
        this.f99111a = f7;
    }

    @Override // com.google.android.material.shape.d
    public float a(@NonNull RectF rectF) {
        return this.f99111a;
    }

    public float b() {
        return this.f99111a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f99111a == ((a) obj).f99111a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f99111a)});
    }
}
