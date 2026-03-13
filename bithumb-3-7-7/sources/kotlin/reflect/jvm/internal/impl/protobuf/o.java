package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface o extends p {

    public interface a extends Cloneable, p {
        /* JADX INFO: renamed from: E4 */
        a c(e eVar, f fVar) throws IOException;

        o build();
    }

    void a(CodedOutputStream codedOutputStream) throws IOException;

    q<? extends o> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
