package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1883b0.c;
import androidx.datastore.preferences.protobuf.C1919n0;
import androidx.datastore.preferences.protobuf.C1928q0;
import androidx.datastore.preferences.protobuf.G0;
import androidx.datastore.preferences.protobuf.P1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1883b0<T extends c<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f20772d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1883b0 f20773e = new C1883b0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1914l1<T, Object> f20774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20776c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20778b;

        static {
            int[] iArr = new int[P1.b.values().length];
            f20778b = iArr;
            try {
                iArr[P1.b.f20614c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20778b[P1.b.f20615d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20778b[P1.b.f20616e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20778b[P1.b.f20617f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20778b[P1.b.f20618g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20778b[P1.b.f20619h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20778b[P1.b.f20620i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20778b[P1.b.f20621j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20778b[P1.b.f20623l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20778b[P1.b.f20624m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20778b[P1.b.f20622k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20778b[P1.b.f20625n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20778b[P1.b.f20626o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20778b[P1.b.f20628q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20778b[P1.b.f20629r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20778b[P1.b.f20630s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20778b[P1.b.f20631t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f20778b[P1.b.f20627p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[P1.c.values().length];
            f20777a = iArr2;
            try {
                iArr2[P1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f20777a[P1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f20777a[P1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f20777a[P1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f20777a[P1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f20777a[P1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f20777a[P1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f20777a[P1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f20777a[P1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$b */
    static final class b<T extends c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C1914l1<T, Object> f20779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20782d;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d() {
            if (this.f20781c) {
                return;
            }
            this.f20779a = C1883b0.l(this.f20779a, true);
            this.f20781c = true;
        }

        public static <T extends c<T>> b<T> e(C1883b0<T> c1883b0) {
            b<T> bVar = new b<>(C1883b0.l(((C1883b0) c1883b0).f20774a, true));
            ((b) bVar).f20780b = ((C1883b0) c1883b0).f20776c;
            return bVar;
        }

        private void o(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof C1928q0) {
                value = ((C1928q0) value).p();
            }
            if (key.j()) {
                Object objG = g(key);
                if (objG == null) {
                    objG = new ArrayList();
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    ((List) objG).add(C1883b0.n(it.next()));
                }
                this.f20779a.put(key, objG);
                return;
            }
            if (key.o() != P1.c.MESSAGE) {
                this.f20779a.put(key, C1883b0.n(value));
                return;
            }
            Object objG2 = g(key);
            if (objG2 == null) {
                this.f20779a.put(key, C1883b0.n(value));
            } else if (objG2 instanceof G0.a) {
                key.G((G0.a) objG2, (G0) value);
            } else {
                this.f20779a.put(key, key.G(((G0) objG2).toBuilder(), (G0) value).build());
            }
        }

        private static Object p(Object obj) {
            return obj instanceof G0.a ? ((G0.a) obj).build() : obj;
        }

        private static <T extends c<T>> Object q(T t7, Object obj) {
            if (obj == null || t7.o() != P1.c.MESSAGE) {
                return obj;
            }
            if (!t7.j()) {
                return p(obj);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                Object obj2 = arrayList.get(i7);
                Object objP = p(obj2);
                if (objP != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i7, objP);
                }
            }
            return arrayList;
        }

        private static <T extends c<T>> void r(C1914l1<T, Object> c1914l1) {
            for (int i7 = 0; i7 < c1914l1.o(); i7++) {
                s(c1914l1.n(i7));
            }
            Iterator it = c1914l1.q().iterator();
            while (it.hasNext()) {
                s((Map.Entry) it.next());
            }
        }

        private static <T extends c<T>> void s(Map.Entry<T, Object> entry) {
            entry.setValue(q(entry.getKey(), entry.getValue()));
        }

        private static void v(P1.b bVar, Object obj) {
            if (C1883b0.G(bVar, obj)) {
                return;
            }
            if (bVar.a() != P1.c.MESSAGE || !(obj instanceof G0.a)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }

        public void a(T t7, Object obj) {
            List arrayList;
            d();
            if (!t7.j()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f20782d = this.f20782d || (obj instanceof G0.a);
            v(t7.l(), obj);
            Object objG = g(t7);
            if (objG == null) {
                arrayList = new ArrayList();
                this.f20779a.put(t7, arrayList);
            } else {
                arrayList = (List) objG;
            }
            arrayList.add(obj);
        }

        public C1883b0<T> b() {
            if (this.f20779a.isEmpty()) {
                return C1883b0.s();
            }
            this.f20781c = false;
            C1914l1<T, Object> c1914l1L = this.f20779a;
            if (this.f20782d) {
                c1914l1L = C1883b0.l(c1914l1L, false);
                r(c1914l1L);
            }
            C1883b0<T> c1883b0 = new C1883b0<>(c1914l1L, null);
            ((C1883b0) c1883b0).f20776c = this.f20780b;
            return c1883b0;
        }

        public void c(T t7) {
            d();
            this.f20779a.remove(t7);
            if (this.f20779a.isEmpty()) {
                this.f20780b = false;
            }
        }

        public Map<T, Object> f() {
            if (!this.f20780b) {
                return this.f20779a.t() ? this.f20779a : Collections.unmodifiableMap(this.f20779a);
            }
            C1914l1 c1914l1L = C1883b0.l(this.f20779a, false);
            if (this.f20779a.t()) {
                c1914l1L.u();
            } else {
                r(c1914l1L);
            }
            return c1914l1L;
        }

        public Object g(T t7) {
            return q(t7, h(t7));
        }

        Object h(T t7) {
            Object obj = this.f20779a.get(t7);
            return obj instanceof C1928q0 ? ((C1928q0) obj).p() : obj;
        }

        public Object i(T t7, int i7) {
            if (this.f20782d) {
                d();
            }
            return p(j(t7, i7));
        }

        Object j(T t7, int i7) {
            if (!t7.j()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objH = h(t7);
            if (objH != null) {
                return ((List) objH).get(i7);
            }
            throw new IndexOutOfBoundsException();
        }

        public int k(T t7) {
            if (!t7.j()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objG = g(t7);
            if (objG == null) {
                return 0;
            }
            return ((List) objG).size();
        }

        public boolean l(T t7) {
            if (t7.j()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f20779a.get(t7) != null;
        }

        public boolean m() {
            for (int i7 = 0; i7 < this.f20779a.o(); i7++) {
                if (!C1883b0.F(this.f20779a.n(i7))) {
                    return false;
                }
            }
            Iterator it = this.f20779a.q().iterator();
            while (it.hasNext()) {
                if (!C1883b0.F((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void n(C1883b0<T> c1883b0) {
            d();
            for (int i7 = 0; i7 < ((C1883b0) c1883b0).f20774a.o(); i7++) {
                o(((C1883b0) c1883b0).f20774a.n(i7));
            }
            Iterator it = ((C1883b0) c1883b0).f20774a.q().iterator();
            while (it.hasNext()) {
                o((Map.Entry) it.next());
            }
        }

        public void t(T t7, Object obj) {
            d();
            if (!t7.j()) {
                v(t7.l(), obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                for (Object obj2 : arrayList) {
                    v(t7.l(), obj2);
                    this.f20782d = this.f20782d || (obj2 instanceof G0.a);
                }
                obj = arrayList;
            }
            if (obj instanceof C1928q0) {
                this.f20780b = true;
            }
            this.f20782d = this.f20782d || (obj instanceof G0.a);
            this.f20779a.put(t7, obj);
        }

        public void u(T t7, int i7, Object obj) {
            d();
            if (!t7.j()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f20782d = this.f20782d || (obj instanceof G0.a);
            Object objG = g(t7);
            if (objG == null) {
                throw new IndexOutOfBoundsException();
            }
            v(t7.l(), obj);
            ((List) objG).set(i7, obj);
        }

        private b() {
            this(C1914l1.v(16));
        }

        private b(C1914l1<T, Object> c1914l1) {
            this.f20779a = c1914l1;
            this.f20781c = true;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$c */
    public interface c<T extends c<T>> extends Comparable<T> {
        G0.a G(G0.a aVar, G0 g02);

        int getNumber();

        boolean j();

        P1.b l();

        P1.c o();

        boolean p();

        C1919n0.d<?> q();
    }

    /* synthetic */ C1883b0(C1914l1 c1914l1, a aVar) {
        this(c1914l1);
    }

    static int A(P1.b bVar, boolean z7) {
        if (z7) {
            return 2;
        }
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean F(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.o() == P1.c.MESSAGE) {
            if (key.j()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((G0) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof G0)) {
                    if (value instanceof C1928q0) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((G0) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean G(P1.b bVar, Object obj) {
        C1919n0.d(obj);
        switch (a.f20777a[bVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC1936u) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof C1919n0.c);
            case 9:
                return (obj instanceof G0) || (obj instanceof C1928q0);
            default:
                return false;
        }
    }

    private void K(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C1928q0) {
            value = ((C1928q0) value).p();
        }
        if (key.j()) {
            Object objU = u(key);
            if (objU == null) {
                objU = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objU).add(n(it.next()));
            }
            this.f20774a.put(key, objU);
            return;
        }
        if (key.o() != P1.c.MESSAGE) {
            this.f20774a.put(key, n(value));
            return;
        }
        Object objU2 = u(key);
        if (objU2 == null) {
            this.f20774a.put(key, n(value));
        } else {
            this.f20774a.put(key, key.G(((G0) objU2).toBuilder(), (G0) value).build());
        }
    }

    public static <T extends c<T>> b<T> L() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> C1883b0<T> M() {
        return new C1883b0<>();
    }

    public static Object N(AbstractC1942x abstractC1942x, P1.b bVar, boolean z7) throws IOException {
        return z7 ? P1.d(abstractC1942x, bVar, P1.d.f20647b) : P1.d(abstractC1942x, bVar, P1.d.f20646a);
    }

    private void Q(P1.b bVar, Object obj) {
        if (!G(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    static void R(CodedOutputStream codedOutputStream, P1.b bVar, int i7, Object obj) throws IOException {
        if (bVar == P1.b.f20623l) {
            codedOutputStream.F1(i7, (G0) obj);
        } else {
            codedOutputStream.g2(i7, A(bVar, false));
            S(codedOutputStream, bVar, obj);
        }
    }

    static void S(CodedOutputStream codedOutputStream, P1.b bVar, Object obj) throws IOException {
        switch (a.f20778b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.A1(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.E1(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.K1(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.i2(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.J1(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.D1(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.C1(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.t1(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.H1((G0) obj);
                break;
            case 10:
                codedOutputStream.N1((G0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC1936u)) {
                    codedOutputStream.f2((String) obj);
                } else {
                    codedOutputStream.z1((AbstractC1936u) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC1936u)) {
                    codedOutputStream.w1((byte[]) obj);
                } else {
                    codedOutputStream.z1((AbstractC1936u) obj);
                }
                break;
            case 13:
                codedOutputStream.h2(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.b2(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.c2(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.d2(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.e2(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof C1919n0.c)) {
                    codedOutputStream.B1(((Integer) obj).intValue());
                } else {
                    codedOutputStream.B1(((C1919n0.c) obj).getNumber());
                }
                break;
        }
    }

    public static void T(c<?> cVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        P1.b bVarL = cVar.l();
        int number = cVar.getNumber();
        if (!cVar.j()) {
            if (obj instanceof C1928q0) {
                R(codedOutputStream, bVarL, number, ((C1928q0) obj).p());
                return;
            } else {
                R(codedOutputStream, bVarL, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!cVar.p()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                R(codedOutputStream, bVarL, number, it.next());
            }
            return;
        }
        codedOutputStream.g2(number, 2);
        Iterator it2 = list.iterator();
        int iP = 0;
        while (it2.hasNext()) {
            iP += p(bVarL, it2.next());
        }
        codedOutputStream.Z1(iP);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            S(codedOutputStream, bVarL, it3.next());
        }
    }

    private void V(Map.Entry<T, Object> entry, CodedOutputStream codedOutputStream) throws IOException {
        T key = entry.getKey();
        if (key.o() != P1.c.MESSAGE || key.j() || key.p()) {
            T(key, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof C1928q0) {
            value = ((C1928q0) value).p();
        }
        codedOutputStream.P1(entry.getKey().getNumber(), (G0) value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> C1914l1<T, Object> l(C1914l1<T, Object> c1914l1, boolean z7) {
        C1914l1<T, Object> c1914l1V = C1914l1.v(16);
        for (int i7 = 0; i7 < c1914l1.o(); i7++) {
            m(c1914l1V, c1914l1.n(i7), z7);
        }
        Iterator it = c1914l1.q().iterator();
        while (it.hasNext()) {
            m(c1914l1V, (Map.Entry) it.next(), z7);
        }
        return c1914l1V;
    }

    private static <T extends c<T>> void m(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z7) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C1928q0) {
            map.put(key, ((C1928q0) value).p());
        } else if (z7 && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object n(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int o(P1.b bVar, int i7, Object obj) {
        int iX0 = CodedOutputStream.X0(i7);
        if (bVar == P1.b.f20623l) {
            iX0 *= 2;
        }
        return iX0 + p(bVar, obj);
    }

    static int p(P1.b bVar, Object obj) {
        switch (a.f20778b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.j0(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.r0(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.z0(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.b1(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.x0(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.p0(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.n0(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.b0(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.u0((G0) obj);
            case 10:
                return obj instanceof C1928q0 ? CodedOutputStream.C0((C1928q0) obj) : CodedOutputStream.H0((G0) obj);
            case 11:
                return obj instanceof AbstractC1936u ? CodedOutputStream.h0((AbstractC1936u) obj) : CodedOutputStream.W0((String) obj);
            case 12:
                return obj instanceof AbstractC1936u ? CodedOutputStream.h0((AbstractC1936u) obj) : CodedOutputStream.d0((byte[]) obj);
            case 13:
                return CodedOutputStream.Z0(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.O0(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.Q0(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.S0(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.U0(((Long) obj).longValue());
            case 18:
                return obj instanceof C1919n0.c ? CodedOutputStream.l0(((C1919n0.c) obj).getNumber()) : CodedOutputStream.l0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int q(c<?> cVar, Object obj) {
        P1.b bVarL = cVar.l();
        int number = cVar.getNumber();
        if (!cVar.j()) {
            return o(bVarL, number, obj);
        }
        int iO = 0;
        if (cVar.p()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iO += p(bVarL, it.next());
            }
            return CodedOutputStream.X0(number) + iO + CodedOutputStream.L0(iO);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iO += o(bVarL, number, it2.next());
        }
        return iO;
    }

    public static <T extends c<T>> C1883b0<T> s() {
        return f20773e;
    }

    private int w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.o() != P1.c.MESSAGE || key.j() || key.p()) ? q(key, value) : value instanceof C1928q0 ? CodedOutputStream.A0(entry.getKey().getNumber(), (C1928q0) value) : CodedOutputStream.E0(entry.getKey().getNumber(), (G0) value);
    }

    public boolean B(T t7) {
        if (t7.j()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f20774a.get(t7) != null;
    }

    boolean C() {
        return this.f20774a.isEmpty();
    }

    public boolean D() {
        return this.f20775b;
    }

    public boolean E() {
        for (int i7 = 0; i7 < this.f20774a.o(); i7++) {
            if (!F(this.f20774a.n(i7))) {
                return false;
            }
        }
        Iterator it = this.f20774a.q().iterator();
        while (it.hasNext()) {
            if (!F((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> H() {
        return this.f20776c ? new C1928q0.c(this.f20774a.entrySet().iterator()) : this.f20774a.entrySet().iterator();
    }

    public void I() {
        if (this.f20775b) {
            return;
        }
        this.f20774a.u();
        this.f20775b = true;
    }

    public void J(C1883b0<T> c1883b0) {
        for (int i7 = 0; i7 < c1883b0.f20774a.o(); i7++) {
            K(c1883b0.f20774a.n(i7));
        }
        Iterator it = c1883b0.f20774a.q().iterator();
        while (it.hasNext()) {
            K((Map.Entry) it.next());
        }
    }

    public void O(T t7, Object obj) {
        if (!t7.j()) {
            Q(t7.l(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Q(t7.l(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C1928q0) {
            this.f20776c = true;
        }
        this.f20774a.put(t7, obj);
    }

    public void P(T t7, int i7, Object obj) {
        if (!t7.j()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(t7);
        if (objU == null) {
            throw new IndexOutOfBoundsException();
        }
        Q(t7.l(), obj);
        ((List) objU).set(i7, obj);
    }

    public void U(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.f20774a.o(); i7++) {
            V(this.f20774a.n(i7), codedOutputStream);
        }
        Iterator it = this.f20774a.q().iterator();
        while (it.hasNext()) {
            V((Map.Entry) it.next(), codedOutputStream);
        }
    }

    public void W(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.f20774a.o(); i7++) {
            Map.Entry<K, Object> entryN = this.f20774a.n(i7);
            T((c) entryN.getKey(), entryN.getValue(), codedOutputStream);
        }
        Iterator it = this.f20774a.q().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            T((c) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1883b0) {
            return this.f20774a.equals(((C1883b0) obj).f20774a);
        }
        return false;
    }

    public void h(T t7, Object obj) {
        List arrayList;
        if (!t7.j()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        Q(t7.l(), obj);
        Object objU = u(t7);
        if (objU == null) {
            arrayList = new ArrayList();
            this.f20774a.put(t7, arrayList);
        } else {
            arrayList = (List) objU;
        }
        arrayList.add(obj);
    }

    public int hashCode() {
        return this.f20774a.hashCode();
    }

    public void i() {
        this.f20774a.clear();
        this.f20776c = false;
    }

    public void j(T t7) {
        this.f20774a.remove(t7);
        if (this.f20774a.isEmpty()) {
            this.f20776c = false;
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C1883b0<T> clone() {
        C1883b0<T> c1883b0M = M();
        for (int i7 = 0; i7 < this.f20774a.o(); i7++) {
            Map.Entry<K, Object> entryN = this.f20774a.n(i7);
            c1883b0M.O((c) entryN.getKey(), entryN.getValue());
        }
        Iterator it = this.f20774a.q().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c1883b0M.O((c) entry.getKey(), entry.getValue());
        }
        c1883b0M.f20776c = this.f20776c;
        return c1883b0M;
    }

    Iterator<Map.Entry<T, Object>> r() {
        return this.f20776c ? new C1928q0.c(this.f20774a.k().iterator()) : this.f20774a.k().iterator();
    }

    public Map<T, Object> t() {
        if (!this.f20776c) {
            return this.f20774a.t() ? this.f20774a : Collections.unmodifiableMap(this.f20774a);
        }
        C1914l1 c1914l1L = l(this.f20774a, false);
        if (this.f20774a.t()) {
            c1914l1L.u();
        }
        return c1914l1L;
    }

    public Object u(T t7) {
        Object obj = this.f20774a.get(t7);
        return obj instanceof C1928q0 ? ((C1928q0) obj).p() : obj;
    }

    public int v() {
        int iW = 0;
        for (int i7 = 0; i7 < this.f20774a.o(); i7++) {
            iW += w(this.f20774a.n(i7));
        }
        Iterator it = this.f20774a.q().iterator();
        while (it.hasNext()) {
            iW += w((Map.Entry) it.next());
        }
        return iW;
    }

    public Object x(T t7, int i7) {
        if (!t7.j()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(t7);
        if (objU != null) {
            return ((List) objU).get(i7);
        }
        throw new IndexOutOfBoundsException();
    }

    public int y(T t7) {
        if (!t7.j()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(t7);
        if (objU == null) {
            return 0;
        }
        return ((List) objU).size();
    }

    public int z() {
        int iQ = 0;
        for (int i7 = 0; i7 < this.f20774a.o(); i7++) {
            Map.Entry<K, Object> entryN = this.f20774a.n(i7);
            iQ += q((c) entryN.getKey(), entryN.getValue());
        }
        Iterator it = this.f20774a.q().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iQ += q((c) entry.getKey(), entry.getValue());
        }
        return iQ;
    }

    private C1883b0() {
        this.f20774a = C1914l1.v(16);
    }

    private C1883b0(boolean z7) {
        this(C1914l1.v(0));
        I();
    }

    private C1883b0(C1914l1<T, Object> c1914l1) {
        this.f20774a = c1914l1;
        I();
    }
}
