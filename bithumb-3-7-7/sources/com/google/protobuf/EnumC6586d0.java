package com.google.protobuf;

import com.raonsecure.common.property.OPProperty;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.protobuf.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC6586d0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final EnumC6586d0 f102912A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final EnumC6586d0 f102913B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final EnumC6586d0 f102914C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final EnumC6586d0 f102915D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final EnumC6586d0 f102916E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final EnumC6586d0 f102917F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final EnumC6586d0 f102918G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final EnumC6586d0 f102919H;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public static final EnumC6586d0 f102920H1;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final EnumC6586d0 f102921I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final EnumC6586d0 f102922J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final EnumC6586d0 f102923K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final EnumC6586d0 f102924L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final EnumC6586d0 f102925M;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    private static final EnumC6586d0[] f102926M1;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final EnumC6586d0 f102927N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final EnumC6586d0 f102928O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final EnumC6586d0 f102929P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final EnumC6586d0 f102930Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final EnumC6586d0 f102931R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final EnumC6586d0 f102932S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final EnumC6586d0 f102933T;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    private static final Type[] f102934V1;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final EnumC6586d0 f102935X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final EnumC6586d0 f102936Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final EnumC6586d0 f102937Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final EnumC6586d0 f102938b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private static final /* synthetic */ EnumC6586d0[] f102939b2;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final EnumC6586d0 f102940d1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC6586d0 f102941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC6586d0 f102942g;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final EnumC6586d0 f102943g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC6586d0 f102944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC6586d0 f102945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC6586d0 f102946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC6586d0 f102947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC6586d0 f102948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC6586d0 f102949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC6586d0 f102950n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumC6586d0 f102951o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final EnumC6586d0 f102952p;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final EnumC6586d0 f102953p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final EnumC6586d0 f102954q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final EnumC6586d0 f102955r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final EnumC6586d0 f102956s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final EnumC6586d0 f102957t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final EnumC6586d0 f102958u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final EnumC6586d0 f102959v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final EnumC6586d0 f102960w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final EnumC6586d0 f102961x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final EnumC6586d0 f102962x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final EnumC6586d0 f102963y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final EnumC6586d0 f102964y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final EnumC6586d0 f102965z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC6625q0 f102966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f102967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f102968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<?> f102969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f102970e;

    /* JADX INFO: renamed from: com.google.protobuf.d0$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f102972b;

        static {
            int[] iArr = new int[EnumC6625q0.values().length];
            f102972b = iArr;
            try {
                iArr[EnumC6625q0.f103158k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102972b[EnumC6625q0.f103160m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102972b[EnumC6625q0.f103157j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f102971a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f102971a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f102971a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.d0$b */
    enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f102978a;

        b(boolean z7) {
            this.f102978a = z7;
        }

        public boolean a() {
            return this.f102978a;
        }
    }

    static {
        b bVar = b.SCALAR;
        EnumC6625q0 enumC6625q0 = EnumC6625q0.f103155h;
        EnumC6586d0 enumC6586d0 = new EnumC6586d0("DOUBLE", 0, 0, bVar, enumC6625q0);
        f102941f = enumC6586d0;
        EnumC6625q0 enumC6625q02 = EnumC6625q0.f103154g;
        EnumC6586d0 enumC6586d02 = new EnumC6586d0("FLOAT", 1, 1, bVar, enumC6625q02);
        f102942g = enumC6586d02;
        EnumC6625q0 enumC6625q03 = EnumC6625q0.f103153f;
        EnumC6586d0 enumC6586d03 = new EnumC6586d0("INT64", 2, 2, bVar, enumC6625q03);
        f102944h = enumC6586d03;
        EnumC6586d0 enumC6586d04 = new EnumC6586d0("UINT64", 3, 3, bVar, enumC6625q03);
        f102945i = enumC6586d04;
        EnumC6625q0 enumC6625q04 = EnumC6625q0.f103152e;
        EnumC6586d0 enumC6586d05 = new EnumC6586d0("INT32", 4, 4, bVar, enumC6625q04);
        f102946j = enumC6586d05;
        EnumC6586d0 enumC6586d06 = new EnumC6586d0("FIXED64", 5, 5, bVar, enumC6625q03);
        f102947k = enumC6586d06;
        EnumC6586d0 enumC6586d07 = new EnumC6586d0("FIXED32", 6, 6, bVar, enumC6625q04);
        f102948l = enumC6586d07;
        EnumC6625q0 enumC6625q05 = EnumC6625q0.f103156i;
        EnumC6586d0 enumC6586d08 = new EnumC6586d0("BOOL", 7, 7, bVar, enumC6625q05);
        f102949m = enumC6586d08;
        EnumC6625q0 enumC6625q06 = EnumC6625q0.f103157j;
        EnumC6586d0 enumC6586d09 = new EnumC6586d0("STRING", 8, 8, bVar, enumC6625q06);
        f102950n = enumC6586d09;
        EnumC6625q0 enumC6625q07 = EnumC6625q0.f103160m;
        EnumC6586d0 enumC6586d010 = new EnumC6586d0(OPProperty.MESSAGE, 9, 9, bVar, enumC6625q07);
        f102951o = enumC6586d010;
        EnumC6625q0 enumC6625q08 = EnumC6625q0.f103158k;
        EnumC6586d0 enumC6586d011 = new EnumC6586d0("BYTES", 10, 10, bVar, enumC6625q08);
        f102952p = enumC6586d011;
        EnumC6586d0 enumC6586d012 = new EnumC6586d0("UINT32", 11, 11, bVar, enumC6625q04);
        f102954q = enumC6586d012;
        EnumC6625q0 enumC6625q09 = EnumC6625q0.f103159l;
        EnumC6586d0 enumC6586d013 = new EnumC6586d0("ENUM", 12, 12, bVar, enumC6625q09);
        f102955r = enumC6586d013;
        EnumC6586d0 enumC6586d014 = new EnumC6586d0("SFIXED32", 13, 13, bVar, enumC6625q04);
        f102956s = enumC6586d014;
        EnumC6586d0 enumC6586d015 = new EnumC6586d0("SFIXED64", 14, 14, bVar, enumC6625q03);
        f102957t = enumC6586d015;
        EnumC6586d0 enumC6586d016 = new EnumC6586d0("SINT32", 15, 15, bVar, enumC6625q04);
        f102958u = enumC6586d016;
        EnumC6586d0 enumC6586d017 = new EnumC6586d0("SINT64", 16, 16, bVar, enumC6625q03);
        f102959v = enumC6586d017;
        EnumC6586d0 enumC6586d018 = new EnumC6586d0("GROUP", 17, 17, bVar, enumC6625q07);
        f102960w = enumC6586d018;
        b bVar2 = b.VECTOR;
        EnumC6586d0 enumC6586d019 = new EnumC6586d0("DOUBLE_LIST", 18, 18, bVar2, enumC6625q0);
        f102961x = enumC6586d019;
        EnumC6586d0 enumC6586d020 = new EnumC6586d0("FLOAT_LIST", 19, 19, bVar2, enumC6625q02);
        f102963y = enumC6586d020;
        EnumC6586d0 enumC6586d021 = new EnumC6586d0("INT64_LIST", 20, 20, bVar2, enumC6625q03);
        f102965z = enumC6586d021;
        EnumC6586d0 enumC6586d022 = new EnumC6586d0("UINT64_LIST", 21, 21, bVar2, enumC6625q03);
        f102912A = enumC6586d022;
        EnumC6586d0 enumC6586d023 = new EnumC6586d0("INT32_LIST", 22, 22, bVar2, enumC6625q04);
        f102913B = enumC6586d023;
        EnumC6586d0 enumC6586d024 = new EnumC6586d0("FIXED64_LIST", 23, 23, bVar2, enumC6625q03);
        f102914C = enumC6586d024;
        EnumC6586d0 enumC6586d025 = new EnumC6586d0("FIXED32_LIST", 24, 24, bVar2, enumC6625q04);
        f102915D = enumC6586d025;
        EnumC6586d0 enumC6586d026 = new EnumC6586d0("BOOL_LIST", 25, 25, bVar2, enumC6625q05);
        f102916E = enumC6586d026;
        EnumC6586d0 enumC6586d027 = new EnumC6586d0("STRING_LIST", 26, 26, bVar2, enumC6625q06);
        f102917F = enumC6586d027;
        EnumC6586d0 enumC6586d028 = new EnumC6586d0("MESSAGE_LIST", 27, 27, bVar2, enumC6625q07);
        f102918G = enumC6586d028;
        EnumC6586d0 enumC6586d029 = new EnumC6586d0("BYTES_LIST", 28, 28, bVar2, enumC6625q08);
        f102919H = enumC6586d029;
        EnumC6586d0 enumC6586d030 = new EnumC6586d0("UINT32_LIST", 29, 29, bVar2, enumC6625q04);
        f102921I = enumC6586d030;
        EnumC6586d0 enumC6586d031 = new EnumC6586d0("ENUM_LIST", 30, 30, bVar2, enumC6625q09);
        f102922J = enumC6586d031;
        EnumC6586d0 enumC6586d032 = new EnumC6586d0("SFIXED32_LIST", 31, 31, bVar2, enumC6625q04);
        f102923K = enumC6586d032;
        EnumC6586d0 enumC6586d033 = new EnumC6586d0("SFIXED64_LIST", 32, 32, bVar2, enumC6625q03);
        f102924L = enumC6586d033;
        EnumC6586d0 enumC6586d034 = new EnumC6586d0("SINT32_LIST", 33, 33, bVar2, enumC6625q04);
        f102925M = enumC6586d034;
        EnumC6586d0 enumC6586d035 = new EnumC6586d0("SINT64_LIST", 34, 34, bVar2, enumC6625q03);
        f102927N = enumC6586d035;
        b bVar3 = b.PACKED_VECTOR;
        EnumC6586d0 enumC6586d036 = new EnumC6586d0("DOUBLE_LIST_PACKED", 35, 35, bVar3, enumC6625q0);
        f102928O = enumC6586d036;
        EnumC6586d0 enumC6586d037 = new EnumC6586d0("FLOAT_LIST_PACKED", 36, 36, bVar3, enumC6625q02);
        f102929P = enumC6586d037;
        EnumC6586d0 enumC6586d038 = new EnumC6586d0("INT64_LIST_PACKED", 37, 37, bVar3, enumC6625q03);
        f102930Q = enumC6586d038;
        EnumC6586d0 enumC6586d039 = new EnumC6586d0("UINT64_LIST_PACKED", 38, 38, bVar3, enumC6625q03);
        f102931R = enumC6586d039;
        EnumC6586d0 enumC6586d040 = new EnumC6586d0("INT32_LIST_PACKED", 39, 39, bVar3, enumC6625q04);
        f102932S = enumC6586d040;
        EnumC6586d0 enumC6586d041 = new EnumC6586d0("FIXED64_LIST_PACKED", 40, 40, bVar3, enumC6625q03);
        f102933T = enumC6586d041;
        EnumC6586d0 enumC6586d042 = new EnumC6586d0("FIXED32_LIST_PACKED", 41, 41, bVar3, enumC6625q04);
        f102935X = enumC6586d042;
        EnumC6586d0 enumC6586d043 = new EnumC6586d0("BOOL_LIST_PACKED", 42, 42, bVar3, enumC6625q05);
        f102936Y = enumC6586d043;
        EnumC6586d0 enumC6586d044 = new EnumC6586d0("UINT32_LIST_PACKED", 43, 43, bVar3, enumC6625q04);
        f102937Z = enumC6586d044;
        EnumC6586d0 enumC6586d045 = new EnumC6586d0("ENUM_LIST_PACKED", 44, 44, bVar3, enumC6625q09);
        f102938b1 = enumC6586d045;
        EnumC6586d0 enumC6586d046 = new EnumC6586d0("SFIXED32_LIST_PACKED", 45, 45, bVar3, enumC6625q04);
        f102940d1 = enumC6586d046;
        EnumC6586d0 enumC6586d047 = new EnumC6586d0("SFIXED64_LIST_PACKED", 46, 46, bVar3, enumC6625q03);
        f102943g1 = enumC6586d047;
        EnumC6586d0 enumC6586d048 = new EnumC6586d0("SINT32_LIST_PACKED", 47, 47, bVar3, enumC6625q04);
        f102953p1 = enumC6586d048;
        EnumC6586d0 enumC6586d049 = new EnumC6586d0("SINT64_LIST_PACKED", 48, 48, bVar3, enumC6625q03);
        f102962x1 = enumC6586d049;
        EnumC6586d0 enumC6586d050 = new EnumC6586d0("GROUP_LIST", 49, 49, bVar2, enumC6625q07);
        f102964y1 = enumC6586d050;
        EnumC6586d0 enumC6586d051 = new EnumC6586d0("MAP", 50, 50, b.MAP, EnumC6625q0.f103151d);
        f102920H1 = enumC6586d051;
        f102939b2 = new EnumC6586d0[]{enumC6586d0, enumC6586d02, enumC6586d03, enumC6586d04, enumC6586d05, enumC6586d06, enumC6586d07, enumC6586d08, enumC6586d09, enumC6586d010, enumC6586d011, enumC6586d012, enumC6586d013, enumC6586d014, enumC6586d015, enumC6586d016, enumC6586d017, enumC6586d018, enumC6586d019, enumC6586d020, enumC6586d021, enumC6586d022, enumC6586d023, enumC6586d024, enumC6586d025, enumC6586d026, enumC6586d027, enumC6586d028, enumC6586d029, enumC6586d030, enumC6586d031, enumC6586d032, enumC6586d033, enumC6586d034, enumC6586d035, enumC6586d036, enumC6586d037, enumC6586d038, enumC6586d039, enumC6586d040, enumC6586d041, enumC6586d042, enumC6586d043, enumC6586d044, enumC6586d045, enumC6586d046, enumC6586d047, enumC6586d048, enumC6586d049, enumC6586d050, enumC6586d051};
        f102934V1 = new Type[0];
        EnumC6586d0[] enumC6586d0ArrValues = values();
        f102926M1 = new EnumC6586d0[enumC6586d0ArrValues.length];
        for (EnumC6586d0 enumC6586d052 : enumC6586d0ArrValues) {
            f102926M1[enumC6586d052.f102967b] = enumC6586d052;
        }
    }

    private EnumC6586d0(String str, int i7, int i8, b bVar, EnumC6625q0 enumC6625q0) {
        int i9;
        this.f102967b = i8;
        this.f102968c = bVar;
        this.f102966a = enumC6625q0;
        int i10 = a.f102971a[bVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f102969d = enumC6625q0.a();
        } else {
            this.f102969d = null;
        }
        this.f102970e = (bVar != b.SCALAR || (i9 = a.f102972b[enumC6625q0.ordinal()]) == 1 || i9 == 2 || i9 == 3) ? false : true;
    }

    public static EnumC6586d0 a(int i7) {
        if (i7 < 0) {
            return null;
        }
        EnumC6586d0[] enumC6586d0Arr = f102926M1;
        if (i7 >= enumC6586d0Arr.length) {
            return null;
        }
        return enumC6586d0Arr[i7];
    }

    private static Type b(Class<?> cls) {
        for (Type type : cls.getGenericInterfaces()) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        Type genericSuperclass = cls.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static Type d(Class<?> cls, Type[] typeArr) {
        while (true) {
            int i7 = 0;
            if (cls == List.class) {
                if (typeArr.length == 1) {
                    return typeArr[0];
                }
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
            Type typeB = b(cls);
            if (!(typeB instanceof ParameterizedType)) {
                typeArr = f102934V1;
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i7 >= length) {
                        cls = cls.getSuperclass();
                        break;
                    }
                    Class<?> cls2 = interfaces[i7];
                    if (List.class.isAssignableFrom(cls2)) {
                        cls = cls2;
                        break;
                    }
                    i7++;
                }
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) typeB;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i8 = 0; i8 < actualTypeArguments.length; i8++) {
                    Type type = actualTypeArguments[i8];
                    if (type instanceof TypeVariable) {
                        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                        if (typeArr.length != typeParameters.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        for (int i9 = 0; i9 < typeParameters.length; i9++) {
                            if (type == typeParameters[i9]) {
                                actualTypeArguments[i8] = typeArr[i9];
                            }
                        }
                        throw new RuntimeException("Unable to find replacement for " + type);
                    }
                }
                cls = (Class) parameterizedType.getRawType();
                typeArr = actualTypeArguments;
            }
        }
    }

    private boolean m(Field field) {
        Class<?> type = field.getType();
        if (!this.f102966a.c().isAssignableFrom(type)) {
            return false;
        }
        Type[] actualTypeArguments = f102934V1;
        if (field.getGenericType() instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        Type typeD = d(type, actualTypeArguments);
        if (typeD instanceof Class) {
            return this.f102969d.isAssignableFrom((Class) typeD);
        }
        return true;
    }

    public static EnumC6586d0 valueOf(String str) {
        return (EnumC6586d0) Enum.valueOf(EnumC6586d0.class, str);
    }

    public static EnumC6586d0[] values() {
        return (EnumC6586d0[]) f102939b2.clone();
    }

    public EnumC6625q0 c() {
        return this.f102966a;
    }

    public int e() {
        return this.f102967b;
    }

    public boolean f() {
        return this.f102968c.a();
    }

    public boolean g() {
        return this.f102968c == b.MAP;
    }

    public boolean h() {
        return this.f102970e;
    }

    public boolean i() {
        return this.f102968c == b.SCALAR;
    }

    public boolean k(Field field) {
        return b.VECTOR.equals(this.f102968c) ? m(field) : this.f102966a.c().isAssignableFrom(field.getType());
    }

    public boolean p() {
        return b.PACKED_VECTOR.equals(this.f102968c);
    }
}
