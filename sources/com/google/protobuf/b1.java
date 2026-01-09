package com.google.protobuf;

import com.google.protobuf.k;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NioByteString.java */
/* loaded from: classes2.dex */
public final class b1 extends k.i {
    private final ByteBuffer buffer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(ByteBuffer byteBuffer) {
        c0.checkNotNull(byteBuffer, "buffer");
        this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private ByteBuffer slice(int i10, int i11) {
        if (i10 >= this.buffer.position() && i11 <= this.buffer.limit() && i10 <= i11) {
            ByteBuffer slice = this.buffer.slice();
            e0.position(slice, i10 - this.buffer.position());
            e0.limit(slice, i11 - this.buffer.position());
            return slice;
        }
        throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private Object writeReplace() {
        return k.copyFrom(this.buffer.slice());
    }

    @Override // com.google.protobuf.k
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.k
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.k
    public byte byteAt(int i10) {
        try {
            return this.buffer.get(i10);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // com.google.protobuf.k
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        ByteBuffer slice = this.buffer.slice();
        e0.position(slice, i10);
        slice.get(bArr, i11, i12);
    }

    @Override // com.google.protobuf.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (size() != kVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof b1) {
            return this.buffer.equals(((b1) obj).buffer);
        }
        if (obj instanceof k1) {
            return obj.equals(this);
        }
        return this.buffer.equals(kVar.asReadOnlyByteBuffer());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k.i
    public boolean equalsRange(k kVar, int i10, int i11) {
        return substring(0, i11).equals(kVar.substring(i10, i11 + i10));
    }

    @Override // com.google.protobuf.k
    public byte internalByteAt(int i10) {
        return byteAt(i10);
    }

    @Override // com.google.protobuf.k
    public boolean isValidUtf8() {
        return y1.isValidUtf8(this.buffer);
    }

    @Override // com.google.protobuf.k
    public l newCodedInput() {
        return l.newInstance(this.buffer, true);
    }

    @Override // com.google.protobuf.k
    public InputStream newInput() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public int partialHash(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.buffer.get(i13);
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        return y1.partialIsValidUtf8(i10, this.buffer, i11, i12 + i11);
    }

    @Override // com.google.protobuf.k
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.protobuf.k
    public k substring(int i10, int i11) {
        try {
            return new b1(slice(i10, i11));
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // com.google.protobuf.k
    protected String toStringInternal(Charset charset) {
        byte[] byteArray;
        int length;
        int i10;
        if (this.buffer.hasArray()) {
            byteArray = this.buffer.array();
            i10 = this.buffer.arrayOffset() + this.buffer.position();
            length = this.buffer.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            i10 = 0;
        }
        return new String(byteArray, i10, length, charset);
    }

    @Override // com.google.protobuf.k
    public void writeTo(OutputStream outputStream) {
        outputStream.write(toByteArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k
    public void writeToInternal(OutputStream outputStream, int i10, int i11) {
        if (this.buffer.hasArray()) {
            outputStream.write(this.buffer.array(), this.buffer.arrayOffset() + this.buffer.position() + i10, i11);
            return;
        }
        i.write(slice(i10, i11 + i10), outputStream);
    }

    /* compiled from: NioByteString.java */
    /* loaded from: classes2.dex */
    class a extends InputStream {
        private final ByteBuffer buf;

        a() {
            this.buf = b1.this.buffer.slice();
        }

        @Override // java.io.InputStream
        public int available() {
            return this.buf.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            e0.mark(this.buf);
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.buf.hasRemaining()) {
                return this.buf.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public void reset() {
            try {
                e0.reset(this.buf);
            } catch (InvalidMarkException e10) {
                throw new IOException(e10);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            if (this.buf.hasRemaining()) {
                int min = Math.min(i11, this.buf.remaining());
                this.buf.get(bArr, i10, min);
                return min;
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k
    public void writeTo(j jVar) {
        jVar.writeLazy(this.buffer.slice());
    }
}
