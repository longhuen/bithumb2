package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public enum h {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Set<h> f140956m = Collections.unmodifiableSet(EnumSet.of(CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.name.f f140958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.name.f f140959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kotlin.reflect.jvm.internal.impl.name.b f140960c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private kotlin.reflect.jvm.internal.impl.name.b f140961d = null;

    h(String str) {
        this.f140958a = kotlin.reflect.jvm.internal.impl.name.f.f(str);
        this.f140959b = kotlin.reflect.jvm.internal.impl.name.f.f(str + "Array");
    }

    private static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[2];
        objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType";
        if (i7 == 1 || i7 == 2) {
            objArr[1] = "getTypeFqName";
        } else if (i7 == 3) {
            objArr[1] = "getArrayTypeName";
        } else if (i7 == 4 || i7 == 5) {
            objArr[1] = "getArrayTypeFqName";
        } else {
            objArr[1] = "getTypeName";
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", objArr));
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.b b() {
        kotlin.reflect.jvm.internal.impl.name.b bVar = this.f140961d;
        if (bVar != null) {
            if (bVar == null) {
                a(4);
            }
            return bVar;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVarC = g.f140848g.c(this.f140959b);
        this.f140961d = bVarC;
        if (bVarC == null) {
            a(5);
        }
        return bVarC;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.f c() {
        kotlin.reflect.jvm.internal.impl.name.f fVar = this.f140959b;
        if (fVar == null) {
            a(3);
        }
        return fVar;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.b d() {
        kotlin.reflect.jvm.internal.impl.name.b bVar = this.f140960c;
        if (bVar != null) {
            if (bVar == null) {
                a(1);
            }
            return bVar;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVarC = g.f140848g.c(this.f140958a);
        this.f140960c = bVarC;
        if (bVarC == null) {
            a(2);
        }
        return bVarC;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.f e() {
        kotlin.reflect.jvm.internal.impl.name.f fVar = this.f140958a;
        if (fVar == null) {
            a(0);
        }
        return fVar;
    }
}
