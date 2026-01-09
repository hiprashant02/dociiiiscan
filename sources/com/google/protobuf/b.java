package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.t0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
/* compiled from: AbstractParser.java */
/* loaded from: classes2.dex */
public abstract class b<MessageType extends t0> implements d1<MessageType> {
    private static final r EMPTY_REGISTRY = r.getEmptyRegistry();

    private MessageType checkMessageInitialized(MessageType messagetype) {
        if (messagetype != null && !messagetype.isInitialized()) {
            throw newUninitializedMessageException(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
        }
        return messagetype;
    }

    private UninitializedMessageException newUninitializedMessageException(MessageType messagetype) {
        if (messagetype instanceof a) {
            return ((a) messagetype).newUninitializedMessageException();
        }
        return new UninitializedMessageException(messagetype);
    }

    @Override // com.google.protobuf.d1
    public abstract /* synthetic */ Object parsePartialFrom(l lVar, r rVar);

    @Override // com.google.protobuf.d1
    public MessageType parseDelimitedFrom(InputStream inputStream, r rVar) {
        return checkMessageInitialized(parsePartialDelimitedFrom(inputStream, rVar));
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialDelimitedFrom(InputStream inputStream, r rVar) {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            return parsePartialFrom((InputStream) new a.AbstractC0380a.C0381a(inputStream, l.readRawVarint32(read, inputStream)), rVar);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10);
        }
    }

    @Override // com.google.protobuf.d1
    public MessageType parseDelimitedFrom(InputStream inputStream) {
        return parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialDelimitedFrom(InputStream inputStream) {
        return parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(l lVar) {
        return (MessageType) parsePartialFrom(lVar, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(k kVar, r rVar) {
        l newCodedInput = kVar.newCodedInput();
        MessageType messagetype = (MessageType) parsePartialFrom(newCodedInput, rVar);
        try {
            newCodedInput.checkLastTagWas(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.d1
    public MessageType parseFrom(l lVar, r rVar) {
        return (MessageType) checkMessageInitialized((t0) parsePartialFrom(lVar, rVar));
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(l lVar) {
        return parseFrom(lVar, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(k kVar, r rVar) {
        return checkMessageInitialized(parsePartialFrom(kVar, rVar));
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(k kVar) {
        return parsePartialFrom(kVar, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(k kVar) {
        return parseFrom(kVar, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(byte[] bArr, int i10, int i11, r rVar) {
        l newInstance = l.newInstance(bArr, i10, i11);
        MessageType messagetype = (MessageType) parsePartialFrom(newInstance, rVar);
        try {
            newInstance.checkLastTagWas(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.d1
    public MessageType parseFrom(ByteBuffer byteBuffer, r rVar) {
        l newInstance = l.newInstance(byteBuffer);
        t0 t0Var = (t0) parsePartialFrom(newInstance, rVar);
        try {
            newInstance.checkLastTagWas(0);
            return (MessageType) checkMessageInitialized(t0Var);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(t0Var);
        }
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(byte[] bArr, int i10, int i11) {
        return parsePartialFrom(bArr, i10, i11, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(byte[] bArr, r rVar) {
        return parsePartialFrom(bArr, 0, bArr.length, rVar);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(ByteBuffer byteBuffer) {
        return parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(byte[] bArr) {
        return parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(byte[] bArr, int i10, int i11, r rVar) {
        return checkMessageInitialized(parsePartialFrom(bArr, i10, i11, rVar));
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(InputStream inputStream, r rVar) {
        l newInstance = l.newInstance(inputStream);
        MessageType messagetype = (MessageType) parsePartialFrom(newInstance, rVar);
        try {
            newInstance.checkLastTagWas(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        }
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(byte[] bArr, int i10, int i11) {
        return parseFrom(bArr, i10, i11, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(byte[] bArr, r rVar) {
        return parseFrom(bArr, 0, bArr.length, rVar);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(byte[] bArr) {
        return parseFrom(bArr, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(InputStream inputStream, r rVar) {
        return checkMessageInitialized(parsePartialFrom(inputStream, rVar));
    }

    @Override // com.google.protobuf.d1
    public MessageType parsePartialFrom(InputStream inputStream) {
        return parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.d1
    public MessageType parseFrom(InputStream inputStream) {
        return parseFrom(inputStream, EMPTY_REGISTRY);
    }
}
