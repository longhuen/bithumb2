package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Comparable<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f143140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f143141b;

    private f(@NotNull String str, boolean z7) {
        if (str == null) {
            a(0);
        }
        this.f143140a = str;
        this.f143141b = z7;
    }

    private static /* synthetic */ void a(int i7) {
        String str = (i7 == 1 || i7 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 2) ? 2 : 3];
        if (i7 == 1 || i7 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i7 == 1) {
            objArr[1] = "asString";
        } else if (i7 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[1] = "getIdentifier";
        }
        switch (i7) {
            case 1:
            case 2:
                break;
            case 3:
                objArr[2] = "identifier";
                break;
            case 4:
                objArr[2] = "isValidIdentifier";
                break;
            case 5:
                objArr[2] = "special";
                break;
            case 6:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static f e(@NotNull String str) {
        if (str == null) {
            a(6);
        }
        return str.startsWith("<") ? i(str) : f(str);
    }

    @NotNull
    public static f f(@NotNull String str) {
        if (str == null) {
            a(3);
        }
        return new f(str, false);
    }

    public static boolean h(@NotNull String str) {
        if (str == null) {
            a(4);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static f i(@NotNull String str) {
        if (str == null) {
            a(5);
        }
        if (str.startsWith("<")) {
            return new f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    @NotNull
    public String b() {
        String str = this.f143140a;
        if (str == null) {
            a(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        return this.f143140a.compareTo(fVar.f143140a);
    }

    @NotNull
    public String d() {
        if (this.f143141b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strB = b();
        if (strB == null) {
            a(2);
        }
        return strB;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f143141b == fVar.f143141b && this.f143140a.equals(fVar.f143140a);
    }

    public boolean g() {
        return this.f143141b;
    }

    public int hashCode() {
        return (this.f143140a.hashCode() * 31) + (this.f143141b ? 1 : 0);
    }

    public String toString() {
        return this.f143140a;
    }
}
