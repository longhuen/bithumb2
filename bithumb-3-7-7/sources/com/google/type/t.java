package com.google.type;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.protobuf.AbstractC6601i0;
import com.google.protobuf.AbstractC6634u;
import com.google.protobuf.AbstractC6640x;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.S;
import com.google.protobuf.Z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends AbstractC6601i0<t, b> implements u {
    private static final t DEFAULT_INSTANCE;
    public static final int LATITUDE_FIELD_NUMBER = 1;
    public static final int LONGITUDE_FIELD_NUMBER = 2;
    private static volatile Z0<t> PARSER;
    private double latitude_;
    private double longitude_;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f103421a;

        static {
            int[] iArr = new int[AbstractC6601i0.i.values().length];
            f103421a = iArr;
            try {
                iArr[AbstractC6601i0.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f103421a[AbstractC6601i0.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f103421a[AbstractC6601i0.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f103421a[AbstractC6601i0.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f103421a[AbstractC6601i0.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f103421a[AbstractC6601i0.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f103421a[AbstractC6601i0.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends AbstractC6601i0.b<t, b> implements u {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b Af(double d7) {
            copyOnWrite();
            ((t) this.instance).oa(d7);
            return this;
        }

        @Override // com.google.type.u
        public double K6() {
            return ((t) this.instance).K6();
        }

        @Override // com.google.type.u
        public double pa() {
            return ((t) this.instance).pa();
        }

        public b xf() {
            copyOnWrite();
            ((t) this.instance).s4();
            return this;
        }

        public b yf() {
            copyOnWrite();
            ((t) this.instance).E4();
            return this;
        }

        public b zf(double d7) {
            copyOnWrite();
            ((t) this.instance).ia(d7);
            return this;
        }

        private b() {
            super(t.DEFAULT_INSTANCE);
        }
    }

    static {
        t tVar = new t();
        DEFAULT_INSTANCE = tVar;
        AbstractC6601i0.registerDefaultInstance(t.class, tVar);
    }

    private t() {
    }

    public static b A6(t tVar) {
        return DEFAULT_INSTANCE.createBuilder(tVar);
    }

    public static t A8(AbstractC6634u abstractC6634u, S s7) throws InvalidProtocolBufferException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u, s7);
    }

    public static t B6(InputStream inputStream) throws IOException {
        return (t) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E4() {
        this.longitude_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static t I7(InputStream inputStream, S s7) throws IOException {
        return (t) AbstractC6601i0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    public static t J7(AbstractC6634u abstractC6634u) throws InvalidProtocolBufferException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6634u);
    }

    public static t J8(AbstractC6640x abstractC6640x) throws IOException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x);
    }

    public static b L5() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static t N8(AbstractC6640x abstractC6640x, S s7) throws IOException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, abstractC6640x, s7);
    }

    public static t S8(InputStream inputStream) throws IOException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static t V8(InputStream inputStream, S s7) throws IOException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, inputStream, s7);
    }

    public static t b9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static t d5() {
        return DEFAULT_INSTANCE;
    }

    public static t d9(ByteBuffer byteBuffer, S s7) throws InvalidProtocolBufferException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, byteBuffer, s7);
    }

    public static t h9(byte[] bArr) throws InvalidProtocolBufferException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ia(double d7) {
        this.latitude_ = d7;
    }

    public static t j9(byte[] bArr, S s7) throws InvalidProtocolBufferException {
        return (t) AbstractC6601i0.parseFrom(DEFAULT_INSTANCE, bArr, s7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(double d7) {
        this.longitude_ = d7;
    }

    public static Z0<t> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s4() {
        this.latitude_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // com.google.type.u
    public double K6() {
        return this.latitude_;
    }

    @Override // com.google.protobuf.AbstractC6601i0
    protected final Object dynamicMethod(AbstractC6601i0.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f103421a[iVar.ordinal()]) {
            case 1:
                return new t();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC6601i0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"latitude_", "longitude_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z0<t> cVar = PARSER;
                if (cVar == null) {
                    synchronized (t.class) {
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

    @Override // com.google.type.u
    public double pa() {
        return this.longitude_;
    }
}
