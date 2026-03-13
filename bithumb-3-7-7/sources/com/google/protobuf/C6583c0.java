package com.google.protobuf;

import com.google.protobuf.C6583c0.c;
import com.google.protobuf.C6619o0;
import com.google.protobuf.C6627r0;
import com.google.protobuf.H0;
import com.google.protobuf.Q1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6583c0<T extends c<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f102893d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6583c0 f102894e = new C6583c0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C6614m1<T, Object> f102895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f102896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f102897c;

    /* JADX INFO: renamed from: com.google.protobuf.c0$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f102899b;

        static {
            int[] iArr = new int[Q1.b.values().length];
            f102899b = iArr;
            try {
                iArr[Q1.b.f102733c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102899b[Q1.b.f102734d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102899b[Q1.b.f102735e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f102899b[Q1.b.f102736f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f102899b[Q1.b.f102737g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f102899b[Q1.b.f102738h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f102899b[Q1.b.f102739i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f102899b[Q1.b.f102740j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f102899b[Q1.b.f102742l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f102899b[Q1.b.f102743m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f102899b[Q1.b.f102741k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f102899b[Q1.b.f102744n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f102899b[Q1.b.f102745o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f102899b[Q1.b.f102747q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f102899b[Q1.b.f102748r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f102899b[Q1.b.f102749s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f102899b[Q1.b.f102750t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f102899b[Q1.b.f102746p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[Q1.c.values().length];
            f102898a = iArr2;
            try {
                iArr2[Q1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f102898a[Q1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f102898a[Q1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f102898a[Q1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f102898a[Q1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f102898a[Q1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f102898a[Q1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f102898a[Q1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f102898a[Q1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.c0$b */
    static final class b<T extends c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C6614m1<T, Object> f102900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f102901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f102902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f102903d;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d() {
            if (this.f102902c) {
                return;
            }
            this.f102900a = C6583c0.l(this.f102900a, true);
            this.f102902c = true;
        }

        public static <T extends c<T>> b<T> e(C6583c0<T> c6583c0) {
            b<T> bVar = new b<>(C6583c0.l(((C6583c0) c6583c0).f102895a, true));
            ((b) bVar).f102901b = ((C6583c0) c6583c0).f102897c;
            return bVar;
        }

        private void o(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof C6627r0) {
                value = ((C6627r0) value).p();
            }
            if (key.j()) {
                Object objG = g(key);
                if (objG == null) {
                    objG = new ArrayList();
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    ((List) objG).add(C6583c0.n(it.next()));
                }
                this.f102900a.put(key, objG);
                return;
            }
            if (key.o() != Q1.c.MESSAGE) {
                this.f102900a.put(key, C6583c0.n(value));
                return;
            }
            Object objG2 = g(key);
            if (objG2 == null) {
                this.f102900a.put(key, C6583c0.n(value));
            } else if (objG2 instanceof H0.a) {
                key.A((H0.a) objG2, (H0) value);
            } else {
                this.f102900a.put(key, key.A(((H0) objG2).toBuilder(), (H0) value).build());
            }
        }

        private static Object p(Object obj) {
            return obj instanceof H0.a ? ((H0.a) obj).build() : obj;
        }

        private static <T extends c<T>> Object q(T t7, Object obj) {
            if (obj == null || t7.o() != Q1.c.MESSAGE) {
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

        private static <T extends c<T>> void r(C6614m1<T, Object> c6614m1) {
            for (int i7 = 0; i7 < c6614m1.o(); i7++) {
                s(c6614m1.n(i7));
            }
            Iterator it = c6614m1.q().iterator();
            while (it.hasNext()) {
                s((Map.Entry) it.next());
            }
        }

        private static <T extends c<T>> void s(Map.Entry<T, Object> entry) {
            entry.setValue(q(entry.getKey(), entry.getValue()));
        }

        private static void v(Q1.b bVar, Object obj) {
            if (C6583c0.G(bVar, obj)) {
                return;
            }
            if (bVar.a() != Q1.c.MESSAGE || !(obj instanceof H0.a)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }

        public void a(T t7, Object obj) {
            List arrayList;
            d();
            if (!t7.j()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f102903d = this.f102903d || (obj instanceof H0.a);
            v(t7.l(), obj);
            Object objG = g(t7);
            if (objG == null) {
                arrayList = new ArrayList();
                this.f102900a.put(t7, arrayList);
            } else {
                arrayList = (List) objG;
            }
            arrayList.add(obj);
        }

        public C6583c0<T> b() {
            if (this.f102900a.isEmpty()) {
                return C6583c0.s();
            }
            this.f102902c = false;
            C6614m1<T, Object> c6614m1L = this.f102900a;
            if (this.f102903d) {
                c6614m1L = C6583c0.l(c6614m1L, false);
                r(c6614m1L);
            }
            C6583c0<T> c6583c0 = new C6583c0<>(c6614m1L, null);
            ((C6583c0) c6583c0).f102897c = this.f102901b;
            return c6583c0;
        }

        public void c(T t7) {
            d();
            this.f102900a.remove(t7);
            if (this.f102900a.isEmpty()) {
                this.f102901b = false;
            }
        }

        public Map<T, Object> f() {
            if (!this.f102901b) {
                return this.f102900a.t() ? this.f102900a : Collections.unmodifiableMap(this.f102900a);
            }
            C6614m1 c6614m1L = C6583c0.l(this.f102900a, false);
            if (this.f102900a.t()) {
                c6614m1L.u();
            } else {
                r(c6614m1L);
            }
            return c6614m1L;
        }

        public Object g(T t7) {
            return q(t7, h(t7));
        }

        Object h(T t7) {
            Object obj = this.f102900a.get(t7);
            return obj instanceof C6627r0 ? ((C6627r0) obj).p() : obj;
        }

        public Object i(T t7, int i7) {
            if (this.f102903d) {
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
            return this.f102900a.get(t7) != null;
        }

        public boolean m() {
            for (int i7 = 0; i7 < this.f102900a.o(); i7++) {
                if (!C6583c0.F(this.f102900a.n(i7))) {
                    return false;
                }
            }
            Iterator it = this.f102900a.q().iterator();
            while (it.hasNext()) {
                if (!C6583c0.F((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void n(C6583c0<T> c6583c0) {
            d();
            for (int i7 = 0; i7 < ((C6583c0) c6583c0).f102895a.o(); i7++) {
                o(((C6583c0) c6583c0).f102895a.n(i7));
            }
            Iterator it = ((C6583c0) c6583c0).f102895a.q().iterator();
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
                    this.f102903d = this.f102903d || (obj2 instanceof H0.a);
                }
                obj = arrayList;
            }
            if (obj instanceof C6627r0) {
                this.f102901b = true;
            }
            this.f102903d = this.f102903d || (obj instanceof H0.a);
            this.f102900a.put(t7, obj);
        }

        public void u(T t7, int i7, Object obj) {
            d();
            if (!t7.j()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f102903d = this.f102903d || (obj instanceof H0.a);
            Object objG = g(t7);
            if (objG == null) {
                throw new IndexOutOfBoundsException();
            }
            v(t7.l(), obj);
            ((List) objG).set(i7, obj);
        }

        private b() {
            this(C6614m1.v(16));
        }

        private b(C6614m1<T, Object> c6614m1) {
            this.f102900a = c6614m1;
            this.f102902c = true;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.c0$c */
    public interface c<T extends c<T>> extends Comparable<T> {
        H0.a A(H0.a aVar, H0 h02);

        int getNumber();

        boolean j();

        Q1.b l();

        Q1.c o();

        boolean p();

        C6619o0.d<?> q();
    }

    /* synthetic */ C6583c0(C6614m1 c6614m1, a aVar) {
        this(c6614m1);
    }

    static int A(Q1.b bVar, boolean z7) {
        if (z7) {
            return 2;
        }
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean F(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.o() == Q1.c.MESSAGE) {
            if (key.j()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((H0) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof H0)) {
                    if (value instanceof C6627r0) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((H0) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean G(Q1.b bVar, Object obj) {
        C6619o0.d(obj);
        switch (a.f102898a[bVar.a().ordinal()]) {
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
                return (obj instanceof AbstractC6634u) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof C6619o0.c);
            case 9:
                return (obj instanceof H0) || (obj instanceof C6627r0);
            default:
                return false;
        }
    }

    private void K(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C6627r0) {
            value = ((C6627r0) value).p();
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
            this.f102895a.put(key, objU);
            return;
        }
        if (key.o() != Q1.c.MESSAGE) {
            this.f102895a.put(key, n(value));
            return;
        }
        Object objU2 = u(key);
        if (objU2 == null) {
            this.f102895a.put(key, n(value));
        } else {
            this.f102895a.put(key, key.A(((H0) objU2).toBuilder(), (H0) value).build());
        }
    }

    public static <T extends c<T>> b<T> L() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> C6583c0<T> M() {
        return new C6583c0<>();
    }

    public static Object N(AbstractC6640x abstractC6640x, Q1.b bVar, boolean z7) throws IOException {
        return z7 ? Q1.d(abstractC6640x, bVar, Q1.d.f102766b) : Q1.d(abstractC6640x, bVar, Q1.d.f102765a);
    }

    private void Q(Q1.b bVar, Object obj) {
        if (!G(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    static void R(CodedOutputStream codedOutputStream, Q1.b bVar, int i7, Object obj) throws IOException {
        if (bVar == Q1.b.f102742l) {
            codedOutputStream.F1(i7, (H0) obj);
        } else {
            codedOutputStream.g2(i7, A(bVar, false));
            S(codedOutputStream, bVar, obj);
        }
    }

    static void S(CodedOutputStream codedOutputStream, Q1.b bVar, Object obj) throws IOException {
        switch (a.f102899b[bVar.ordinal()]) {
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
                codedOutputStream.H1((H0) obj);
                break;
            case 10:
                codedOutputStream.N1((H0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC6634u)) {
                    codedOutputStream.f2((String) obj);
                } else {
                    codedOutputStream.z1((AbstractC6634u) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC6634u)) {
                    codedOutputStream.w1((byte[]) obj);
                } else {
                    codedOutputStream.z1((AbstractC6634u) obj);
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
                if (!(obj instanceof C6619o0.c)) {
                    codedOutputStream.B1(((Integer) obj).intValue());
                } else {
                    codedOutputStream.B1(((C6619o0.c) obj).getNumber());
                }
                break;
        }
    }

    public static void T(c<?> cVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        Q1.b bVarL = cVar.l();
        int number = cVar.getNumber();
        if (!cVar.j()) {
            if (obj instanceof C6627r0) {
                R(codedOutputStream, bVarL, number, ((C6627r0) obj).p());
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
        if (key.o() != Q1.c.MESSAGE || key.j() || key.p()) {
            T(key, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof C6627r0) {
            value = ((C6627r0) value).p();
        }
        codedOutputStream.P1(entry.getKey().getNumber(), (H0) value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> C6614m1<T, Object> l(C6614m1<T, Object> c6614m1, boolean z7) {
        C6614m1<T, Object> c6614m1V = C6614m1.v(16);
        for (int i7 = 0; i7 < c6614m1.o(); i7++) {
            m(c6614m1V, c6614m1.n(i7), z7);
        }
        Iterator it = c6614m1.q().iterator();
        while (it.hasNext()) {
            m(c6614m1V, (Map.Entry) it.next(), z7);
        }
        return c6614m1V;
    }

    private static <T extends c<T>> void m(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z7) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C6627r0) {
            map.put(key, ((C6627r0) value).p());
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

    static int o(Q1.b bVar, int i7, Object obj) {
        int iX0 = CodedOutputStream.X0(i7);
        if (bVar == Q1.b.f102742l) {
            iX0 *= 2;
        }
        return iX0 + p(bVar, obj);
    }

    static int p(Q1.b bVar, Object obj) {
        switch (a.f102899b[bVar.ordinal()]) {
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
                return CodedOutputStream.u0((H0) obj);
            case 10:
                return obj instanceof C6627r0 ? CodedOutputStream.C0((C6627r0) obj) : CodedOutputStream.H0((H0) obj);
            case 11:
                return obj instanceof AbstractC6634u ? CodedOutputStream.h0((AbstractC6634u) obj) : CodedOutputStream.W0((String) obj);
            case 12:
                return obj instanceof AbstractC6634u ? CodedOutputStream.h0((AbstractC6634u) obj) : CodedOutputStream.d0((byte[]) obj);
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
                return obj instanceof C6619o0.c ? CodedOutputStream.l0(((C6619o0.c) obj).getNumber()) : CodedOutputStream.l0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int q(c<?> cVar, Object obj) {
        Q1.b bVarL = cVar.l();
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

    public static <T extends c<T>> C6583c0<T> s() {
        return f102894e;
    }

    private int w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.o() != Q1.c.MESSAGE || key.j() || key.p()) ? q(key, value) : value instanceof C6627r0 ? CodedOutputStream.A0(entry.getKey().getNumber(), (C6627r0) value) : CodedOutputStream.E0(entry.getKey().getNumber(), (H0) value);
    }

    public boolean B(T t7) {
        if (t7.j()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f102895a.get(t7) != null;
    }

    boolean C() {
        return this.f102895a.isEmpty();
    }

    public boolean D() {
        return this.f102896b;
    }

    public boolean E() {
        for (int i7 = 0; i7 < this.f102895a.o(); i7++) {
            if (!F(this.f102895a.n(i7))) {
                return false;
            }
        }
        Iterator it = this.f102895a.q().iterator();
        while (it.hasNext()) {
            if (!F((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> H() {
        return this.f102897c ? new C6627r0.c(this.f102895a.entrySet().iterator()) : this.f102895a.entrySet().iterator();
    }

    public void I() {
        if (this.f102896b) {
            return;
        }
        this.f102895a.u();
        this.f102896b = true;
    }

    public void J(C6583c0<T> c6583c0) {
        for (int i7 = 0; i7 < c6583c0.f102895a.o(); i7++) {
            K(c6583c0.f102895a.n(i7));
        }
        Iterator it = c6583c0.f102895a.q().iterator();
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
        if (obj instanceof C6627r0) {
            this.f102897c = true;
        }
        this.f102895a.put(t7, obj);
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
        for (int i7 = 0; i7 < this.f102895a.o(); i7++) {
            V(this.f102895a.n(i7), codedOutputStream);
        }
        Iterator it = this.f102895a.q().iterator();
        while (it.hasNext()) {
            V((Map.Entry) it.next(), codedOutputStream);
        }
    }

    public void W(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.f102895a.o(); i7++) {
            Map.Entry<K, Object> entryN = this.f102895a.n(i7);
            T((c) entryN.getKey(), entryN.getValue(), codedOutputStream);
        }
        Iterator it = this.f102895a.q().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            T((c) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6583c0) {
            return this.f102895a.equals(((C6583c0) obj).f102895a);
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
            this.f102895a.put(t7, arrayList);
        } else {
            arrayList = (List) objU;
        }
        arrayList.add(obj);
    }

    public int hashCode() {
        return this.f102895a.hashCode();
    }

    public void i() {
        this.f102895a.clear();
        this.f102897c = false;
    }

    public void j(T t7) {
        this.f102895a.remove(t7);
        if (this.f102895a.isEmpty()) {
            this.f102897c = false;
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C6583c0<T> clone() {
        C6583c0<T> c6583c0M = M();
        for (int i7 = 0; i7 < this.f102895a.o(); i7++) {
            Map.Entry<K, Object> entryN = this.f102895a.n(i7);
            c6583c0M.O((c) entryN.getKey(), entryN.getValue());
        }
        Iterator it = this.f102895a.q().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c6583c0M.O((c) entry.getKey(), entry.getValue());
        }
        c6583c0M.f102897c = this.f102897c;
        return c6583c0M;
    }

    Iterator<Map.Entry<T, Object>> r() {
        return this.f102897c ? new C6627r0.c(this.f102895a.k().iterator()) : this.f102895a.k().iterator();
    }

    public Map<T, Object> t() {
        if (!this.f102897c) {
            return this.f102895a.t() ? this.f102895a : Collections.unmodifiableMap(this.f102895a);
        }
        C6614m1 c6614m1L = l(this.f102895a, false);
        if (this.f102895a.t()) {
            c6614m1L.u();
        }
        return c6614m1L;
    }

    public Object u(T t7) {
        Object obj = this.f102895a.get(t7);
        return obj instanceof C6627r0 ? ((C6627r0) obj).p() : obj;
    }

    public int v() {
        int iW = 0;
        for (int i7 = 0; i7 < this.f102895a.o(); i7++) {
            iW += w(this.f102895a.n(i7));
        }
        Iterator it = this.f102895a.q().iterator();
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
        for (int i7 = 0; i7 < this.f102895a.o(); i7++) {
            Map.Entry<K, Object> entryN = this.f102895a.n(i7);
            iQ += q((c) entryN.getKey(), entryN.getValue());
        }
        Iterator it = this.f102895a.q().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iQ += q((c) entry.getKey(), entry.getValue());
        }
        return iQ;
    }

    private C6583c0() {
        this.f102895a = C6614m1.v(16);
    }

    private C6583c0(boolean z7) {
        this(C6614m1.v(0));
        I();
    }

    private C6583c0(C6614m1<T, Object> c6614m1) {
        this.f102895a = c6614m1;
        I();
    }
}
