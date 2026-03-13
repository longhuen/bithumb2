package androidx.core.net;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ParseException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f18552a;

    ParseException(@NonNull String str) {
        super(str);
        this.f18552a = str;
    }
}
