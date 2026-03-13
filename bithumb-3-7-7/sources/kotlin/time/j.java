package kotlin.time;

import kotlin.InterfaceC7318e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
class j extends i {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f144885a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.f144874b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.f144875c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g.f144876d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g.f144877e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g.f144878f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[g.f144879g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[g.f144880h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f144885a = iArr;
        }
    }

    @InterfaceC7318e0(version = "1.5")
    @NotNull
    public static final g f(char c7, boolean z7) {
        if (!z7) {
            if (c7 == 'D') {
                return g.f144880h;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c7);
        }
        if (c7 == 'H') {
            return g.f144879g;
        }
        if (c7 == 'M') {
            return g.f144878f;
        }
        if (c7 == 'S') {
            return g.f144877e;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c7);
    }

    @InterfaceC7318e0(version = "1.5")
    @NotNull
    public static final g g(@NotNull String shortName) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        int iHashCode = shortName.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && shortName.equals("us")) {
                                    return g.f144875c;
                                }
                            } else if (shortName.equals("ns")) {
                                return g.f144874b;
                            }
                        } else if (shortName.equals("ms")) {
                            return g.f144876d;
                        }
                    } else if (shortName.equals("s")) {
                        return g.f144877e;
                    }
                } else if (shortName.equals("m")) {
                    return g.f144878f;
                }
            } else if (shortName.equals("h")) {
                return g.f144879g;
            }
        } else if (shortName.equals("d")) {
            return g.f144880h;
        }
        throw new IllegalArgumentException("Unknown duration unit short name: " + shortName);
    }

    @InterfaceC7318e0(version = "1.3")
    @NotNull
    public static final String h(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        switch (a.f144885a[gVar.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "us";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "m";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new IllegalStateException(("Unknown unit: " + gVar).toString());
        }
    }
}
