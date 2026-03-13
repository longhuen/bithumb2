package androidx.datastore.preferences.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.raonsecure.common.property.OPProperty;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f20593a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f20594b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f20595c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f20596d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f20597e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f20598f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f20599g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f20600h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f20601i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f20602j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f20603k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f20604l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f20605m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f20606n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f20607o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f20608p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f20609q = c(1, 3);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f20610r = c(1, 4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f20611s = c(2, 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f20612t = c(3, 2);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20613a;

        static {
            int[] iArr = new int[b.values().length];
            f20613a = iArr;
            try {
                iArr[b.f20614c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20613a[b.f20615d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20613a[b.f20616e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20613a[b.f20617f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20613a[b.f20618g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20613a[b.f20619h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20613a[b.f20620i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20613a[b.f20621j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20613a[b.f20625n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20613a[b.f20626o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20613a[b.f20628q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20613a[b.f20629r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20613a[b.f20630s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20613a[b.f20631t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20613a[b.f20622k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20613a[b.f20623l.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20613a[b.f20624m.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f20613a[b.f20627p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f20614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f20615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f20616e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f20617f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f20618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f20619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f20620i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f20621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f20622k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f20623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f20624m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f20625n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f20626o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f20627p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f20628q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f20629r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f20630s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f20631t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f20632u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f20633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20634b;

        enum a extends b {
            a(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.b
            public boolean c() {
                return false;
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.P1$b$b, reason: collision with other inner class name */
        enum C0165b extends b {
            C0165b(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.b
            public boolean c() {
                return false;
            }
        }

        enum c extends b {
            c(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.b
            public boolean c() {
                return false;
            }
        }

        enum d extends b {
            d(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.b
            public boolean c() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f20614c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f20615d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f20616e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f20617f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f20618g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f20619h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f20620i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f20621j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f20622k = aVar;
            c cVar3 = c.MESSAGE;
            C0165b c0165b = new C0165b("GROUP", 9, cVar3, 3);
            f20623l = c0165b;
            c cVar4 = new c(OPProperty.MESSAGE, 10, cVar3, 2);
            f20624m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f20625n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f20626o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f20627p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f20628q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f20629r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f20630s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f20631t = bVar14;
            f20632u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0165b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        /* synthetic */ b(String str, int i7, c cVar, int i8, a aVar) {
            this(str, i7, cVar, i8);
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f20632u.clone();
        }

        public c a() {
            return this.f20633a;
        }

        public int b() {
            return this.f20634b;
        }

        public boolean c() {
            return true;
        }

        private b(String str, int i7, c cVar, int i8) {
            this.f20633a = cVar;
            this.f20634b = i8;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC1936u.f21075e),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f20645a;

        c(Object obj) {
            this.f20645a = obj;
        }

        Object a() {
            return this.f20645a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f20646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f20647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f20648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ d[] f20649d;

        enum a extends d {
            a(String str, int i7) {
                super(str, i7, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.d
            Object a(AbstractC1942x abstractC1942x) throws IOException {
                return abstractC1942x.W();
            }
        }

        enum b extends d {
            b(String str, int i7) {
                super(str, i7, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.d
            Object a(AbstractC1942x abstractC1942x) throws IOException {
                return abstractC1942x.X();
            }
        }

        enum c extends d {
            c(String str, int i7) {
                super(str, i7, null);
            }

            @Override // androidx.datastore.preferences.protobuf.P1.d
            Object a(AbstractC1942x abstractC1942x) throws IOException {
                return abstractC1942x.x();
            }
        }

        static {
            a aVar = new a("LOOSE", 0);
            f20646a = aVar;
            b bVar = new b("STRICT", 1);
            f20647b = bVar;
            c cVar = new c("LAZY", 2);
            f20648c = cVar;
            f20649d = new d[]{aVar, bVar, cVar};
        }

        private d(String str, int i7) {
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f20649d.clone();
        }

        abstract Object a(AbstractC1942x abstractC1942x) throws IOException;

        /* synthetic */ d(String str, int i7, a aVar) {
            this(str, i7);
        }
    }

    private P1() {
    }

    public static int a(int i7) {
        return i7 >>> 3;
    }

    public static int b(int i7) {
        return i7 & 7;
    }

    static int c(int i7, int i8) {
        return (i7 << 3) | i8;
    }

    static Object d(AbstractC1942x abstractC1942x, b bVar, d dVar) throws IOException {
        switch (a.f20613a[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(abstractC1942x.y());
            case 2:
                return Float.valueOf(abstractC1942x.C());
            case 3:
                return Long.valueOf(abstractC1942x.G());
            case 4:
                return Long.valueOf(abstractC1942x.a0());
            case 5:
                return Integer.valueOf(abstractC1942x.F());
            case 6:
                return Long.valueOf(abstractC1942x.B());
            case 7:
                return Integer.valueOf(abstractC1942x.A());
            case 8:
                return Boolean.valueOf(abstractC1942x.u());
            case 9:
                return abstractC1942x.x();
            case 10:
                return Integer.valueOf(abstractC1942x.Z());
            case 11:
                return Integer.valueOf(abstractC1942x.S());
            case 12:
                return Long.valueOf(abstractC1942x.T());
            case 13:
                return Integer.valueOf(abstractC1942x.U());
            case 14:
                return Long.valueOf(abstractC1942x.V());
            case 15:
                return dVar.a(abstractC1942x);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
