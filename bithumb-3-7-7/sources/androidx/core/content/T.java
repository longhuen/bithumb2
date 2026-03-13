package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class T {
    private T() {
    }

    @NonNull
    public static androidx.core.util.F<Uri> b(@NonNull final UriMatcher uriMatcher) {
        return new androidx.core.util.F() { // from class: androidx.core.content.S
            @Override // androidx.core.util.F
            public /* synthetic */ androidx.core.util.F a(androidx.core.util.F f7) {
                return androidx.core.util.E.a(this, f7);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ androidx.core.util.F b(androidx.core.util.F f7) {
                return androidx.core.util.E.c(this, f7);
            }

            @Override // androidx.core.util.F
            public /* synthetic */ androidx.core.util.F negate() {
                return androidx.core.util.E.b(this);
            }

            @Override // androidx.core.util.F
            public final boolean test(Object obj) {
                return T.c(uriMatcher, (Uri) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(UriMatcher uriMatcher, Uri uri) {
        return uriMatcher.match(uri) != -1;
    }
}
