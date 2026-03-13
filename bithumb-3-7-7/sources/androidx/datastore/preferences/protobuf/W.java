package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class W implements Comparable<W> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f20739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1886c0 f20740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f20741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Field f20743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f20745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f20746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final V0 f20747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Field f20748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class<?> f20749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f20750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C1919n0.e f20751m;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20752a;

        static {
            int[] iArr = new int[EnumC1886c0.values().length];
            f20752a = iArr;
            try {
                iArr[EnumC1886c0.f20827o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20752a[EnumC1886c0.f20836w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20752a[EnumC1886c0.f20794G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20752a[EnumC1886c0.f20840y1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Field f20753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private EnumC1886c0 f20754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f20755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Field f20756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f20757e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f20758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f20759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private V0 f20760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Class<?> f20761i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f20762j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private C1919n0.e f20763k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Field f20764l;

        /* synthetic */ b(a aVar) {
            this();
        }

        public W a() {
            V0 v02 = this.f20760h;
            if (v02 != null) {
                return W.f(this.f20755c, this.f20754b, v02, this.f20761i, this.f20759g, this.f20763k);
            }
            Object obj = this.f20762j;
            if (obj != null) {
                return W.e(this.f20753a, this.f20755c, obj, this.f20763k);
            }
            Field field = this.f20756d;
            if (field != null) {
                return this.f20758f ? W.k(this.f20753a, this.f20755c, this.f20754b, field, this.f20757e, this.f20759g, this.f20763k) : W.i(this.f20753a, this.f20755c, this.f20754b, field, this.f20757e, this.f20759g, this.f20763k);
            }
            C1919n0.e eVar = this.f20763k;
            if (eVar != null) {
                Field field2 = this.f20764l;
                return field2 == null ? W.d(this.f20753a, this.f20755c, this.f20754b, eVar) : W.h(this.f20753a, this.f20755c, this.f20754b, eVar, field2);
            }
            Field field3 = this.f20764l;
            return field3 == null ? W.c(this.f20753a, this.f20755c, this.f20754b, this.f20759g) : W.g(this.f20753a, this.f20755c, this.f20754b, field3);
        }

        public b b(Field field) {
            this.f20764l = field;
            return this;
        }

        public b c(boolean z7) {
            this.f20759g = z7;
            return this;
        }

        public b d(C1919n0.e eVar) {
            this.f20763k = eVar;
            return this;
        }

        public b e(Field field) {
            if (this.f20760h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.f20753a = field;
            return this;
        }

        public b f(int i7) {
            this.f20755c = i7;
            return this;
        }

        public b g(Object obj) {
            this.f20762j = obj;
            return this;
        }

        public b h(V0 v02, Class<?> cls) {
            if (this.f20753a != null || this.f20756d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.f20760h = v02;
            this.f20761i = cls;
            return this;
        }

        public b i(Field field, int i7) {
            this.f20756d = (Field) C1919n0.e(field, "presenceField");
            this.f20757e = i7;
            return this;
        }

        public b j(boolean z7) {
            this.f20758f = z7;
            return this;
        }

        public b k(EnumC1886c0 enumC1886c0) {
            this.f20754b = enumC1886c0;
            return this;
        }

        private b() {
        }
    }

    private W(Field field, int i7, EnumC1886c0 enumC1886c0, Class<?> cls, Field field2, int i8, boolean z7, boolean z8, V0 v02, Class<?> cls2, Object obj, C1919n0.e eVar, Field field3) {
        this.f20739a = field;
        this.f20740b = enumC1886c0;
        this.f20741c = cls;
        this.f20742d = i7;
        this.f20743e = field2;
        this.f20744f = i8;
        this.f20745g = z7;
        this.f20746h = z8;
        this.f20747i = v02;
        this.f20749k = cls2;
        this.f20750l = obj;
        this.f20751m = eVar;
        this.f20748j = field3;
    }

    private static boolean J(int i7) {
        return i7 != 0 && (i7 & (i7 + (-1))) == 0;
    }

    public static b L() {
        return new b(null);
    }

    private static void a(int i7) {
        if (i7 > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i7);
    }

    public static W c(Field field, int i7, EnumC1886c0 enumC1886c0, boolean z7) {
        a(i7);
        C1919n0.e(field, "field");
        C1919n0.e(enumC1886c0, "fieldType");
        if (enumC1886c0 == EnumC1886c0.f20794G || enumC1886c0 == EnumC1886c0.f20840y1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new W(field, i7, enumC1886c0, null, null, 0, false, z7, null, null, null, null, null);
    }

    public static W d(Field field, int i7, EnumC1886c0 enumC1886c0, C1919n0.e eVar) {
        a(i7);
        C1919n0.e(field, "field");
        return new W(field, i7, enumC1886c0, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static W e(Field field, int i7, Object obj, C1919n0.e eVar) {
        C1919n0.e(obj, "mapDefaultEntry");
        a(i7);
        C1919n0.e(field, "field");
        return new W(field, i7, EnumC1886c0.f20796H1, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static W f(int i7, EnumC1886c0 enumC1886c0, V0 v02, Class<?> cls, boolean z7, C1919n0.e eVar) {
        a(i7);
        C1919n0.e(enumC1886c0, "fieldType");
        C1919n0.e(v02, "oneof");
        C1919n0.e(cls, "oneofStoredType");
        if (enumC1886c0.i()) {
            return new W(null, i7, enumC1886c0, null, null, 0, false, z7, v02, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i7 + " is of type " + enumC1886c0);
    }

    public static W g(Field field, int i7, EnumC1886c0 enumC1886c0, Field field2) {
        a(i7);
        C1919n0.e(field, "field");
        C1919n0.e(enumC1886c0, "fieldType");
        if (enumC1886c0 == EnumC1886c0.f20794G || enumC1886c0 == EnumC1886c0.f20840y1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new W(field, i7, enumC1886c0, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static W h(Field field, int i7, EnumC1886c0 enumC1886c0, C1919n0.e eVar, Field field2) {
        a(i7);
        C1919n0.e(field, "field");
        return new W(field, i7, enumC1886c0, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static W i(Field field, int i7, EnumC1886c0 enumC1886c0, Field field2, int i8, boolean z7, C1919n0.e eVar) {
        a(i7);
        C1919n0.e(field, "field");
        C1919n0.e(enumC1886c0, "fieldType");
        C1919n0.e(field2, "presenceField");
        if (field2 == null || J(i8)) {
            return new W(field, i7, enumC1886c0, null, field2, i8, false, z7, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i8);
    }

    public static W k(Field field, int i7, EnumC1886c0 enumC1886c0, Field field2, int i8, boolean z7, C1919n0.e eVar) {
        a(i7);
        C1919n0.e(field, "field");
        C1919n0.e(enumC1886c0, "fieldType");
        C1919n0.e(field2, "presenceField");
        if (field2 == null || J(i8)) {
            return new W(field, i7, enumC1886c0, null, field2, i8, true, z7, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i8);
    }

    public static W m(Field field, int i7, EnumC1886c0 enumC1886c0, Class<?> cls) {
        a(i7);
        C1919n0.e(field, "field");
        C1919n0.e(enumC1886c0, "fieldType");
        C1919n0.e(cls, "messageClass");
        return new W(field, i7, enumC1886c0, cls, null, 0, false, false, null, null, null, null, null);
    }

    public Class<?> B() {
        return this.f20749k;
    }

    public Field C() {
        return this.f20743e;
    }

    public int D() {
        return this.f20744f;
    }

    public EnumC1886c0 E() {
        return this.f20740b;
    }

    public boolean I() {
        return this.f20746h;
    }

    public boolean K() {
        return this.f20745g;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(W w7) {
        return this.f20742d - w7.f20742d;
    }

    public Field n() {
        return this.f20748j;
    }

    public C1919n0.e s() {
        return this.f20751m;
    }

    public Field u() {
        return this.f20739a;
    }

    public int v() {
        return this.f20742d;
    }

    public Class<?> w() {
        return this.f20741c;
    }

    public Object x() {
        return this.f20750l;
    }

    public Class<?> y() {
        int i7 = a.f20752a[this.f20740b.ordinal()];
        if (i7 == 1 || i7 == 2) {
            Field field = this.f20739a;
            return field != null ? field.getType() : this.f20749k;
        }
        if (i7 == 3 || i7 == 4) {
            return this.f20741c;
        }
        return null;
    }

    public V0 z() {
        return this.f20747i;
    }
}
