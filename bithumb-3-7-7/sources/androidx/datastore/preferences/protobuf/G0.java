package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public interface G0 extends H0 {

    public interface a extends H0, Cloneable {
        /* JADX INFO: renamed from: J7 */
        a l0(AbstractC1942x abstractC1942x, Q q7) throws IOException;

        a O3(AbstractC1936u abstractC1936u) throws InvalidProtocolBufferException;

        a Q3(AbstractC1942x abstractC1942x) throws IOException;

        a V8(byte[] bArr, Q q7) throws InvalidProtocolBufferException;

        a b9(InputStream inputStream, Q q7) throws IOException;

        G0 build();

        G0 buildPartial();

        boolean ce(InputStream inputStream, Q q7) throws IOException;

        a clear();

        /* JADX INFO: renamed from: clone */
        a mo0clone();

        a h9(AbstractC1936u abstractC1936u, Q q7) throws InvalidProtocolBufferException;

        boolean mergeDelimitedFrom(InputStream inputStream) throws IOException;

        a mergeFrom(InputStream inputStream) throws IOException;

        a mergeFrom(byte[] bArr) throws InvalidProtocolBufferException;

        /* JADX INFO: renamed from: mergeFrom */
        a s0(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException;

        a p3(G0 g02);

        /* JADX INFO: renamed from: p4 */
        a t0(byte[] bArr, int i7, int i8, Q q7) throws InvalidProtocolBufferException;
    }

    void R(CodedOutputStream codedOutputStream) throws IOException;

    Y0<? extends G0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    AbstractC1936u toByteString();

    void writeDelimitedTo(OutputStream outputStream) throws IOException;

    void writeTo(OutputStream outputStream) throws IOException;
}
