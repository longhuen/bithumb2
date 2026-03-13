package com.google.protobuf;

import com.google.protobuf.C6619o0;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
final class X implements Comparable<X> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f102858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC6586d0 f102859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f102860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f102861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Field f102862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f102863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f102864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f102865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final W0 f102866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Field f102867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class<?> f102868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f102869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C6619o0.e f102870m;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102871a;

        static {
            int[] iArr = new int[EnumC6586d0.values().length];
            f102871a = iArr;
            try {
                iArr[EnumC6586d0.f102951o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102871a[EnumC6586d0.f102960w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102871a[EnumC6586d0.f102918G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f102871a[EnumC6586d0.f102964y1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Field f102872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private EnumC6586d0 f102873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f102874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Field f102875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f102876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f102877f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f102878g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private W0 f102879h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Class<?> f102880i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f102881j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private C6619o0.e f102882k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Field f102883l;

        /* synthetic */ b(a aVar) {
            this();
        }

        public X a() {
            W0 w02 = this.f102879h;
            if (w02 != null) {
                return X.f(this.f102874c, this.f102873b, w02, this.f102880i, this.f102878g, this.f102882k);
            }
            Object obj = this.f102881j;
            if (obj != null) {
                return X.e(this.f102872a, this.f102874c, obj, this.f102882k);
            }
            Field field = this.f102875d;
            if (field != null) {
                return this.f102877f ? X.k(this.f102872a, this.f102874c, this.f102873b, field, this.f102876e, this.f102878g, this.f102882k) : X.i(this.f102872a, this.f102874c, this.f102873b, field, this.f102876e, this.f102878g, this.f102882k);
            }
            C6619o0.e eVar = this.f102882k;
            if (eVar != null) {
                Field field2 = this.f102883l;
                return field2 == null ? X.d(this.f102872a, this.f102874c, this.f102873b, eVar) : X.h(this.f102872a, this.f102874c, this.f102873b, eVar, field2);
            }
            Field field3 = this.f102883l;
            return field3 == null ? X.c(this.f102872a, this.f102874c, this.f102873b, this.f102878g) : X.g(this.f102872a, this.f102874c, this.f102873b, field3);
        }

        public b b(Field field) {
            this.f102883l = field;
            return this;
        }

        public b c(boolean z7) {
            this.f102878g = z7;
            return this;
        }

        public b d(C6619o0.e eVar) {
            this.f102882k = eVar;
            return this;
        }

        public b e(Field field) {
            if (this.f102879h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.f102872a = field;
            return this;
        }

        public b f(int i7) {
            this.f102874c = i7;
            return this;
        }

        public b g(Object obj) {
            this.f102881j = obj;
            return this;
        }

        public b h(W0 w02, Class<?> cls) {
            if (this.f102872a != null || this.f102875d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.f102879h = w02;
            this.f102880i = cls;
            return this;
        }

        public b i(Field field, int i7) {
            this.f102875d = (Field) C6619o0.e(field, "presenceField");
            this.f102876e = i7;
            return this;
        }

        public b j(boolean z7) {
            this.f102877f = z7;
            return this;
        }

        public b k(EnumC6586d0 enumC6586d0) {
            this.f102873b = enumC6586d0;
            return this;
        }

        private b() {
        }
    }

    private X(Field field, int i7, EnumC6586d0 enumC6586d0, Class<?> cls, Field field2, int i8, boolean z7, boolean z8, W0 w02, Class<?> cls2, Object obj, C6619o0.e eVar, Field field3) {
        this.f102858a = field;
        this.f102859b = enumC6586d0;
        this.f102860c = cls;
        this.f102861d = i7;
        this.f102862e = field2;
        this.f102863f = i8;
        this.f102864g = z7;
        this.f102865h = z8;
        this.f102866i = w02;
        this.f102868k = cls2;
        this.f102869l = obj;
        this.f102870m = eVar;
        this.f102867j = field3;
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

    public static X c(Field field, int i7, EnumC6586d0 enumC6586d0, boolean z7) {
        a(i7);
        C6619o0.e(field, "field");
        C6619o0.e(enumC6586d0, "fieldType");
        if (enumC6586d0 == EnumC6586d0.f102918G || enumC6586d0 == EnumC6586d0.f102964y1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new X(field, i7, enumC6586d0, null, null, 0, false, z7, null, null, null, null, null);
    }

    public static X d(Field field, int i7, EnumC6586d0 enumC6586d0, C6619o0.e eVar) {
        a(i7);
        C6619o0.e(field, "field");
        return new X(field, i7, enumC6586d0, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static X e(Field field, int i7, Object obj, C6619o0.e eVar) {
        C6619o0.e(obj, "mapDefaultEntry");
        a(i7);
        C6619o0.e(field, "field");
        return new X(field, i7, EnumC6586d0.f102920H1, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static X f(int i7, EnumC6586d0 enumC6586d0, W0 w02, Class<?> cls, boolean z7, C6619o0.e eVar) {
        a(i7);
        C6619o0.e(enumC6586d0, "fieldType");
        C6619o0.e(w02, "oneof");
        C6619o0.e(cls, "oneofStoredType");
        if (enumC6586d0.i()) {
            return new X(null, i7, enumC6586d0, null, null, 0, false, z7, w02, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i7 + " is of type " + enumC6586d0);
    }

    public static X g(Field field, int i7, EnumC6586d0 enumC6586d0, Field field2) {
        a(i7);
        C6619o0.e(field, "field");
        C6619o0.e(enumC6586d0, "fieldType");
        if (enumC6586d0 == EnumC6586d0.f102918G || enumC6586d0 == EnumC6586d0.f102964y1) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new X(field, i7, enumC6586d0, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static X h(Field field, int i7, EnumC6586d0 enumC6586d0, C6619o0.e eVar, Field field2) {
        a(i7);
        C6619o0.e(field, "field");
        return new X(field, i7, enumC6586d0, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static X i(Field field, int i7, EnumC6586d0 enumC6586d0, Field field2, int i8, boolean z7, C6619o0.e eVar) {
        a(i7);
        C6619o0.e(field, "field");
        C6619o0.e(enumC6586d0, "fieldType");
        C6619o0.e(field2, "presenceField");
        if (field2 == null || J(i8)) {
            return new X(field, i7, enumC6586d0, null, field2, i8, false, z7, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i8);
    }

    public static X k(Field field, int i7, EnumC6586d0 enumC6586d0, Field field2, int i8, boolean z7, C6619o0.e eVar) {
        a(i7);
        C6619o0.e(field, "field");
        C6619o0.e(enumC6586d0, "fieldType");
        C6619o0.e(field2, "presenceField");
        if (field2 == null || J(i8)) {
            return new X(field, i7, enumC6586d0, null, field2, i8, true, z7, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i8);
    }

    public static X m(Field field, int i7, EnumC6586d0 enumC6586d0, Class<?> cls) {
        a(i7);
        C6619o0.e(field, "field");
        C6619o0.e(enumC6586d0, "fieldType");
        C6619o0.e(cls, "messageClass");
        return new X(field, i7, enumC6586d0, cls, null, 0, false, false, null, null, null, null, null);
    }

    public Class<?> B() {
        return this.f102868k;
    }

    public Field C() {
        return this.f102862e;
    }

    public int D() {
        return this.f102863f;
    }

    public EnumC6586d0 E() {
        return this.f102859b;
    }

    public boolean I() {
        return this.f102865h;
    }

    public boolean K() {
        return this.f102864g;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(X x7) {
        return this.f102861d - x7.f102861d;
    }

    public Field n() {
        return this.f102867j;
    }

    public C6619o0.e s() {
        return this.f102870m;
    }

    public Field u() {
        return this.f102858a;
    }

    public int v() {
        return this.f102861d;
    }

    public Class<?> w() {
        return this.f102860c;
    }

    public Object x() {
        return this.f102869l;
    }

    public Class<?> y() {
        int i7 = a.f102871a[this.f102859b.ordinal()];
        if (i7 == 1 || i7 == 2) {
            Field field = this.f102858a;
            return field != null ? field.getType() : this.f102868k;
        }
        if (i7 == 3 || i7 == 4) {
            return this.f102860c;
        }
        return null;
    }

    public W0 z() {
        return this.f102866i;
    }
}
