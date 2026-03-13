package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

/* JADX INFO: loaded from: classes5.dex */
class n extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f143232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f143233d = 0;

    private class b implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f143234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f143235b;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(c());
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.d.a
        public byte c() {
            try {
                byte[] bArr = n.this.f143232c;
                int i7 = this.f143234a;
                this.f143234a = i7 + 1;
                return bArr[i7];
            } catch (ArrayIndexOutOfBoundsException e7) {
                throw new NoSuchElementException(e7.getMessage());
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f143234a < this.f143235b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f143234a = 0;
            this.f143235b = n.this.size();
        }
    }

    n(byte[] bArr) {
        this.f143232c = bArr;
    }

    static int R(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            i7 = (i7 * 31) + bArr[i10];
        }
        return i7;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public e A() {
        return e.h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int C(int i7, int i8, int i9) {
        return R(i7, this.f143232c, Q() + i8, i9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int F(int i7, int i8, int i9) {
        int iQ = Q() + i8;
        return v.g(i7, this.f143232c, iQ, i9 + iQ);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int G() {
        return this.f143233d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public String I(String str) throws UnsupportedEncodingException {
        return new String(this.f143232c, Q(), size(), str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    void M(OutputStream outputStream, int i7, int i8) throws IOException {
        outputStream.write(this.f143232c, Q() + i7, i8);
    }

    public byte N(int i7) {
        return this.f143232c[i7];
    }

    boolean P(n nVar, int i7, int i8) {
        if (i8 > nVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i8);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i7 + i8 > nVar.size()) {
            int size2 = nVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i7);
            sb2.append(", ");
            sb2.append(i8);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f143232c;
        byte[] bArr2 = nVar.f143232c;
        int iQ = Q() + i8;
        int iQ2 = Q();
        int iQ3 = nVar.Q() + i7;
        while (iQ2 < iQ) {
            if (bArr[iQ2] != bArr2[iQ3]) {
                return false;
            }
            iQ2++;
            iQ3++;
        }
        return true;
    }

    protected int Q() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) || size() != ((d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof n) {
            return P((n) obj, 0, size());
        }
        if (obj instanceof s) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
        sb.append("Has a new type of ByteString been created? Found ");
        sb.append(strValueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public int hashCode() {
        int iC = this.f143233d;
        if (iC == 0) {
            int size = size();
            iC = C(size, 0, size);
            if (iC == 0) {
                iC = 1;
            }
            this.f143233d = iC;
        }
        return iC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected void q(byte[] bArr, int i7, int i8, int i9) {
        System.arraycopy(this.f143232c, i7, bArr, i8, i9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int r() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int size() {
        return this.f143232c.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected boolean t() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public boolean v() {
        int iQ = Q();
        return v.f(this.f143232c, iQ, size() + iQ);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d, java.lang.Iterable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public d.a iterator() {
        return new b();
    }
}
