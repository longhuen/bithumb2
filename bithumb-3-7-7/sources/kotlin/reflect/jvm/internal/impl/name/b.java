package kotlin.reflect.jvm.internal.impl.name;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f143129c = new b("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final c f143130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient b f143131b;

    public b(@NotNull String str) {
        if (str == null) {
            a(1);
        }
        this.f143130a = new c(str, this);
    }

    private static /* synthetic */ void a(int i7) {
        String str;
        int i8;
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i8 = 2;
                break;
            case 8:
            default:
                i8 = 3;
                break;
        }
        Object[] objArr = new Object[i8];
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i7) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    public static b k(@NotNull f fVar) {
        if (fVar == null) {
            a(13);
        }
        return new b(c.m(fVar));
    }

    @NotNull
    public String b() {
        String strB = this.f143130a.b();
        if (strB == null) {
            a(4);
        }
        return strB;
    }

    @NotNull
    public b c(@NotNull f fVar) {
        if (fVar == null) {
            a(8);
        }
        return new b(this.f143130a.c(fVar), this);
    }

    public boolean d() {
        return this.f143130a.e();
    }

    @NotNull
    public b e() {
        b bVar = this.f143131b;
        if (bVar != null) {
            if (bVar == null) {
                a(6);
            }
            return bVar;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        b bVar2 = new b(this.f143130a.g());
        this.f143131b = bVar2;
        return bVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f143130a.equals(((b) obj).f143130a);
    }

    @NotNull
    public List<f> f() {
        List<f> listH = this.f143130a.h();
        if (listH == null) {
            a(11);
        }
        return listH;
    }

    @NotNull
    public f g() {
        f fVarI = this.f143130a.i();
        if (fVarI == null) {
            a(9);
        }
        return fVarI;
    }

    @NotNull
    public f h() {
        f fVarJ = this.f143130a.j();
        if (fVarJ == null) {
            a(10);
        }
        return fVarJ;
    }

    public int hashCode() {
        return this.f143130a.hashCode();
    }

    public boolean i(@NotNull f fVar) {
        if (fVar == null) {
            a(12);
        }
        return this.f143130a.k(fVar);
    }

    @NotNull
    public c j() {
        c cVar = this.f143130a;
        if (cVar == null) {
            a(5);
        }
        return cVar;
    }

    public String toString() {
        return this.f143130a.toString();
    }

    public b(@NotNull c cVar) {
        if (cVar == null) {
            a(2);
        }
        this.f143130a = cVar;
    }

    private b(@NotNull c cVar, b bVar) {
        if (cVar == null) {
            a(3);
        }
        this.f143130a = cVar;
        this.f143131b = bVar;
    }
}
