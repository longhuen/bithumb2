package com.google.protobuf;

import com.google.protobuf.AbstractC6601i0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class E extends AbstractC6601i0<E, b> implements F {
    private static final E DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile Z0<E> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102604a;

        static {
            int[] iArr = new int[AbstractC6601i0.i.values().length];
            f102604a = iArr;
            try {
                iArr[AbstractC6601i0.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102604a[AbstractC6601i0.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102604a[AbstractC6601i0.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f102604a[AbstractC6601i0.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f102604a[AbstractC6601i0.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f102604a[AbstractC6601i0.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f102604a[AbstractC6601i0.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends AbstractC6601i0.b<E, b> implements F {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b Af(long j7) {
            copyOnWrite();
            ((E) this.instance).oa(j7);
            return this;
        }

        @Override // com.google.protobuf.F
        public int o() {
            return ((E) this.instance).o();
        }

        @Override // com.google.protobuf.F
        public long w() {
            return ((E) this.instance).w();
        }

        public b xf() {
            copyOnWrite();
            ((E) this.instance).s4();
            return this;
        }

        public b yf() {
            copyOnWrite();
            ((E) this.instance).E4();
            return this;
        }

        public b zf(int i7) {
            copyOnWrite();
            ((E) this.instance).ia(i7);
            return this;
        }

        private b() {
            super(E.DEFAULT_INSTANCE);
        }
    }

    static {
        E e7 = new E();
        DEFAULT_INSTANCE = e7;
        AbstractC6601i0.registerDefaultInstance(E.class, e7);
    }

    private E() {
    }

    public static b A6(E e7) {
        return DEFAULT_INSTANCE.createBuilder(e7);
    }

    public static E A8(AbstractC6634u abstractC6634u, S s7) throws InvalidProtocolBufferException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u, s7);
    }

    public static E B6(InputStream inputStream) throws IOException {
        return (E) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E4() {
        this.seconds_ = 0L;
    }

    public static E I7(InputStream inputStream, S s7) throws IOException {
        return (E) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    public static E J7(AbstractC6634u abstractC6634u) throws InvalidProtocolBufferException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u);
    }

    public static E J8(AbstractC6640x abstractC6640x) throws IOException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x);
    }

    public static b L5() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static E N8(AbstractC6640x abstractC6640x, S s7) throws IOException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x, s7);
    }

    public static E S8(InputStream inputStream) throws IOException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static E V8(InputStream inputStream, S s7) throws IOException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    public static E b9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static E d5() {
        return DEFAULT_INSTANCE;
    }

    public static E d9(ByteBuffer byteBuffer, S s7) throws InvalidProtocolBufferException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer, s7);
    }

    public static E h9(byte[] bArr) throws InvalidProtocolBufferException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ia(int i7) {
        this.nanos_ = i7;
    }

    public static E j9(byte[] bArr, S s7) throws InvalidProtocolBufferException {
        return (E) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr, s7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(long j7) {
        this.seconds_ = j7;
    }

    public static Z0<E> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s4() {
        this.nanos_ = 0;
    }

    @Override // com.google.protobuf.AbstractC6601i0
    protected final Object dynamicMethod(AbstractC6601i0.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f102604a[iVar.ordinal()]) {
            case 1:
                return new E();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC6601i0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z0<E> cVar = PARSER;
                if (cVar == null) {
                    synchronized (E.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new AbstractC6601i0.c<>(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.F
    public int o() {
        return this.nanos_;
    }

    @Override // com.google.protobuf.F
    public long w() {
        return this.seconds_;
    }
}
