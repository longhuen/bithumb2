package com.google.protobuf;

import com.google.protobuf.AbstractC6601i0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6592f0 extends AbstractC6601i0<C6592f0, b> implements InterfaceC6595g0 {
    private static final C6592f0 DEFAULT_INSTANCE;
    private static volatile Z0<C6592f0> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private float value_;

    /* JADX INFO: renamed from: com.google.protobuf.f0$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102988a;

        static {
            int[] iArr = new int[AbstractC6601i0.i.values().length];
            f102988a = iArr;
            try {
                iArr[AbstractC6601i0.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102988a[AbstractC6601i0.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102988a[AbstractC6601i0.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f102988a[AbstractC6601i0.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f102988a[AbstractC6601i0.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f102988a[AbstractC6601i0.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f102988a[AbstractC6601i0.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.f0$b */
    public static final class b extends AbstractC6601i0.b<C6592f0, b> implements InterfaceC6595g0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.protobuf.InterfaceC6595g0
        public float getValue() {
            return ((C6592f0) this.instance).getValue();
        }

        public b xf() {
            copyOnWrite();
            ((C6592f0) this.instance).Q3();
            return this;
        }

        public b yf(float f7) {
            copyOnWrite();
            ((C6592f0) this.instance).h9(f7);
            return this;
        }

        private b() {
            super(C6592f0.DEFAULT_INSTANCE);
        }
    }

    static {
        C6592f0 c6592f0 = new C6592f0();
        DEFAULT_INSTANCE = c6592f0;
        AbstractC6601i0.registerDefaultInstance(C6592f0.class, c6592f0);
    }

    private C6592f0() {
    }

    public static C6592f0 A6(InputStream inputStream, S s7) throws IOException {
        return (C6592f0) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    public static C6592f0 A8(AbstractC6640x abstractC6640x, S s7) throws IOException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x, s7);
    }

    public static C6592f0 B6(AbstractC6634u abstractC6634u) throws InvalidProtocolBufferException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u);
    }

    public static b E4(C6592f0 c6592f0) {
        return DEFAULT_INSTANCE.createBuilder(c6592f0);
    }

    public static C6592f0 I7(AbstractC6634u abstractC6634u, S s7) throws InvalidProtocolBufferException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u, s7);
    }

    public static C6592f0 J7(AbstractC6640x abstractC6640x) throws IOException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x);
    }

    public static C6592f0 J8(InputStream inputStream) throws IOException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static C6592f0 L5(InputStream inputStream) throws IOException {
        return (C6592f0) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static C6592f0 N8(InputStream inputStream, S s7) throws IOException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q3() {
        this.value_ = 0.0f;
    }

    public static C6592f0 S8(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static C6592f0 V8(ByteBuffer byteBuffer, S s7) throws InvalidProtocolBufferException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer, s7);
    }

    public static C6592f0 b9(byte[] bArr) throws InvalidProtocolBufferException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static C6592f0 d5(float f7) {
        return s4().yf(f7).build();
    }

    public static C6592f0 d9(byte[] bArr, S s7) throws InvalidProtocolBufferException {
        return (C6592f0) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr, s7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h9(float f7) {
        this.value_ = f7;
    }

    public static C6592f0 p4() {
        return DEFAULT_INSTANCE;
    }

    public static Z0<C6592f0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static b s4() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.AbstractC6601i0
    protected final Object dynamicMethod(AbstractC6601i0.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f102988a[iVar.ordinal()]) {
            case 1:
                return new C6592f0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC6601i0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z0<C6592f0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (C6592f0.class) {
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

    @Override // com.google.protobuf.InterfaceC6595g0
    public float getValue() {
        return this.value_;
    }
}
