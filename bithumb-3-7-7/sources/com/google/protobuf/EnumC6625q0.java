package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.raonsecure.common.property.OPProperty;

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
/* JADX INFO: renamed from: com.google.protobuf.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC6625q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC6625q0 f103151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC6625q0 f103152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC6625q0 f103153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC6625q0 f103154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC6625q0 f103155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC6625q0 f103156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC6625q0 f103157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC6625q0 f103158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC6625q0 f103159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC6625q0 f103160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ EnumC6625q0[] f103161n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f103162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f103163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f103164c;

    static {
        EnumC6625q0 enumC6625q0 = new EnumC6625q0("VOID", 0, Void.class, Void.class, null);
        f103151d = enumC6625q0;
        Class cls = Integer.TYPE;
        EnumC6625q0 enumC6625q02 = new EnumC6625q0("INT", 1, cls, Integer.class, 0);
        f103152e = enumC6625q02;
        EnumC6625q0 enumC6625q03 = new EnumC6625q0("LONG", 2, Long.TYPE, Long.class, 0L);
        f103153f = enumC6625q03;
        EnumC6625q0 enumC6625q04 = new EnumC6625q0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f103154g = enumC6625q04;
        EnumC6625q0 enumC6625q05 = new EnumC6625q0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        f103155h = enumC6625q05;
        EnumC6625q0 enumC6625q06 = new EnumC6625q0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f103156i = enumC6625q06;
        EnumC6625q0 enumC6625q07 = new EnumC6625q0("STRING", 6, String.class, String.class, "");
        f103157j = enumC6625q07;
        EnumC6625q0 enumC6625q08 = new EnumC6625q0("BYTE_STRING", 7, AbstractC6634u.class, AbstractC6634u.class, AbstractC6634u.f103191e);
        f103158k = enumC6625q08;
        EnumC6625q0 enumC6625q09 = new EnumC6625q0("ENUM", 8, cls, Integer.class, null);
        f103159l = enumC6625q09;
        EnumC6625q0 enumC6625q010 = new EnumC6625q0(OPProperty.MESSAGE, 9, Object.class, Object.class, null);
        f103160m = enumC6625q010;
        f103161n = new EnumC6625q0[]{enumC6625q0, enumC6625q02, enumC6625q03, enumC6625q04, enumC6625q05, enumC6625q06, enumC6625q07, enumC6625q08, enumC6625q09, enumC6625q010};
    }

    private EnumC6625q0(String str, int i7, Class cls, Class cls2, Object obj) {
        this.f103162a = cls;
        this.f103163b = cls2;
        this.f103164c = obj;
    }

    public static EnumC6625q0 valueOf(String str) {
        return (EnumC6625q0) Enum.valueOf(EnumC6625q0.class, str);
    }

    public static EnumC6625q0[] values() {
        return (EnumC6625q0[]) f103161n.clone();
    }

    public Class<?> a() {
        return this.f103163b;
    }

    public Object b() {
        return this.f103164c;
    }

    public Class<?> c() {
        return this.f103162a;
    }

    public boolean d(Class<?> cls) {
        return this.f103162a.isAssignableFrom(cls);
    }
}
