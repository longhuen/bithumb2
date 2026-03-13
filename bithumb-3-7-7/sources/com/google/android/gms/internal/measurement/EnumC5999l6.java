package com.google.android.gms.internal.measurement;

import com.raonsecure.common.property.OPProperty;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5999l6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC5999l6 f96146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC5999l6 f96147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC5999l6 f96148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC5999l6 f96149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC5999l6 f96150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC5999l6 f96151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC5999l6 f96152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC5999l6 f96153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC5999l6 f96154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC5999l6 f96155k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC5999l6 f96156l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC5999l6 f96157m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC5999l6 f96158n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumC5999l6 f96159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final EnumC5999l6 f96160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final EnumC5999l6 f96161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final EnumC5999l6 f96162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final EnumC5999l6 f96163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ EnumC5999l6[] f96164t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC6008m6 f96165a;

    static {
        EnumC5999l6 enumC5999l6 = new EnumC5999l6("DOUBLE", 0, EnumC6008m6.DOUBLE, 1);
        f96146b = enumC5999l6;
        EnumC5999l6 enumC5999l62 = new EnumC5999l6("FLOAT", 1, EnumC6008m6.FLOAT, 5);
        f96147c = enumC5999l62;
        EnumC6008m6 enumC6008m6 = EnumC6008m6.LONG;
        EnumC5999l6 enumC5999l63 = new EnumC5999l6("INT64", 2, enumC6008m6, 0);
        f96148d = enumC5999l63;
        EnumC5999l6 enumC5999l64 = new EnumC5999l6("UINT64", 3, enumC6008m6, 0);
        f96149e = enumC5999l64;
        EnumC6008m6 enumC6008m62 = EnumC6008m6.INT;
        EnumC5999l6 enumC5999l65 = new EnumC5999l6("INT32", 4, enumC6008m62, 0);
        f96150f = enumC5999l65;
        EnumC5999l6 enumC5999l66 = new EnumC5999l6("FIXED64", 5, enumC6008m6, 1);
        f96151g = enumC5999l66;
        EnumC5999l6 enumC5999l67 = new EnumC5999l6("FIXED32", 6, enumC6008m62, 5);
        f96152h = enumC5999l67;
        EnumC5999l6 enumC5999l68 = new EnumC5999l6("BOOL", 7, EnumC6008m6.BOOLEAN, 0);
        f96153i = enumC5999l68;
        EnumC5999l6 enumC5999l69 = new EnumC5999l6("STRING", 8, EnumC6008m6.STRING, 2);
        f96154j = enumC5999l69;
        EnumC6008m6 enumC6008m63 = EnumC6008m6.MESSAGE;
        EnumC5999l6 enumC5999l610 = new EnumC5999l6("GROUP", 9, enumC6008m63, 3);
        f96155k = enumC5999l610;
        EnumC5999l6 enumC5999l611 = new EnumC5999l6(OPProperty.MESSAGE, 10, enumC6008m63, 2);
        f96156l = enumC5999l611;
        EnumC5999l6 enumC5999l612 = new EnumC5999l6("BYTES", 11, EnumC6008m6.BYTE_STRING, 2);
        f96157m = enumC5999l612;
        EnumC5999l6 enumC5999l613 = new EnumC5999l6("UINT32", 12, enumC6008m62, 0);
        f96158n = enumC5999l613;
        EnumC5999l6 enumC5999l614 = new EnumC5999l6("ENUM", 13, EnumC6008m6.ENUM, 0);
        f96159o = enumC5999l614;
        EnumC5999l6 enumC5999l615 = new EnumC5999l6("SFIXED32", 14, enumC6008m62, 5);
        f96160p = enumC5999l615;
        EnumC5999l6 enumC5999l616 = new EnumC5999l6("SFIXED64", 15, enumC6008m6, 1);
        f96161q = enumC5999l616;
        EnumC5999l6 enumC5999l617 = new EnumC5999l6("SINT32", 16, enumC6008m62, 0);
        f96162r = enumC5999l617;
        EnumC5999l6 enumC5999l618 = new EnumC5999l6("SINT64", 17, enumC6008m6, 0);
        f96163s = enumC5999l618;
        f96164t = new EnumC5999l6[]{enumC5999l6, enumC5999l62, enumC5999l63, enumC5999l64, enumC5999l65, enumC5999l66, enumC5999l67, enumC5999l68, enumC5999l69, enumC5999l610, enumC5999l611, enumC5999l612, enumC5999l613, enumC5999l614, enumC5999l615, enumC5999l616, enumC5999l617, enumC5999l618};
    }

    private EnumC5999l6(String str, int i7, EnumC6008m6 enumC6008m6, int i8) {
        this.f96165a = enumC6008m6;
    }

    public static EnumC5999l6[] values() {
        return (EnumC5999l6[]) f96164t.clone();
    }

    public final EnumC6008m6 a() {
        return this.f96165a;
    }
}
