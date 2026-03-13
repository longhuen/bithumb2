package com.google.protobuf;

import com.google.protobuf.AbstractC6601i0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6591f extends AbstractC6601i0<C6591f, b> implements InterfaceC6594g {
    private static final C6591f DEFAULT_INSTANCE;
    private static volatile Z0<C6591f> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private AbstractC6634u value_ = AbstractC6634u.f103191e;

    /* JADX INFO: renamed from: com.google.protobuf.f$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102987a;

        static {
            int[] iArr = new int[AbstractC6601i0.i.values().length];
            f102987a = iArr;
            try {
                iArr[AbstractC6601i0.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102987a[AbstractC6601i0.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102987a[AbstractC6601i0.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f102987a[AbstractC6601i0.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f102987a[AbstractC6601i0.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f102987a[AbstractC6601i0.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f102987a[AbstractC6601i0.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.f$b */
    public static final class b extends AbstractC6601i0.b<C6591f, b> implements InterfaceC6594g {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b Af(AbstractC6634u abstractC6634u) {
            copyOnWrite();
            ((C6591f) this.instance).ra(abstractC6634u);
            return this;
        }

        public b Bf(AbstractC6634u abstractC6634u) {
            copyOnWrite();
            ((C6591f) this.instance).xa(abstractC6634u);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC6594g
        public AbstractC6634u J() {
            return ((C6591f) this.instance).J();
        }

        @Override // com.google.protobuf.InterfaceC6594g
        public String K() {
            return ((C6591f) this.instance).K();
        }

        @Override // com.google.protobuf.InterfaceC6594g
        public AbstractC6634u getValue() {
            return ((C6591f) this.instance).getValue();
        }

        public b xf() {
            copyOnWrite();
            ((C6591f) this.instance).E4();
            return this;
        }

        public b yf() {
            copyOnWrite();
            ((C6591f) this.instance).d5();
            return this;
        }

        public b zf(String str) {
            copyOnWrite();
            ((C6591f) this.instance).oa(str);
            return this;
        }

        private b() {
            super(C6591f.DEFAULT_INSTANCE);
        }
    }

    static {
        C6591f c6591f = new C6591f();
        DEFAULT_INSTANCE = c6591f;
        AbstractC6601i0.registerDefaultInstance(C6591f.class, c6591f);
    }

    private C6591f() {
    }

    public static b A6() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static C6591f A8(AbstractC6634u abstractC6634u) throws InvalidProtocolBufferException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u);
    }

    public static b B6(C6591f c6591f) {
        return DEFAULT_INSTANCE.createBuilder(c6591f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E4() {
        this.typeUrl_ = L5().K();
    }

    public static C6591f I7(InputStream inputStream) throws IOException {
        return (C6591f) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static C6591f J7(InputStream inputStream, S s7) throws IOException {
        return (C6591f) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    public static C6591f J8(AbstractC6634u abstractC6634u, S s7) throws InvalidProtocolBufferException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u, s7);
    }

    public static C6591f L5() {
        return DEFAULT_INSTANCE;
    }

    public static C6591f N8(AbstractC6640x abstractC6640x) throws IOException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x);
    }

    public static C6591f S8(AbstractC6640x abstractC6640x, S s7) throws IOException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x, s7);
    }

    public static C6591f V8(InputStream inputStream) throws IOException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static C6591f b9(InputStream inputStream, S s7) throws IOException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d5() {
        this.value_ = L5().getValue();
    }

    public static C6591f d9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static C6591f h9(ByteBuffer byteBuffer, S s7) throws InvalidProtocolBufferException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer, s7);
    }

    public static C6591f ia(byte[] bArr, S s7) throws InvalidProtocolBufferException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr, s7);
    }

    public static C6591f j9(byte[] bArr) throws InvalidProtocolBufferException {
        return (C6591f) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    public static Z0<C6591f> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ra(AbstractC6634u abstractC6634u) {
        AbstractC6576a.checkByteStringIsUtf8(abstractC6634u);
        this.typeUrl_ = abstractC6634u.t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xa(AbstractC6634u abstractC6634u) {
        abstractC6634u.getClass();
        this.value_ = abstractC6634u;
    }

    @Override // com.google.protobuf.InterfaceC6594g
    public AbstractC6634u J() {
        return AbstractC6634u.F(this.typeUrl_);
    }

    @Override // com.google.protobuf.InterfaceC6594g
    public String K() {
        return this.typeUrl_;
    }

    @Override // com.google.protobuf.AbstractC6601i0
    protected final Object dynamicMethod(AbstractC6601i0.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f102987a[iVar.ordinal()]) {
            case 1:
                return new C6591f();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC6601i0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z0<C6591f> cVar = PARSER;
                if (cVar == null) {
                    synchronized (C6591f.class) {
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

    @Override // com.google.protobuf.InterfaceC6594g
    public AbstractC6634u getValue() {
        return this.value_;
    }
}
