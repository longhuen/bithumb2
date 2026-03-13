package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.G;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f143563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f143564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f143565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f143566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f143567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f143568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f143569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f143570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f143571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f143572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f143573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143582v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @I5.f
    @NotNull
    public static final d f143583w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<a.C1273a> f143584x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<a.C1273a> f143585y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f143586z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f143587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<c> f143588b;

    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.d$a$a, reason: collision with other inner class name */
        private static final class C1273a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f143589a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            private final String f143590b;

            public C1273a(int i7, @NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.f143589a = i7;
                this.f143590b = name;
            }

            public final int a() {
                return this.f143589a;
            }

            @NotNull
            public final String b() {
                return this.f143590b;
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int j() {
            int i7 = d.f143563c;
            d.f143563c <<= 1;
            return i7;
        }

        public final int b() {
            return d.f143570j;
        }

        public final int c() {
            return d.f143571k;
        }

        public final int d() {
            return d.f143568h;
        }

        public final int e() {
            return d.f143564d;
        }

        public final int f() {
            return d.f143567g;
        }

        public final int g() {
            return d.f143565e;
        }

        public final int h() {
            return d.f143566f;
        }

        public final int i() {
            return d.f143569i;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C1273a c1273a;
        a.C1273a c1273a2;
        a aVar = new a(null);
        f143586z = aVar;
        f143563c = 1;
        int iJ = aVar.j();
        f143564d = iJ;
        int iJ2 = aVar.j();
        f143565e = iJ2;
        int iJ3 = aVar.j();
        f143566f = iJ3;
        int iJ4 = aVar.j();
        f143567g = iJ4;
        int iJ5 = aVar.j();
        f143568h = iJ5;
        int iJ6 = aVar.j();
        f143569i = iJ6;
        int iJ7 = aVar.j() - 1;
        f143570j = iJ7;
        int i7 = iJ | iJ2 | iJ3;
        f143571k = i7;
        int i8 = iJ2 | iJ5 | iJ6;
        f143572l = i8;
        int i9 = iJ5 | iJ6;
        f143573m = i9;
        int i10 = 2;
        f143574n = new d(iJ7, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143575o = new d(i9, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143576p = new d(iJ, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143577q = new d(iJ2, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143578r = new d(iJ3, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143579s = new d(i7, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143580t = new d(iJ4, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143581u = new d(iJ5, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143582v = new d(iJ6, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f143583w = new d(i8, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        Field[] fields = d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "T::class.java.fields");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field it : fields) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (Modifier.isStatic(it.getModifiers())) {
                arrayList.add(it);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field : arrayList) {
            Object obj = field.get(null);
            if (!(obj instanceof d)) {
                obj = null;
            }
            d dVar = (d) obj;
            if (dVar != null) {
                int i11 = dVar.f143587a;
                Intrinsics.checkNotNullExpressionValue(field, "field");
                String name = field.getName();
                Intrinsics.checkNotNullExpressionValue(name, "field.name");
                c1273a2 = new a.C1273a(i11, name);
            } else {
                c1273a2 = null;
            }
            if (c1273a2 != null) {
                arrayList2.add(c1273a2);
            }
        }
        f143584x = arrayList2;
        Field[] fields2 = d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field it2 : fields2) {
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            if (Modifier.isStatic(it2.getModifiers())) {
                arrayList3.add(it2);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            Field it3 = (Field) obj2;
            Intrinsics.checkNotNullExpressionValue(it3, "it");
            if (Intrinsics.g(it3.getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field2 : arrayList4) {
            Object obj3 = field2.get(null);
            if (obj3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                Intrinsics.checkNotNullExpressionValue(field2, "field");
                String name2 = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "field.name");
                c1273a = new a.C1273a(iIntValue, name2);
            } else {
                c1273a = null;
            }
            if (c1273a != null) {
                arrayList5.add(c1273a);
            }
        }
        f143585y = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(int i7, @NotNull List<? extends c> excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.f143588b = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i7 &= ~((c) it.next()).a();
        }
        this.f143587a = i7;
    }

    public final boolean a(int i7) {
        return (i7 & this.f143587a) != 0;
    }

    @NotNull
    public final List<c> l() {
        return this.f143588b;
    }

    public final int m() {
        return this.f143587a;
    }

    @Nullable
    public final d n(int i7) {
        int i8 = i7 & this.f143587a;
        if (i8 == 0) {
            return null;
        }
        return new d(i8, this.f143588b);
    }

    @NotNull
    public String toString() {
        Object next;
        Iterator<T> it = f143584x.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a.C1273a) next).a() == this.f143587a) {
                break;
            }
        }
        a.C1273a c1273a = (a.C1273a) next;
        String strB = c1273a != null ? c1273a.b() : null;
        if (strB == null) {
            List<a.C1273a> list = f143585y;
            ArrayList arrayList = new ArrayList();
            for (a.C1273a c1273a2 : list) {
                String strB2 = a(c1273a2.a()) ? c1273a2.b() : null;
                if (strB2 != null) {
                    arrayList.add(strB2);
                }
            }
            strB = CollectionsKt___CollectionsKt.o3(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strB + ", " + this.f143588b + ')';
    }

    public /* synthetic */ d(int i7, List list, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, (i8 & 2) != 0 ? G.H() : list);
    }
}
