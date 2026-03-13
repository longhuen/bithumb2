package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.raonsecure.common.property.OPProperty;

/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f143279a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f143280b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f143281c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f143282d = c(3, 2);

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
        public static final b f143283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f143284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f143285e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f143286f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f143287g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f143288h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f143289i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f143290j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f143291k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f143292l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f143293m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f143294n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f143295o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f143296p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f143297q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f143298r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f143299s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f143300t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f143301u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f143302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f143303b;

        enum a extends b {
            a(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.w.b
            public boolean c() {
                return false;
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.w$b$b, reason: collision with other inner class name */
        enum C1261b extends b {
            C1261b(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.w.b
            public boolean c() {
                return false;
            }
        }

        enum c extends b {
            c(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.w.b
            public boolean c() {
                return false;
            }
        }

        enum d extends b {
            d(String str, int i7, c cVar, int i8) {
                super(str, i7, cVar, i8);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.w.b
            public boolean c() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f143283c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f143284d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f143285e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f143286f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f143287g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f143288h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f143289i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f143290j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f143291k = aVar;
            c cVar3 = c.MESSAGE;
            C1261b c1261b = new C1261b("GROUP", 9, cVar3, 3);
            f143292l = c1261b;
            c cVar4 = new c(OPProperty.MESSAGE, 10, cVar3, 2);
            f143293m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f143294n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f143295o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f143296p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f143297q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f143298r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f143299s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f143300t = bVar14;
            f143301u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c1261b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f143301u.clone();
        }

        public c a() {
            return this.f143302a;
        }

        public int b() {
            return this.f143303b;
        }

        public boolean c() {
            return true;
        }

        private b(String str, int i7, c cVar, int i8) {
            this.f143302a = cVar;
            this.f143303b = i8;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(d.f143168a),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f143314a;

        c(Object obj) {
            this.f143314a = obj;
        }
    }

    public static int a(int i7) {
        return i7 >>> 3;
    }

    static int b(int i7) {
        return i7 & 7;
    }

    static int c(int i7, int i8) {
        return (i7 << 3) | i8;
    }
}
