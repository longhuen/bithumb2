package kotlin.reflect.jvm.internal.impl.protobuf;

import com.btckorea.bithumb.native_.domain.model.orderbook.format.option.FormatStringOption;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

/* JADX INFO: loaded from: classes5.dex */
class c extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f143163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f143164f;

    private class b implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f143165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f143166b;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(c());
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.d.a
        public byte c() {
            int i7 = this.f143165a;
            if (i7 >= this.f143166b) {
                throw new NoSuchElementException();
            }
            byte[] bArr = c.this.f143232c;
            this.f143165a = i7 + 1;
            return bArr[i7];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f143165a < this.f143166b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int iQ = c.this.Q();
            this.f143165a = iQ;
            this.f143166b = iQ + c.this.size();
        }
    }

    c(byte[] bArr, int i7, int i8) {
        super(bArr);
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(29);
            sb.append("Offset too small: ");
            sb.append(i7);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i8 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Length too small: ");
            sb2.append(i7);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (((long) i7) + ((long) i8) <= bArr.length) {
            this.f143163e = i7;
            this.f143164f = i8;
            return;
        }
        StringBuilder sb3 = new StringBuilder(48);
        sb3.append("Offset+Length too large: ");
        sb3.append(i7);
        sb3.append(FormatStringOption.SIGN_PLUS);
        sb3.append(i8);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.n
    public byte N(int i7) {
        if (i7 < 0) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("Index too small: ");
            sb.append(i7);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        if (i7 < size()) {
            return this.f143232c[this.f143163e + i7];
        }
        int size = size();
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("Index too large: ");
        sb2.append(i7);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.n
    protected int Q() {
        return this.f143163e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.d
    protected void q(byte[] bArr, int i7, int i8, int i9) {
        System.arraycopy(this.f143232c, Q() + i7, bArr, i8, i9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.d
    public int size() {
        return this.f143164f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.d, java.lang.Iterable
    /* JADX INFO: renamed from: y */
    public d.a iterator() {
        return new b();
    }
}
