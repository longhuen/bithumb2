package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.raonsecure.common.property.OPProperty;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class Q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f102712a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f102713b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f102714c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f102715d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f102716e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f102717f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f102718g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f102719h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f102720i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f102721j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f102722k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f102723l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f102724m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f102725n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f102726o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f102727p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f102728q = c(1, 3);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f102729r = c(1, 4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f102730s = c(2, 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f102731t = c(3, 2);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102732a;

        static {
            int[] iArr = new int[b.values().length];
            f102732a = iArr;
            try {
                iArr[b.f102733c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102732a[b.f102734d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102732a[b.f102735e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f102732a[b.f102736f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f102732a[b.f102737g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f102732a[b.f102738h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f102732a[b.f102739i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f102732a[b.f102740j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f102732a[b.f102744n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f102732a[b.f102745o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f102732a[b.f102747q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f102732a[b.f102748r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f102732a[b.f102749s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f102732a[b.f102750t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f102732a[b.f102741k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f102732a[b.f102742l.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f102732a[b.f102743m.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f102732a[b.f102746p.ordinal()] = 18;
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
        public static final b f102733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f102734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f102735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f102736f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f102737g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f102738h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f102739i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f102740j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f102741k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f102742l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f102743m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f102744n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f102745o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f102746p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f102747q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f102748r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f102749s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f102750t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f102751u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f102752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f102753b;

        enum a extends b {
            a(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // com.google.protobuf.Q1.b
            public boolean c() {
                return false;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.Q1$b$b, reason: collision with other inner class name */
        enum C0915b extends b {
            C0915b(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // com.google.protobuf.Q1.b
            public boolean c() {
                return false;
            }
        }

        enum c extends b {
            c(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // com.google.protobuf.Q1.b
            public boolean c() {
                return false;
            }
        }

        enum d extends b {
            d(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8, null);
            }

            @Override // com.google.protobuf.Q1.b
            public boolean c() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f102733c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f102734d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f102735e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f102736f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f102737g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f102738h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f102739i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f102740j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f102741k = aVar;
            c cVar3 = c.MESSAGE;
            C0915b c0915b = new C0915b("GROUP", 9, cVar3, 3);
            f102742l = c0915b;
            c cVar4 = new c(OPProperty.MESSAGE, 10, cVar3, 2);
            f102743m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f102744n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f102745o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f102746p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f102747q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f102748r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f102749s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f102750t = bVar14;
            f102751u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0915b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        /* synthetic */ b(String str, int i7, c cVar, int i8, a aVar) {
            this(str, i7, cVar, i8);
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f102751u.clone();
        }

        public c a() {
            return this.f102752a;
        }

        public int b() {
            return this.f102753b;
        }

        public boolean c() {
            return true;
        }

        private b(String str, int i7, c cVar, int i8) {
            this.f102752a = cVar;
            this.f102753b = i8;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC6634u.f103191e),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f102764a;

        c(Object obj) {
            this.f102764a = obj;
        }

        Object a() {
            return this.f102764a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f102765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f102766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f102767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ d[] f102768d;

        enum a extends d {
            a(String str, int i7) {
                super(str, i7, null);
            }

            @Override // com.google.protobuf.Q1.d
            Object a(AbstractC6640x abstractC6640x) throws IOException {
                return abstractC6640x.W();
            }
        }

        enum b extends d {
            b(String str, int i7) {
                super(str, i7, null);
            }

            @Override // com.google.protobuf.Q1.d
            Object a(AbstractC6640x abstractC6640x) throws IOException {
                return abstractC6640x.X();
            }
        }

        enum c extends d {
            c(String str, int i7) {
                super(str, i7, null);
            }

            @Override // com.google.protobuf.Q1.d
            Object a(AbstractC6640x abstractC6640x) throws IOException {
                return abstractC6640x.x();
            }
        }

        static {
            a aVar = new a("LOOSE", 0);
            f102765a = aVar;
            b bVar = new b("STRICT", 1);
            f102766b = bVar;
            c cVar = new c("LAZY", 2);
            f102767c = cVar;
            f102768d = new d[]{aVar, bVar, cVar};
        }

        private d(String str, int i7) {
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f102768d.clone();
        }

        abstract Object a(AbstractC6640x abstractC6640x) throws IOException;

        /* synthetic */ d(String str, int i7, a aVar) {
            this(str, i7);
        }
    }

    private Q1() {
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

    static Object d(AbstractC6640x abstractC6640x, b bVar, d dVar) throws IOException {
        switch (a.f102732a[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(abstractC6640x.y());
            case 2:
                return Float.valueOf(abstractC6640x.C());
            case 3:
                return Long.valueOf(abstractC6640x.G());
            case 4:
                return Long.valueOf(abstractC6640x.a0());
            case 5:
                return Integer.valueOf(abstractC6640x.F());
            case 6:
                return Long.valueOf(abstractC6640x.B());
            case 7:
                return Integer.valueOf(abstractC6640x.A());
            case 8:
                return Boolean.valueOf(abstractC6640x.u());
            case 9:
                return abstractC6640x.x();
            case 10:
                return Integer.valueOf(abstractC6640x.Z());
            case 11:
                return Integer.valueOf(abstractC6640x.S());
            case 12:
                return Long.valueOf(abstractC6640x.T());
            case 13:
                return Integer.valueOf(abstractC6640x.U());
            case 14:
                return Long.valueOf(abstractC6640x.V());
            case 15:
                return dVar.a(abstractC6640x);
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
