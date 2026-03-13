package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1925p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC1925p0 f21032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC1925p0 f21033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC1925p0 f21034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC1925p0 f21035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC1925p0 f21036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC1925p0 f21037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC1925p0 f21038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC1925p0 f21039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC1925p0 f21040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC1925p0 f21041m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ EnumC1925p0[] f21042n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f21043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f21044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f21045c;

    static {
        EnumC1925p0 enumC1925p0 = new EnumC1925p0("VOID", 0, Void.class, Void.class, null);
        f21032d = enumC1925p0;
        Class cls = Integer.TYPE;
        EnumC1925p0 enumC1925p02 = new EnumC1925p0("INT", 1, cls, Integer.class, 0);
        f21033e = enumC1925p02;
        EnumC1925p0 enumC1925p03 = new EnumC1925p0("LONG", 2, Long.TYPE, Long.class, 0L);
        f21034f = enumC1925p03;
        EnumC1925p0 enumC1925p04 = new EnumC1925p0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f21035g = enumC1925p04;
        EnumC1925p0 enumC1925p05 = new EnumC1925p0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        f21036h = enumC1925p05;
        EnumC1925p0 enumC1925p06 = new EnumC1925p0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f21037i = enumC1925p06;
        EnumC1925p0 enumC1925p07 = new EnumC1925p0("STRING", 6, String.class, String.class, "");
        f21038j = enumC1925p07;
        EnumC1925p0 enumC1925p08 = new EnumC1925p0("BYTE_STRING", 7, AbstractC1936u.class, AbstractC1936u.class, AbstractC1936u.f21075e);
        f21039k = enumC1925p08;
        EnumC1925p0 enumC1925p09 = new EnumC1925p0("ENUM", 8, cls, Integer.class, null);
        f21040l = enumC1925p09;
        EnumC1925p0 enumC1925p010 = new EnumC1925p0(OPProperty.MESSAGE, 9, Object.class, Object.class, null);
        f21041m = enumC1925p010;
        f21042n = new EnumC1925p0[]{enumC1925p0, enumC1925p02, enumC1925p03, enumC1925p04, enumC1925p05, enumC1925p06, enumC1925p07, enumC1925p08, enumC1925p09, enumC1925p010};
    }

    private EnumC1925p0(String str, int i7, Class cls, Class cls2, Object obj) {
        this.f21043a = cls;
        this.f21044b = cls2;
        this.f21045c = obj;
    }

    public static EnumC1925p0 valueOf(String str) {
        return (EnumC1925p0) Enum.valueOf(EnumC1925p0.class, str);
    }

    public static EnumC1925p0[] values() {
        return (EnumC1925p0[]) f21042n.clone();
    }

    public Class<?> a() {
        return this.f21044b;
    }

    public Object b() {
        return this.f21045c;
    }

    public Class<?> c() {
        return this.f21043a;
    }

    public boolean d(Class<?> cls) {
        return this.f21043a.isAssignableFrom(cls);
    }
}
