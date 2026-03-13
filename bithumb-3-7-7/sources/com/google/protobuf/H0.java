package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface H0 extends I0 {

    public interface a extends I0, Cloneable {
        H0 build();

        H0 buildPartial();

        a clear();

        /* JADX INFO: renamed from: clone */
        a mo105clone();

        boolean mergeDelimitedFrom(InputStream inputStream) throws IOException;

        boolean mergeDelimitedFrom(InputStream inputStream, S s7) throws IOException;

        a mergeFrom(H0 h02);

        a mergeFrom(AbstractC6634u abstractC6634u) throws InvalidProtocolBufferException;

        a mergeFrom(AbstractC6634u abstractC6634u, S s7) throws InvalidProtocolBufferException;

        a mergeFrom(AbstractC6640x abstractC6640x) throws IOException;

        a mergeFrom(AbstractC6640x abstractC6640x, S s7) throws IOException;

        a mergeFrom(InputStream inputStream) throws IOException;

        a mergeFrom(InputStream inputStream, S s7) throws IOException;

        a mergeFrom(byte[] bArr) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, int i7, int i8) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, int i7, int i8, S s7) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, S s7) throws InvalidProtocolBufferException;
    }

    Z0<? extends H0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    AbstractC6634u toByteString();

    void writeDelimitedTo(OutputStream outputStream) throws IOException;

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    void writeTo(OutputStream outputStream) throws IOException;
}
