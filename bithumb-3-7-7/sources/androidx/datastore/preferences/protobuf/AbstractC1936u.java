package androidx.datastore.preferences.protobuf;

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
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1936u implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f21072b = 128;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f21073c = 256;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f21074d = 8192;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AbstractC1936u f21075e = new j(C1919n0.f21007d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f21076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f21077g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<AbstractC1936u> f21078h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21079a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$a */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21080a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21081b;

        a() {
            this.f21081b = AbstractC1936u.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.g
        public byte c() {
            int i7 = this.f21080a;
            if (i7 >= this.f21081b) {
                throw new NoSuchElementException();
            }
            this.f21080a = i7 + 1;
            return AbstractC1936u.this.N(i7);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21080a < this.f21081b;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$b */
    static class b implements Comparator<AbstractC1936u> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC1936u abstractC1936u, AbstractC1936u abstractC1936u2) {
            g it = abstractC1936u.iterator();
            g it2 = abstractC1936u2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompare = Integer.compare(AbstractC1936u.o0(it.c()), AbstractC1936u.o0(it2.c()));
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return Integer.compare(abstractC1936u.size(), abstractC1936u2.size());
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$c */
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

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$d */
    private static final class d implements f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.f
        public byte[] a(byte[] bArr, int i7, int i8) {
            return Arrays.copyOfRange(bArr, i7, i8 + i7);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$e */
    private static final class e extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f21083m = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f21084k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f21085l;

        e(byte[] bArr, int i7, int i8) {
            super(bArr);
            AbstractC1936u.p(i7, i7 + i8, bArr.length);
            this.f21084k = i7;
            this.f21085l = i8;
        }

        private void I0(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.j
        protected int H0() {
            return this.f21084k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.j, androidx.datastore.preferences.protobuf.AbstractC1936u
        protected void J(byte[] bArr, int i7, int i8, int i9) {
            System.arraycopy(this.f21089i, H0() + i7, bArr, i8, i9);
        }

        Object J0() {
            return AbstractC1936u.w0(n0());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.j, androidx.datastore.preferences.protobuf.AbstractC1936u
        byte N(int i7) {
            return this.f21089i[this.f21084k + i7];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.j, androidx.datastore.preferences.protobuf.AbstractC1936u
        public byte l(int i7) {
            AbstractC1936u.o(i7, size());
            return this.f21089i[this.f21084k + i7];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.j, androidx.datastore.preferences.protobuf.AbstractC1936u
        public int size() {
            return this.f21085l;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$f */
    private interface f {
        byte[] a(byte[] bArr, int i7, int i8);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$g */
    public interface g extends Iterator<Byte> {
        byte c();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$h */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f21086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f21087b;

        /* synthetic */ h(int i7, a aVar) {
            this(i7);
        }

        public AbstractC1936u a() {
            this.f21086a.Z();
            return new j(this.f21087b);
        }

        public CodedOutputStream b() {
            return this.f21086a;
        }

        private h(int i7) {
            byte[] bArr = new byte[i7];
            this.f21087b = bArr;
            this.f21086a = CodedOutputStream.n1(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$i */
    static abstract class i extends AbstractC1936u {
        i() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        void E0(AbstractC1934t abstractC1934t) throws IOException {
            z0(abstractC1934t);
        }

        abstract boolean G0(AbstractC1936u abstractC1936u, int i7, int i8);

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        protected final int M() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        protected final boolean P() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$j */
    private static class j extends i {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f21088j = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected final byte[] f21089i;

        j(byte[] bArr) {
            bArr.getClass();
            this.f21089i = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final void A0(OutputStream outputStream) throws IOException {
            outputStream.write(n0());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        final void C0(OutputStream outputStream, int i7, int i8) throws IOException {
            outputStream.write(this.f21089i, H0() + i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final void G(ByteBuffer byteBuffer) {
            byteBuffer.put(this.f21089i, H0(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.i
        final boolean G0(AbstractC1936u abstractC1936u, int i7, int i8) {
            if (i8 > abstractC1936u.size()) {
                throw new IllegalArgumentException("Length too large: " + i8 + size());
            }
            int i9 = i7 + i8;
            if (i9 > abstractC1936u.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i7 + ", " + i8 + ", " + abstractC1936u.size());
            }
            if (!(abstractC1936u instanceof j)) {
                return abstractC1936u.m0(i7, i9).equals(m0(0, i8));
            }
            j jVar = (j) abstractC1936u;
            byte[] bArr = this.f21089i;
            byte[] bArr2 = jVar.f21089i;
            int iH0 = H0() + i8;
            int iH02 = H0();
            int iH03 = jVar.H0() + i7;
            while (iH02 < iH0) {
                if (bArr[iH02] != bArr2[iH03]) {
                    return false;
                }
                iH02++;
                iH03++;
            }
            return true;
        }

        protected int H0() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        protected void J(byte[] bArr, int i7, int i8, int i9) {
            System.arraycopy(this.f21089i, i7, bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        byte N(int i7) {
            return this.f21089i[i7];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final boolean Q() {
            int iH0 = H0();
            return M1.u(this.f21089i, iH0, size() + iH0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final AbstractC1942x T() {
            return AbstractC1942x.r(this.f21089i, H0(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final InputStream U() {
            return new ByteArrayInputStream(this.f21089i, H0(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        protected final int Z(int i7, int i8, int i9) {
            return C1919n0.w(i7, this.f21089i, H0() + i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        protected final int a0(int i7, int i8, int i9) {
            int iH0 = H0() + i8;
            return M1.w(i7, this.f21089i, iH0, i9 + iH0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC1936u) || size() != ((AbstractC1936u) obj).size()) {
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
                return G0(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final ByteBuffer h() {
            return ByteBuffer.wrap(this.f21089i, H0(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final List<ByteBuffer> i() {
            return Collections.singletonList(h());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public byte l(int i7) {
            return this.f21089i[i7];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public final AbstractC1936u m0(int i7, int i8) {
            int iP = AbstractC1936u.p(i7, i8, size());
            return iP == 0 ? AbstractC1936u.f21075e : new e(this.f21089i, H0() + i7, iP);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        protected final String s0(Charset charset) {
            return new String(this.f21089i, H0(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        public int size() {
            return this.f21089i.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u
        final void z0(AbstractC1934t abstractC1934t) throws IOException {
            abstractC1934t.X(this.f21089i, H0(), size());
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$l */
    private static final class l implements f {
        private l() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1936u.f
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
        f21076f = C1891e.c() ? new l(aVar) : new d(aVar);
        f21078h = new b();
    }

    AbstractC1936u() {
    }

    public static AbstractC1936u A(ByteBuffer byteBuffer, int i7) {
        p(0, i7, byteBuffer.remaining());
        byte[] bArr = new byte[i7];
        byteBuffer.get(bArr);
        return new j(bArr);
    }

    public static AbstractC1936u B(byte[] bArr) {
        return C(bArr, 0, bArr.length);
    }

    public static AbstractC1936u C(byte[] bArr, int i7, int i8) {
        p(i7, i7 + i8, bArr.length);
        return new j(f21076f.a(bArr, i7, i8));
    }

    public static AbstractC1936u F(String str) {
        return new j(str.getBytes(C1919n0.f21004a));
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

    private static AbstractC1936u d0(InputStream inputStream, int i7) throws IOException {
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

    public static AbstractC1936u f0(InputStream inputStream) throws IOException {
        return h0(inputStream, 256, 8192);
    }

    public static AbstractC1936u g0(InputStream inputStream, int i7) throws IOException {
        return h0(inputStream, i7, i7);
    }

    public static AbstractC1936u h0(InputStream inputStream, int i7, int i8) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            AbstractC1936u abstractC1936uD0 = d0(inputStream, i7);
            if (abstractC1936uD0 == null) {
                return r(arrayList);
            }
            arrayList.add(abstractC1936uD0);
            i7 = Math.min(i7 * 2, i8);
        }
    }

    private static AbstractC1936u j(Iterator<AbstractC1936u> it, int i7) {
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

    public static AbstractC1936u r(Iterable<AbstractC1936u> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<AbstractC1936u> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f21075e : j(iterable.iterator(), size);
    }

    public static AbstractC1936u t(String str, String str2) throws UnsupportedEncodingException {
        return new j(str.getBytes(str2));
    }

    public static Comparator<AbstractC1936u> u0() {
        return f21078h;
    }

    public static AbstractC1936u v(String str, Charset charset) {
        return new j(str.getBytes(charset));
    }

    static AbstractC1936u v0(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new T0(byteBuffer);
        }
        return y0(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    static AbstractC1936u w0(byte[] bArr) {
        return new j(bArr);
    }

    public static AbstractC1936u y(ByteBuffer byteBuffer) {
        return A(byteBuffer, byteBuffer.remaining());
    }

    static AbstractC1936u y0(byte[] bArr, int i7, int i8) {
        return new e(bArr, i7, i8);
    }

    public abstract void A0(OutputStream outputStream) throws IOException;

    final void B0(OutputStream outputStream, int i7, int i8) throws IOException {
        p(i7, i7 + i8, size());
        if (i8 > 0) {
            C0(outputStream, i7, i8);
        }
    }

    abstract void C0(OutputStream outputStream, int i7, int i8) throws IOException;

    abstract void E0(AbstractC1934t abstractC1934t) throws IOException;

    public abstract void G(ByteBuffer byteBuffer);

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

    public final boolean K(AbstractC1936u abstractC1936u) {
        return size() >= abstractC1936u.size() && k0(size() - abstractC1936u.size()).equals(abstractC1936u);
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

    public abstract AbstractC1942x T();

    public abstract InputStream U();

    protected abstract int Z(int i7, int i8, int i9);

    protected abstract int a0(int i7, int i8, int i9);

    protected final int c0() {
        return this.f21079a;
    }

    public abstract boolean equals(Object obj);

    public abstract ByteBuffer h();

    public final int hashCode() {
        int iZ = this.f21079a;
        if (iZ == 0) {
            int size = size();
            iZ = Z(size, 0, size);
            if (iZ == 0) {
                iZ = 1;
            }
            this.f21079a = iZ;
        }
        return iZ;
    }

    public abstract List<ByteBuffer> i();

    public final boolean i0(AbstractC1936u abstractC1936u) {
        return size() >= abstractC1936u.size() && m0(0, abstractC1936u.size()).equals(abstractC1936u);
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final AbstractC1936u k0(int i7) {
        return m0(i7, size());
    }

    public abstract byte l(int i7);

    public abstract AbstractC1936u m0(int i7, int i8);

    public final byte[] n0() {
        int size = size();
        if (size == 0) {
            return C1919n0.f21007d;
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

    public final AbstractC1936u q(AbstractC1936u abstractC1936u) {
        if (Integer.MAX_VALUE - size() >= abstractC1936u.size()) {
            return C1902h1.I0(this, abstractC1936u);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + FormatStringOption.SIGN_PLUS + abstractC1936u.size());
    }

    public final String r0(Charset charset) {
        return size() == 0 ? "" : s0(charset);
    }

    protected abstract String s0(Charset charset);

    public abstract int size();

    public final String t0() {
        return r0(C1919n0.f21004a);
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    abstract void z0(AbstractC1934t abstractC1934t) throws IOException;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$k */
    public static final class k extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f21090f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<AbstractC1936u> f21092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f21094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21095e;

        k(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f21091a = i7;
            this.f21092b = new ArrayList<>();
            this.f21094d = new byte[i7];
        }

        private byte[] a(byte[] bArr, int i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i7));
            return bArr2;
        }

        private void b(int i7) {
            this.f21092b.add(new j(this.f21094d));
            int length = this.f21093c + this.f21094d.length;
            this.f21093c = length;
            this.f21094d = new byte[Math.max(this.f21091a, Math.max(i7, length >>> 1))];
            this.f21095e = 0;
        }

        private void c() {
            int i7 = this.f21095e;
            byte[] bArr = this.f21094d;
            if (i7 >= bArr.length) {
                this.f21092b.add(new j(this.f21094d));
                this.f21094d = f21090f;
            } else if (i7 > 0) {
                this.f21092b.add(new j(a(bArr, i7)));
            }
            this.f21093c += this.f21095e;
            this.f21095e = 0;
        }

        public synchronized void d() {
            this.f21092b.clear();
            this.f21093c = 0;
            this.f21095e = 0;
        }

        public synchronized int f() {
            return this.f21093c + this.f21095e;
        }

        public synchronized AbstractC1936u g() {
            c();
            return AbstractC1936u.r(this.f21092b);
        }

        public void i(OutputStream outputStream) throws IOException {
            AbstractC1936u[] abstractC1936uArr;
            byte[] bArr;
            int i7;
            synchronized (this) {
                ArrayList<AbstractC1936u> arrayList = this.f21092b;
                abstractC1936uArr = (AbstractC1936u[]) arrayList.toArray(new AbstractC1936u[arrayList.size()]);
                bArr = this.f21094d;
                i7 = this.f21095e;
            }
            for (AbstractC1936u abstractC1936u : abstractC1936uArr) {
                abstractC1936u.A0(outputStream);
            }
            outputStream.write(a(bArr, i7));
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i7) {
            try {
                if (this.f21095e == this.f21094d.length) {
                    b(1);
                }
                byte[] bArr = this.f21094d;
                int i8 = this.f21095e;
                this.f21095e = i8 + 1;
                bArr[i8] = (byte) i7;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i7, int i8) {
            try {
                byte[] bArr2 = this.f21094d;
                int length = bArr2.length;
                int i9 = this.f21095e;
                if (i8 <= length - i9) {
                    System.arraycopy(bArr, i7, bArr2, i9, i8);
                    this.f21095e += i8;
                } else {
                    int length2 = bArr2.length - i9;
                    System.arraycopy(bArr, i7, bArr2, i9, length2);
                    int i10 = i8 - length2;
                    b(i10);
                    System.arraycopy(bArr, i7 + length2, this.f21094d, 0, i10);
                    this.f21095e = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
