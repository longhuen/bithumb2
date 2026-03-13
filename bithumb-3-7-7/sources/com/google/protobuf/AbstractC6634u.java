package com.google.protobuf;

import com.btckorea.bithumb.native_.domain.model.orderbook.format.option.FormatStringOption;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6634u implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f103188b = 128;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f103189c = 256;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f103190d = 8192;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AbstractC6634u f103191e = new j(C6619o0.f103124d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f103192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f103193g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<AbstractC6634u> f103194h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f103195a = 0;

    /* JADX INFO: renamed from: com.google.protobuf.u$a */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f103196a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f103197b;

        a() {
            this.f103197b = AbstractC6634u.this.size();
        }

        @Override // com.google.protobuf.AbstractC6634u.g
        public byte c() {
            int i7 = this.f103196a;
            if (i7 >= this.f103197b) {
                throw new NoSuchElementException();
            }
            this.f103196a = i7 + 1;
            return AbstractC6634u.this.N(i7);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f103196a < this.f103197b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$b */
    static class b implements Comparator<AbstractC6634u> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC6634u abstractC6634u, AbstractC6634u abstractC6634u2) {
            g it = abstractC6634u.iterator();
            g it2 = abstractC6634u2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompare = Integer.compare(AbstractC6634u.o0(it.c()), AbstractC6634u.o0(it2.c()));
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return Integer.compare(abstractC6634u.size(), abstractC6634u2.size());
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$c */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$d */
    private static final class d implements f {
        private d() {
        }

        @Override // com.google.protobuf.AbstractC6634u.f
        public byte[] a(byte[] bArr, int i7, int i8) {
            return Arrays.copyOfRange(bArr, i7, i8 + i7);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$e */
    private static final class e extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f103199m = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f103200k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f103201l;

        e(byte[] bArr, int i7, int i8) {
            super(bArr);
            AbstractC6634u.p(i7, i7 + i8, bArr.length);
            this.f103200k = i7;
            this.f103201l = i8;
        }

        private void J0(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.AbstractC6634u.j
        protected int I0() {
            return this.f103200k;
        }

        @Override // com.google.protobuf.AbstractC6634u.j, com.google.protobuf.AbstractC6634u
        protected void J(byte[] bArr, int i7, int i8, int i9) {
            System.arraycopy(this.f103205i, I0() + i7, bArr, i8, i9);
        }

        Object K0() {
            return AbstractC6634u.y0(n0());
        }

        @Override // com.google.protobuf.AbstractC6634u.j, com.google.protobuf.AbstractC6634u
        byte N(int i7) {
            return this.f103205i[this.f103200k + i7];
        }

        @Override // com.google.protobuf.AbstractC6634u.j, com.google.protobuf.AbstractC6634u
        public byte l(int i7) {
            AbstractC6634u.o(i7, size());
            return this.f103205i[this.f103200k + i7];
        }

        @Override // com.google.protobuf.AbstractC6634u.j, com.google.protobuf.AbstractC6634u
        public int size() {
            return this.f103201l;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$f */
    private interface f {
        byte[] a(byte[] bArr, int i7, int i8);
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$g */
    public interface g extends Iterator<Byte> {
        byte c();
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$h */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f103202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f103203b;

        /* synthetic */ h(int i7, a aVar) {
            this(i7);
        }

        public AbstractC6634u a() {
            this.f103202a.Z();
            return new j(this.f103203b);
        }

        public CodedOutputStream b() {
            return this.f103202a;
        }

        private h(int i7) {
            byte[] bArr = new byte[i7];
            this.f103203b = bArr;
            this.f103202a = CodedOutputStream.n1(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$i */
    static abstract class i extends AbstractC6634u {
        i() {
        }

        @Override // com.google.protobuf.AbstractC6634u
        void G0(AbstractC6632t abstractC6632t) throws IOException {
            A0(abstractC6632t);
        }

        abstract boolean H0(AbstractC6634u abstractC6634u, int i7, int i8);

        @Override // com.google.protobuf.AbstractC6634u
        protected final int M() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC6634u
        protected final boolean P() {
            return true;
        }

        @Override // com.google.protobuf.AbstractC6634u, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$j */
    private static class j extends i {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f103204j = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected final byte[] f103205i;

        j(byte[] bArr) {
            bArr.getClass();
            this.f103205i = bArr;
        }

        @Override // com.google.protobuf.AbstractC6634u
        final void A0(AbstractC6632t abstractC6632t) throws IOException {
            abstractC6632t.X(this.f103205i, I0(), size());
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final void B0(OutputStream outputStream) throws IOException {
            outputStream.write(n0());
        }

        @Override // com.google.protobuf.AbstractC6634u
        final void E0(OutputStream outputStream, int i7, int i8) throws IOException {
            outputStream.write(this.f103205i, I0() + i7, i8);
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final void G(ByteBuffer byteBuffer) {
            byteBuffer.put(this.f103205i, I0(), size());
        }

        @Override // com.google.protobuf.AbstractC6634u.i
        final boolean H0(AbstractC6634u abstractC6634u, int i7, int i8) {
            if (i8 > abstractC6634u.size()) {
                throw new IllegalArgumentException("Length too large: " + i8 + size());
            }
            int i9 = i7 + i8;
            if (i9 > abstractC6634u.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i7 + ", " + i8 + ", " + abstractC6634u.size());
            }
            if (!(abstractC6634u instanceof j)) {
                return abstractC6634u.m0(i7, i9).equals(m0(0, i8));
            }
            j jVar = (j) abstractC6634u;
            byte[] bArr = this.f103205i;
            byte[] bArr2 = jVar.f103205i;
            int iI0 = I0() + i8;
            int iI02 = I0();
            int iI03 = jVar.I0() + i7;
            while (iI02 < iI0) {
                if (bArr[iI02] != bArr2[iI03]) {
                    return false;
                }
                iI02++;
                iI03++;
            }
            return true;
        }

        protected int I0() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC6634u
        protected void J(byte[] bArr, int i7, int i8, int i9) {
            System.arraycopy(this.f103205i, i7, bArr, i8, i9);
        }

        @Override // com.google.protobuf.AbstractC6634u
        byte N(int i7) {
            return this.f103205i[i7];
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final boolean Q() {
            int iI0 = I0();
            return N1.u(this.f103205i, iI0, size() + iI0);
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final AbstractC6640x T() {
            return AbstractC6640x.r(this.f103205i, I0(), size(), true);
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final InputStream U() {
            return new ByteArrayInputStream(this.f103205i, I0(), size());
        }

        @Override // com.google.protobuf.AbstractC6634u
        protected final int Z(int i7, int i8, int i9) {
            return C6619o0.w(i7, this.f103205i, I0() + i8, i9);
        }

        @Override // com.google.protobuf.AbstractC6634u
        protected final int a0(int i7, int i8, int i9) {
            int iI0 = I0() + i8;
            return N1.w(i7, this.f103205i, iI0, i9 + iI0);
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC6634u) || size() != ((AbstractC6634u) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iC0 = c0();
            int iC02 = jVar.c0();
            if (iC0 == 0 || iC02 == 0 || iC0 == iC02) {
                return H0(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final ByteBuffer h() {
            return ByteBuffer.wrap(this.f103205i, I0(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final List<ByteBuffer> i() {
            return Collections.singletonList(h());
        }

        @Override // com.google.protobuf.AbstractC6634u
        public byte l(int i7) {
            return this.f103205i[i7];
        }

        @Override // com.google.protobuf.AbstractC6634u
        public final AbstractC6634u m0(int i7, int i8) {
            int iP = AbstractC6634u.p(i7, i8, size());
            return iP == 0 ? AbstractC6634u.f103191e : new e(this.f103205i, I0() + i7, iP);
        }

        @Override // com.google.protobuf.AbstractC6634u
        protected final String s0(Charset charset) {
            return new String(this.f103205i, I0(), size(), charset);
        }

        @Override // com.google.protobuf.AbstractC6634u
        public int size() {
            return this.f103205i.length;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$l */
    private static final class l implements f {
        private l() {
        }

        @Override // com.google.protobuf.AbstractC6634u.f
        public byte[] a(byte[] bArr, int i7, int i8) {
            byte[] bArr2 = new byte[i8];
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            return bArr2;
        }

        /* synthetic */ l(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f103192f = C6588e.c() ? new l(aVar) : new d(aVar);
        f103194h = new b();
    }

    AbstractC6634u() {
    }

    public static AbstractC6634u A(ByteBuffer byteBuffer, int i7) {
        p(0, i7, byteBuffer.remaining());
        byte[] bArr = new byte[i7];
        byteBuffer.get(bArr);
        return new j(bArr);
    }

    public static AbstractC6634u B(byte[] bArr) {
        return C(bArr, 0, bArr.length);
    }

    public static AbstractC6634u C(byte[] bArr, int i7, int i8) {
        p(i7, i7 + i8, bArr.length);
        return new j(f103192f.a(bArr, i7, i8));
    }

    public static AbstractC6634u F(String str) {
        return new j(str.getBytes(C6619o0.f103121a));
    }

    static h S(int i7) {
        return new h(i7, null);
    }

    public static k W() {
        return new k(128);
    }

    public static k Y(int i7) {
        return new k(i7);
    }

    private static AbstractC6634u d0(InputStream inputStream, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        int i8 = 0;
        while (i8 < i7) {
            int i9 = inputStream.read(bArr, i8, i7 - i8);
            if (i9 == -1) {
                break;
            }
            i8 += i9;
        }
        if (i8 == 0) {
            return null;
        }
        return C(bArr, 0, i8);
    }

    public static AbstractC6634u f0(InputStream inputStream) throws IOException {
        return h0(inputStream, 256, 8192);
    }

    public static AbstractC6634u g0(InputStream inputStream, int i7) throws IOException {
        return h0(inputStream, i7, i7);
    }

    public static AbstractC6634u h0(InputStream inputStream, int i7, int i8) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            AbstractC6634u abstractC6634uD0 = d0(inputStream, i7);
            if (abstractC6634uD0 == null) {
                return r(arrayList);
            }
            arrayList.add(abstractC6634uD0);
            i7 = Math.min(i7 * 2, i8);
        }
    }

    private static AbstractC6634u j(Iterator<AbstractC6634u> it, int i7) {
        if (i7 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i7)));
        }
        if (i7 == 1) {
            return it.next();
        }
        int i8 = i7 >>> 1;
        return j(it, i8).q(j(it, i7 - i8));
    }

    static void o(int i7, int i8) {
        if (((i8 - (i7 + 1)) | i7) < 0) {
            if (i7 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i7);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i7 + ", " + i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o0(byte b7) {
        return b7 & kotlin.w0.f144910d;
    }

    static int p(int i7, int i8, int i9) {
        int i10 = i8 - i7;
        if ((i7 | i8 | i10 | (i9 - i8)) >= 0) {
            return i10;
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i7 + " < 0");
        }
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i7 + ", " + i8);
        }
        throw new IndexOutOfBoundsException("End index: " + i8 + " >= " + i9);
    }

    public static AbstractC6634u r(Iterable<AbstractC6634u> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<AbstractC6634u> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f103191e : j(iterable.iterator(), size);
    }

    public static AbstractC6634u t(String str, String str2) throws UnsupportedEncodingException {
        return new j(str.getBytes(str2));
    }

    private String u0() {
        if (size() <= 50) {
            return x1.a(this);
        }
        return x1.a(m0(0, 47)) + "...";
    }

    public static AbstractC6634u v(String str, Charset charset) {
        return new j(str.getBytes(charset));
    }

    public static Comparator<AbstractC6634u> v0() {
        return f103194h;
    }

    static AbstractC6634u w0(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new U0(byteBuffer);
        }
        return z0(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    public static AbstractC6634u y(ByteBuffer byteBuffer) {
        return A(byteBuffer, byteBuffer.remaining());
    }

    static AbstractC6634u y0(byte[] bArr) {
        return new j(bArr);
    }

    static AbstractC6634u z0(byte[] bArr, int i7, int i8) {
        return new e(bArr, i7, i8);
    }

    abstract void A0(AbstractC6632t abstractC6632t) throws IOException;

    public abstract void B0(OutputStream outputStream) throws IOException;

    final void C0(OutputStream outputStream, int i7, int i8) throws IOException {
        p(i7, i7 + i8, size());
        if (i8 > 0) {
            E0(outputStream, i7, i8);
        }
    }

    abstract void E0(OutputStream outputStream, int i7, int i8) throws IOException;

    public abstract void G(ByteBuffer byteBuffer);

    abstract void G0(AbstractC6632t abstractC6632t) throws IOException;

    public void H(byte[] bArr, int i7) {
        I(bArr, 0, i7, size());
    }

    @Deprecated
    public final void I(byte[] bArr, int i7, int i8, int i9) {
        p(i7, i7 + i9, size());
        p(i8, i8 + i9, bArr.length);
        if (i9 > 0) {
            J(bArr, i7, i8, i9);
        }
    }

    protected abstract void J(byte[] bArr, int i7, int i8, int i9);

    public final boolean K(AbstractC6634u abstractC6634u) {
        return size() >= abstractC6634u.size() && k0(size() - abstractC6634u.size()).equals(abstractC6634u);
    }

    protected abstract int M();

    abstract byte N(int i7);

    protected abstract boolean P();

    public abstract boolean Q();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract AbstractC6640x T();

    public abstract InputStream U();

    protected abstract int Z(int i7, int i8, int i9);

    protected abstract int a0(int i7, int i8, int i9);

    protected final int c0() {
        return this.f103195a;
    }

    public abstract boolean equals(Object obj);

    public abstract ByteBuffer h();

    public final int hashCode() {
        int iZ = this.f103195a;
        if (iZ == 0) {
            int size = size();
            iZ = Z(size, 0, size);
            if (iZ == 0) {
                iZ = 1;
            }
            this.f103195a = iZ;
        }
        return iZ;
    }

    public abstract List<ByteBuffer> i();

    public final boolean i0(AbstractC6634u abstractC6634u) {
        return size() >= abstractC6634u.size() && m0(0, abstractC6634u.size()).equals(abstractC6634u);
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final AbstractC6634u k0(int i7) {
        return m0(i7, size());
    }

    public abstract byte l(int i7);

    public abstract AbstractC6634u m0(int i7, int i8);

    public final byte[] n0() {
        int size = size();
        if (size == 0) {
            return C6619o0.f103124d;
        }
        byte[] bArr = new byte[size];
        J(bArr, 0, 0, size);
        return bArr;
    }

    public final String p0(String str) throws UnsupportedEncodingException {
        try {
            return r0(Charset.forName(str));
        } catch (UnsupportedCharsetException e7) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e7);
            throw unsupportedEncodingException;
        }
    }

    public final AbstractC6634u q(AbstractC6634u abstractC6634u) {
        if (Integer.MAX_VALUE - size() >= abstractC6634u.size()) {
            return C6602i1.J0(this, abstractC6634u);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + FormatStringOption.SIGN_PLUS + abstractC6634u.size());
    }

    public final String r0(Charset charset) {
        return size() == 0 ? "" : s0(charset);
    }

    protected abstract String s0(Charset charset);

    public abstract int size();

    public final String t0() {
        return r0(C6619o0.f103121a);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), u0());
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$k */
    public static final class k extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f103206f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f103207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<AbstractC6634u> f103208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f103209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f103210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f103211e;

        k(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f103207a = i7;
            this.f103208b = new ArrayList<>();
            this.f103210d = new byte[i7];
        }

        private byte[] a(byte[] bArr, int i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i7));
            return bArr2;
        }

        private void b(int i7) {
            this.f103208b.add(new j(this.f103210d));
            int length = this.f103209c + this.f103210d.length;
            this.f103209c = length;
            this.f103210d = new byte[Math.max(this.f103207a, Math.max(i7, length >>> 1))];
            this.f103211e = 0;
        }

        private void c() {
            int i7 = this.f103211e;
            byte[] bArr = this.f103210d;
            if (i7 >= bArr.length) {
                this.f103208b.add(new j(this.f103210d));
                this.f103210d = f103206f;
            } else if (i7 > 0) {
                this.f103208b.add(new j(a(bArr, i7)));
            }
            this.f103209c += this.f103211e;
            this.f103211e = 0;
        }

        public synchronized void d() {
            this.f103208b.clear();
            this.f103209c = 0;
            this.f103211e = 0;
        }

        public synchronized int f() {
            return this.f103209c + this.f103211e;
        }

        public synchronized AbstractC6634u g() {
            c();
            return AbstractC6634u.r(this.f103208b);
        }

        public void i(OutputStream outputStream) throws IOException {
            AbstractC6634u[] abstractC6634uArr;
            byte[] bArr;
            int i7;
            synchronized (this) {
                ArrayList<AbstractC6634u> arrayList = this.f103208b;
                abstractC6634uArr = (AbstractC6634u[]) arrayList.toArray(new AbstractC6634u[arrayList.size()]);
                bArr = this.f103210d;
                i7 = this.f103211e;
            }
            for (AbstractC6634u abstractC6634u : abstractC6634uArr) {
                abstractC6634u.B0(outputStream);
            }
            outputStream.write(a(bArr, i7));
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i7) {
            try {
                if (this.f103211e == this.f103210d.length) {
                    b(1);
                }
                byte[] bArr = this.f103210d;
                int i8 = this.f103211e;
                this.f103211e = i8 + 1;
                bArr[i8] = (byte) i7;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i7, int i8) {
            try {
                byte[] bArr2 = this.f103210d;
                int length = bArr2.length;
                int i9 = this.f103211e;
                if (i8 <= length - i9) {
                    System.arraycopy(bArr, i7, bArr2, i9, i8);
                    this.f103211e += i8;
                } else {
                    int length2 = bArr2.length - i9;
                    System.arraycopy(bArr, i7, bArr2, i9, length2);
                    int i10 = i8 - length2;
                    b(i10);
                    System.arraycopy(bArr, i7 + length2, this.f103210d, 0, i10);
                    this.f103211e = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
