package com.google.android.gms.internal.measurement;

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
/* JADX INFO: loaded from: classes4.dex */
public final class V4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V4 f95926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V4 f95927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V4 f95928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V4 f95929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V4 f95930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V4 f95931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V4 f95932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V4 f95933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final V4 f95934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final V4 f95935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ V4[] f95936n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f95937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f95938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f95939c;

    static {
        V4 v42 = new V4("VOID", 0, Void.class, Void.class, null);
        f95926d = v42;
        Class cls = Integer.TYPE;
        V4 v43 = new V4("INT", 1, cls, Integer.class, 0);
        f95927e = v43;
        V4 v44 = new V4("LONG", 2, Long.TYPE, Long.class, 0L);
        f95928f = v44;
        V4 v45 = new V4("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f95929g = v45;
        V4 v46 = new V4("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        f95930h = v46;
        V4 v47 = new V4("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f95931i = v47;
        V4 v48 = new V4("STRING", 6, String.class, String.class, "");
        f95932j = v48;
        V4 v49 = new V4("BYTE_STRING", 7, AbstractC5997l4.class, AbstractC5997l4.class, AbstractC5997l4.f96142b);
        f95933k = v49;
        V4 v410 = new V4("ENUM", 8, cls, Integer.class, null);
        f95934l = v410;
        V4 v411 = new V4(OPProperty.MESSAGE, 9, Object.class, Object.class, null);
        f95935m = v411;
        f95936n = new V4[]{v42, v43, v44, v45, v46, v47, v48, v49, v410, v411};
    }

    private V4(String str, int i7, Class cls, Class cls2, Object obj) {
        this.f95937a = cls;
        this.f95938b = cls2;
        this.f95939c = obj;
    }

    public static V4[] values() {
        return (V4[]) f95936n.clone();
    }

    public final Class a() {
        return this.f95938b;
    }
}
