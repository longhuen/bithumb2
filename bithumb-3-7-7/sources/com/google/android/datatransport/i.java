package com.google.android.datatransport;

import androidx.annotation.P;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class i {
    public static i b(@P Integer num) {
        return new c(num);
    }

    @P
    public abstract Integer a();
}
