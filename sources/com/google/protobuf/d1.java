package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
/* compiled from: Parser.java */
/* loaded from: classes2.dex */
public interface d1<MessageType> {
    MessageType parseDelimitedFrom(InputStream inputStream);

    MessageType parseDelimitedFrom(InputStream inputStream, r rVar);

    MessageType parseFrom(k kVar);

    MessageType parseFrom(k kVar, r rVar);

    MessageType parseFrom(l lVar);

    MessageType parseFrom(l lVar, r rVar);

    MessageType parseFrom(InputStream inputStream);

    MessageType parseFrom(InputStream inputStream, r rVar);

    MessageType parseFrom(ByteBuffer byteBuffer);

    MessageType parseFrom(ByteBuffer byteBuffer, r rVar);

    MessageType parseFrom(byte[] bArr);

    MessageType parseFrom(byte[] bArr, int i10, int i11);

    MessageType parseFrom(byte[] bArr, int i10, int i11, r rVar);

    MessageType parseFrom(byte[] bArr, r rVar);

    MessageType parsePartialDelimitedFrom(InputStream inputStream);

    MessageType parsePartialDelimitedFrom(InputStream inputStream, r rVar);

    MessageType parsePartialFrom(k kVar);

    MessageType parsePartialFrom(k kVar, r rVar);

    MessageType parsePartialFrom(l lVar);

    MessageType parsePartialFrom(l lVar, r rVar);

    MessageType parsePartialFrom(InputStream inputStream);

    MessageType parsePartialFrom(InputStream inputStream, r rVar);

    MessageType parsePartialFrom(byte[] bArr);

    MessageType parsePartialFrom(byte[] bArr, int i10, int i11);

    MessageType parsePartialFrom(byte[] bArr, int i10, int i11, r rVar);

    MessageType parsePartialFrom(byte[] bArr, r rVar);
}
