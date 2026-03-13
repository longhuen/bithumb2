package com.google.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: com.google.protobuf.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6619o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f103121a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f103122b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f103123c = 4096;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f103124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f103125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC6640x f103126f;

    /* JADX INFO: renamed from: com.google.protobuf.o0$a */
    public interface a extends k<Boolean> {
        @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
        k<Boolean> a(int i7);

        void b0(boolean z7);

        boolean u(int i7, boolean z7);

        boolean x(int i7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$b */
    public interface b extends k<Double> {
        void P0(double d7);

        @Override // 
        k<Double> a(int i7);

        double getDouble(int i7);

        double w(int i7, double d7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$c */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$d */
    public interface d<T extends c> {
        T findValueByNumber(int i7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$e */
    public interface e {
        boolean isInRange(int i7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$f */
    public interface f extends k<Float> {
        void L(float f7);

        @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
        k<Float> a(int i7);

        float getFloat(int i7);

        float n(int i7, float f7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$g */
    public interface g extends k<Integer> {
        @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
        k<Integer> a(int i7);

        int getInt(int i7);

        int k(int i7, int i8);

        void x0(int i7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$h */
    public static class h<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<F> f103127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<F, T> f103128b;

        /* JADX INFO: renamed from: com.google.protobuf.o0$h$a */
        public interface a<F, T> {
            T convert(F f7);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.f103127a = list;
            this.f103128b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i7) {
            return (T) this.f103128b.convert(this.f103127a.get(i7));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f103127a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$i */
    public interface i extends k<Long> {
        long D(int i7, long j7);

        void D0(long j7);

        @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
        k<Long> a(int i7);

        long getLong(int i7);
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$j */
    public static class j<K, V, RealValue> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<K, RealValue> f103129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b<RealValue, V> f103130b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.google.protobuf.o0$j$a */
        static class a<T> implements b<Integer, T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f103131a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f103132b;

            a(d dVar, c cVar) {
                this.f103131a = dVar;
                this.f103132b = cVar;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
            @Override // com.google.protobuf.C6619o0.j.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer b(c cVar) {
                return Integer.valueOf(cVar.getNumber());
            }

            /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
            @Override // com.google.protobuf.C6619o0.j.b
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public c a(Integer num) {
                c cVarFindValueByNumber = this.f103131a.findValueByNumber(num.intValue());
                return cVarFindValueByNumber == null ? this.f103132b : cVarFindValueByNumber;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.o0$j$b */
        public interface b<A, B> {
            B a(A a7);

            A b(B b7);
        }

        /* JADX INFO: renamed from: com.google.protobuf.o0$j$c */
        private class c implements Map.Entry<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Map.Entry<K, RealValue> f103133a;

            public c(Map.Entry<K, RealValue> entry) {
                this.f103133a = entry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                return (obj instanceof Map.Entry) && getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.f103133a.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) j.this.f103130b.a(this.f103133a.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.f103133a.hashCode();
            }

            @Override // java.util.Map.Entry
            public V setValue(V v7) {
                RealValue value = this.f103133a.setValue((RealValue) j.this.f103130b.b(v7));
                if (value == null) {
                    return null;
                }
                return (V) j.this.f103130b.a(value);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.o0$j$d */
        private class d implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<K, RealValue>> f103135a;

            public d(Iterator<Map.Entry<K, RealValue>> it) {
                this.f103135a = it;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return new c(this.f103135a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f103135a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f103135a.remove();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.o0$j$e */
        private class e extends AbstractSet<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Set<Map.Entry<K, RealValue>> f103137a;

            public e(Set<Map.Entry<K, RealValue>> set) {
                this.f103137a = set;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new d(this.f103137a.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f103137a.size();
            }
        }

        public j(Map<K, RealValue> map, b<RealValue, V> bVar) {
            this.f103129a = map;
            this.f103130b = bVar;
        }

        public static <T extends c> b<Integer, T> d(d<T> dVar, T t7) {
            return new a(dVar, t7);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new e(this.f103129a.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            RealValue realvalue = this.f103129a.get(obj);
            if (realvalue == null) {
                return null;
            }
            return this.f103130b.a(realvalue);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k7, V v7) {
            RealValue realvaluePut = this.f103129a.put(k7, this.f103130b.b(v7));
            if (realvaluePut == null) {
                return null;
            }
            return this.f103130b.a(realvaluePut);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.o0$k */
    public interface k<E> extends List<E>, RandomAccess {
        void O();

        k<E> a(int i7);

        boolean q0();
    }

    static {
        byte[] bArr = new byte[0];
        f103124d = bArr;
        f103125e = ByteBuffer.wrap(bArr);
        f103126f = AbstractC6640x.p(bArr);
    }

    private C6619o0() {
    }

    public static byte[] a(String str) {
        return str.getBytes(f103122b);
    }

    public static ByteBuffer b(String str) {
        return ByteBuffer.wrap(a(str));
    }

    public static AbstractC6634u c(String str) {
        return AbstractC6634u.B(str.getBytes(f103122b));
    }

    static <T> T d(T t7) {
        t7.getClass();
        return t7;
    }

    static <T> T e(T t7, String str) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(str);
    }

    public static ByteBuffer f(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static boolean g(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!Arrays.equals(list.get(i7), list2.get(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        return byteBuffer.duplicate().clear().equals(byteBuffer2.duplicate().clear());
    }

    public static boolean i(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!h(list.get(i7), list2.get(i7))) {
                return false;
            }
        }
        return true;
    }

    public static <T extends H0> T j(Class<T> cls) {
        try {
            Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e7) {
            throw new RuntimeException("Failed to get default instance for " + cls, e7);
        }
    }

    public static int k(boolean z7) {
        return z7 ? 1231 : 1237;
    }

    public static int l(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int iM = 1;
        while (it.hasNext()) {
            iM = (iM * 31) + m(it.next());
        }
        return iM;
    }

    public static int m(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    static int n(byte[] bArr, int i7, int i8) {
        int iW = w(i8, bArr, i7, i8);
        if (iW == 0) {
            return 1;
        }
        return iW;
    }

    public static int o(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int iW = w(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (iW == 0) {
                return 1;
            }
            return iW;
        }
        int iCapacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        int iCapacity2 = byteBuffer.capacity();
        while (byteBufferDuplicate.remaining() > 0) {
            int iRemaining = byteBufferDuplicate.remaining() <= iCapacity ? byteBufferDuplicate.remaining() : iCapacity;
            byteBufferDuplicate.get(bArr, 0, iRemaining);
            iCapacity2 = w(iCapacity2, bArr, 0, iRemaining);
        }
        if (iCapacity2 == 0) {
            return 1;
        }
        return iCapacity2;
    }

    public static int p(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        int iO = 1;
        while (it.hasNext()) {
            iO = (iO * 31) + o(it.next());
        }
        return iO;
    }

    public static int q(c cVar) {
        return cVar.getNumber();
    }

    public static int r(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int iQ = 1;
        while (it.hasNext()) {
            iQ = (iQ * 31) + q(it.next());
        }
        return iQ;
    }

    public static int s(long j7) {
        return (int) (j7 ^ (j7 >>> 32));
    }

    public static boolean t(AbstractC6634u abstractC6634u) {
        return abstractC6634u.Q();
    }

    public static boolean u(byte[] bArr) {
        return N1.t(bArr);
    }

    static Object v(Object obj, Object obj2) {
        return ((H0) obj).toBuilder().mergeFrom((H0) obj2).buildPartial();
    }

    static int w(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            i7 = (i7 * 31) + bArr[i10];
        }
        return i7;
    }

    public static String x(String str) {
        return new String(str.getBytes(f103122b), f103121a);
    }

    public static byte[] y(String str) {
        return str.getBytes(f103121a);
    }

    public static String z(byte[] bArr) {
        return new String(bArr, f103121a);
    }
}
