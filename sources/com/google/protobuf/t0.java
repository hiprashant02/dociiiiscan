package com.google.protobuf;

import java.io.InputStream;
import java.io.OutputStream;
/* compiled from: MessageLite.java */
/* loaded from: classes2.dex */
public interface t0 extends u0 {

    /* compiled from: MessageLite.java */
    /* loaded from: classes2.dex */
    public interface a extends u0, Cloneable {
        t0 build();

        t0 buildPartial();

        a clear();

        a clone();

        @Override // com.google.protobuf.u0
        /* synthetic */ t0 getDefaultInstanceForType();

        @Override // com.google.protobuf.u0
        /* synthetic */ boolean isInitialized();

        boolean mergeDelimitedFrom(InputStream inputStream);

        boolean mergeDelimitedFrom(InputStream inputStream, r rVar);

        a mergeFrom(k kVar);

        a mergeFrom(k kVar, r rVar);

        a mergeFrom(l lVar);

        a mergeFrom(l lVar, r rVar);

        a mergeFrom(t0 t0Var);

        a mergeFrom(InputStream inputStream);

        a mergeFrom(InputStream inputStream, r rVar);

        a mergeFrom(byte[] bArr);

        a mergeFrom(byte[] bArr, int i10, int i11);

        a mergeFrom(byte[] bArr, int i10, int i11, r rVar);

        a mergeFrom(byte[] bArr, r rVar);
    }

    @Override // com.google.protobuf.u0
    /* synthetic */ t0 getDefaultInstanceForType();

    d1<? extends t0> getParserForType();

    int getSerializedSize();

    @Override // com.google.protobuf.u0
    /* synthetic */ boolean isInitialized();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    k toByteString();

    void writeDelimitedTo(OutputStream outputStream);

    void writeTo(CodedOutputStream codedOutputStream);

    void writeTo(OutputStream outputStream);
}
