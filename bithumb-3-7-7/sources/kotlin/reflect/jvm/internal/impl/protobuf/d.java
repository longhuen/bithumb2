package kotlin.reflect.jvm.internal.impl.protobuf;

import com.btckorea.bithumb.native_.domain.model.orderbook.format.option.FormatStringOption;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f143168a = new n(new byte[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f143169b = false;

    public interface a extends Iterator<Byte> {
        byte c();
    }

    d() {
    }

    public static b B() {
        return new b(128);
    }

    private static d b(Iterator<d> it, int i7) {
        if (i7 == 1) {
            return it.next();
        }
        int i8 = i7 >>> 1;
        return b(it, i8).h(b(it, i7 - i8));
    }

    public static d i(Iterable<d> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator<d> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList.isEmpty() ? f143168a : b(arrayList.iterator(), arrayList.size());
    }

    public static d j(byte[] bArr) {
        return l(bArr, 0, bArr.length);
    }

    public static d l(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        return new n(bArr2);
    }

    public static d o(String str) {
        try {
            return new n(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("UTF-8 not supported?", e7);
        }
    }

    public abstract e A();

    protected abstract int C(int i7, int i8, int i9);

    protected abstract int F(int i7, int i8, int i9);

    protected abstract int G();

    public byte[] H() {
        int size = size();
        if (size == 0) {
            return i.f143221a;
        }
        byte[] bArr = new byte[size];
        q(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String I(String str) throws UnsupportedEncodingException;

    public String J() {
        try {
            return I("UTF-8");
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("UTF-8 not supported?", e7);
        }
    }

    void K(OutputStream outputStream, int i7, int i8) throws IOException {
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i7);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i8 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i8);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i9 = i7 + i8;
        if (i9 <= size()) {
            if (i8 > 0) {
                M(outputStream, i7, i8);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i9);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    abstract void M(OutputStream outputStream, int i7, int i8) throws IOException;

    public d h(d dVar) {
        int size = size();
        int size2 = dVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return s.R(this, dVar);
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("ByteString would be too long: ");
        sb.append(size);
        sb.append(FormatStringOption.SIGN_PLUS);
        sb.append(size2);
        throw new IllegalArgumentException(sb.toString());
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void p(byte[] bArr, int i7, int i8, int i9) {
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i7);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i8 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Target offset < 0: ");
            sb2.append(i8);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i9 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i9);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i10 = i7 + i9;
        if (i10 > size()) {
            StringBuilder sb4 = new StringBuilder(34);
            sb4.append("Source end offset < 0: ");
            sb4.append(i10);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i11 = i8 + i9;
        if (i11 <= bArr.length) {
            if (i9 > 0) {
                q(bArr, i7, i8, i9);
            }
        } else {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Target end offset < 0: ");
            sb5.append(i11);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
    }

    protected abstract void q(byte[] bArr, int i7, int i8, int i9);

    protected abstract int r();

    public abstract int size();

    protected abstract boolean t();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract boolean v();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: y */
    public abstract a iterator();

    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f143170f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f143171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<d> f143172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f143173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f143174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f143175e;

        b(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f143171a = i7;
            this.f143172b = new ArrayList<>();
            this.f143174d = new byte[i7];
        }

        private byte[] a(byte[] bArr, int i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i7));
            return bArr2;
        }

        private void b(int i7) {
            this.f143172b.add(new n(this.f143174d));
            int length = this.f143173c + this.f143174d.length;
            this.f143173c = length;
            this.f143174d = new byte[Math.max(this.f143171a, Math.max(i7, length >>> 1))];
            this.f143175e = 0;
        }

        private void c() {
            int i7 = this.f143175e;
            byte[] bArr = this.f143174d;
            if (i7 >= bArr.length) {
                this.f143172b.add(new n(this.f143174d));
                this.f143174d = f143170f;
            } else if (i7 > 0) {
                this.f143172b.add(new n(a(bArr, i7)));
            }
            this.f143173c += this.f143175e;
            this.f143175e = 0;
        }

        public synchronized int d() {
            return this.f143173c + this.f143175e;
        }

        public synchronized d f() {
            c();
            return d.i(this.f143172b);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(d()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i7) {
            try {
                if (this.f143175e == this.f143174d.length) {
                    b(1);
                }
                byte[] bArr = this.f143174d;
                int i8 = this.f143175e;
                this.f143175e = i8 + 1;
                bArr[i8] = (byte) i7;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i7, int i8) {
            try {
                byte[] bArr2 = this.f143174d;
                int length = bArr2.length;
                int i9 = this.f143175e;
                if (i8 <= length - i9) {
                    System.arraycopy(bArr, i7, bArr2, i9, i8);
                    this.f143175e += i8;
                } else {
                    int length2 = bArr2.length - i9;
                    System.arraycopy(bArr, i7, bArr2, i9, length2);
                    int i10 = i8 - length2;
                    b(i10);
                    System.arraycopy(bArr, i7 + length2, this.f143174d, 0, i10);
                    this.f143175e = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
