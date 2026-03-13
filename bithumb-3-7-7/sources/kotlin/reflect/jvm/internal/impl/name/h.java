package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f143144a = f.i("<no name provided>");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f143145b = f.i("<root package>");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f143146c = f.f("Companion");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f143147d = f.f("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f143148e = f.i("<anonymous>");

    private static /* synthetic */ void a(int i7) {
        String str = i7 != 1 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i7 != 1 ? 2 : 3];
        if (i7 != 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/SpecialNames";
        } else {
            objArr[0] = "name";
        }
        if (i7 != 1) {
            objArr[1] = "safeIdentifier";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/SpecialNames";
        }
        if (i7 == 1) {
            objArr[2] = "isSafeIdentifier";
        }
        String str2 = String.format(str, objArr);
        if (i7 == 1) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(@NotNull f fVar) {
        if (fVar == null) {
            a(1);
        }
        return (fVar.b().isEmpty() || fVar.g()) ? false : true;
    }

    @NotNull
    public static f c(@Nullable f fVar) {
        if (fVar == null || fVar.g()) {
            fVar = f143147d;
        }
        if (fVar == null) {
            a(0);
        }
        return fVar;
    }
}
