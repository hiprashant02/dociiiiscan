package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0380a;
import com.google.protobuf.k;
import com.google.protobuf.t0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
/* compiled from: AbstractMessageLite.java */
/* loaded from: classes2.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0380a<MessageType, BuilderType>> implements t0 {
    protected int memoizedHashCode = 0;

    /* compiled from: AbstractMessageLite.java */
    /* renamed from: com.google.protobuf.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0380a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0380a<MessageType, BuilderType>> implements t0.a {
        @Deprecated
        protected static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t10 : iterable) {
                if (t10 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t10);
            }
        }

        private String getReadingExceptionMessage(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public static UninitializedMessageException newUninitializedMessageException(t0 t0Var) {
            return new UninitializedMessageException(t0Var);
        }

        @Override // com.google.protobuf.t0.a
        public abstract /* synthetic */ t0 build();

        @Override // com.google.protobuf.t0.a
        public abstract /* synthetic */ t0 buildPartial();

        @Override // com.google.protobuf.t0.a
        public abstract /* synthetic */ t0.a clear();

        @Override // 
        /* renamed from: clone */
        public abstract BuilderType mo4clone();

        @Override // com.google.protobuf.t0.a, com.google.protobuf.u0
        public abstract /* synthetic */ t0 getDefaultInstanceForType();

        protected abstract BuilderType internalMergeFrom(MessageType messagetype);

        @Override // com.google.protobuf.t0.a, com.google.protobuf.u0
        public abstract /* synthetic */ boolean isInitialized();

        @Override // com.google.protobuf.t0.a
        public boolean mergeDelimitedFrom(InputStream inputStream, r rVar) {
            int read = inputStream.read();
            if (read == -1) {
                return false;
            }
            mergeFrom((InputStream) new C0381a(inputStream, l.readRawVarint32(read, inputStream)), rVar);
            return true;
        }

        @Override // com.google.protobuf.t0.a
        public abstract BuilderType mergeFrom(l lVar, r rVar);

        protected static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            c0.checkNotNull(iterable);
            if (iterable instanceof i0) {
                List<?> underlyingElements = ((i0) iterable).getUnderlyingElements();
                i0 i0Var = (i0) list;
                int size = list.size();
                for (Object obj : underlyingElements) {
                    if (obj == null) {
                        String str = "Element at index " + (i0Var.size() - size) + " is null.";
                        for (int size2 = i0Var.size() - 1; size2 >= size; size2--) {
                            i0Var.remove(size2);
                        }
                        throw new NullPointerException(str);
                    } else if (obj instanceof k) {
                        i0Var.add((k) obj);
                    } else {
                        i0Var.add((i0) ((String) obj));
                    }
                }
            } else if (iterable instanceof e1) {
                list.addAll((Collection) iterable);
            } else {
                addAllCheckingNulls(iterable, list);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AbstractMessageLite.java */
        /* renamed from: com.google.protobuf.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0381a extends FilterInputStream {
            private int limit;

            /* JADX INFO: Access modifiers changed from: package-private */
            public C0381a(InputStream inputStream, int i10) {
                super(inputStream);
                this.limit = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.limit);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() {
                if (this.limit <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read >= 0) {
                    this.limit--;
                }
                return read;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) {
                int skip = (int) super.skip(Math.min(j10, this.limit));
                if (skip >= 0) {
                    this.limit -= skip;
                }
                return skip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) {
                int i12 = this.limit;
                if (i12 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i10, Math.min(i11, i12));
                if (read >= 0) {
                    this.limit -= read;
                }
                return read;
            }
        }

        @Override // com.google.protobuf.t0.a
        public boolean mergeDelimitedFrom(InputStream inputStream) {
            return mergeDelimitedFrom(inputStream, r.getEmptyRegistry());
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(l lVar) {
            return mergeFrom(lVar, r.getEmptyRegistry());
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(k kVar) {
            try {
                l newCodedInput = kVar.newCodedInput();
                mergeFrom(newCodedInput);
                newCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e11);
            }
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(k kVar, r rVar) {
            try {
                l newCodedInput = kVar.newCodedInput();
                mergeFrom(newCodedInput, rVar);
                newCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e11);
            }
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(byte[] bArr) {
            return mergeFrom(bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(byte[] bArr, int i10, int i11) {
            try {
                l newInstance = l.newInstance(bArr, i10, i11);
                mergeFrom(newInstance);
                newInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e11);
            }
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(byte[] bArr, r rVar) {
            return mergeFrom(bArr, 0, bArr.length, rVar);
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(byte[] bArr, int i10, int i11, r rVar) {
            try {
                l newInstance = l.newInstance(bArr, i10, i11);
                mergeFrom(newInstance, rVar);
                newInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e11);
            }
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(InputStream inputStream) {
            l newInstance = l.newInstance(inputStream);
            mergeFrom(newInstance);
            newInstance.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(InputStream inputStream, r rVar) {
            l newInstance = l.newInstance(inputStream);
            mergeFrom(newInstance, rVar);
            newInstance.checkLastTagWas(0);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.t0.a
        public BuilderType mergeFrom(t0 t0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(t0Var)) {
                return (BuilderType) internalMergeFrom((a) t0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    protected static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0380a.addAll((Iterable) iterable, (List) collection);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void checkByteStringIsUtf8(k kVar) {
        if (kVar.isValidUtf8()) {
            return;
        }
        throw new IllegalArgumentException("Byte string is not UTF-8.");
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.t0, com.google.protobuf.u0
    public abstract /* synthetic */ t0 getDefaultInstanceForType();

    int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.t0
    public abstract /* synthetic */ d1 getParserForType();

    @Override // com.google.protobuf.t0
    public abstract /* synthetic */ int getSerializedSize();

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSerializedSize(l1 l1Var) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize == -1) {
            int serializedSize = l1Var.getSerializedSize(this);
            setMemoizedSerializedSize(serializedSize);
            return serializedSize;
        }
        return memoizedSerializedSize;
    }

    @Override // com.google.protobuf.t0, com.google.protobuf.u0
    public abstract /* synthetic */ boolean isInitialized();

    @Override // com.google.protobuf.t0
    public abstract /* synthetic */ t0.a newBuilderForType();

    /* JADX INFO: Access modifiers changed from: package-private */
    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    void setMemoizedSerializedSize(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.t0
    public abstract /* synthetic */ t0.a toBuilder();

    @Override // com.google.protobuf.t0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream newInstance = CodedOutputStream.newInstance(bArr);
            writeTo(newInstance);
            newInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e10);
        }
    }

    @Override // com.google.protobuf.t0
    public k toByteString() {
        try {
            k.h newCodedBuilder = k.newCodedBuilder(getSerializedSize());
            writeTo(newCodedBuilder.getCodedOutput());
            return newCodedBuilder.build();
        } catch (IOException e10) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e10);
        }
    }

    @Override // com.google.protobuf.t0
    public void writeDelimitedTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        CodedOutputStream newInstance = CodedOutputStream.newInstance(outputStream, CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeUInt32SizeNoTag(serializedSize) + serializedSize));
        newInstance.writeUInt32NoTag(serializedSize);
        writeTo(newInstance);
        newInstance.flush();
    }

    @Override // com.google.protobuf.t0
    public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream);

    @Override // com.google.protobuf.t0
    public void writeTo(OutputStream outputStream) {
        CodedOutputStream newInstance = CodedOutputStream.newInstance(outputStream, CodedOutputStream.computePreferredBufferSize(getSerializedSize()));
        writeTo(newInstance);
        newInstance.flush();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC0380a.addAll((Iterable) iterable, (List) list);
    }
}
