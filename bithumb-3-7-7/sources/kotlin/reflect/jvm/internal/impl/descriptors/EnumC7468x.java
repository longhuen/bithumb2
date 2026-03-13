package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC7468x {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f141536f = new a(null);

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.x$a */
    public static final class a {
        private a() {
        }

        @NotNull
        public final EnumC7468x a(boolean z7, boolean z8) {
            return z7 ? EnumC7468x.ABSTRACT : z8 ? EnumC7468x.OPEN : EnumC7468x.FINAL;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
