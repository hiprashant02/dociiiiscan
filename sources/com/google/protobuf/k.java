package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
/* compiled from: ByteString.java */
/* loaded from: classes2.dex */
public abstract class k implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final k EMPTY = new j(c0.EMPTY_BYTE_ARRAY);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<k> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final f byteArrayCopier;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public class a extends c {
        private final int limit;
        private int position = 0;

        a() {
            this.limit = k.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.position < this.limit) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.k.c, com.google.protobuf.k.g
        public byte nextByte() {
            int i10 = this.position;
            if (i10 < this.limit) {
                this.position = i10 + 1;
                return k.this.internalByteAt(i10);
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    class b implements Comparator<k> {
        b() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Iterator, com.google.protobuf.k$g] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Iterator, com.google.protobuf.k$g] */
        @Override // java.util.Comparator
        public int compare(k kVar, k kVar2) {
            ?? iterator2 = kVar.iterator2();
            ?? iterator22 = kVar2.iterator2();
            while (iterator2.hasNext() && iterator22.hasNext()) {
                int compareTo = Integer.valueOf(k.toInt(iterator2.nextByte())).compareTo(Integer.valueOf(k.toInt(iterator22.nextByte())));
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return Integer.valueOf(kVar.size()).compareTo(Integer.valueOf(kVar2.size()));
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    static abstract class c implements g {
        @Override // com.google.protobuf.k.g
        public abstract /* synthetic */ byte nextByte();

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    private static final class d implements f {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        @Override // com.google.protobuf.k.f
        public byte[] copyFrom(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static final class e extends j {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            k.checkRange(i10, i10 + i11, bArr.length);
            this.bytesOffset = i10;
            this.bytesLength = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.k.j, com.google.protobuf.k
        public byte byteAt(int i10) {
            k.checkIndex(i10, size());
            return this.bytes[this.bytesOffset + i10];
        }

        @Override // com.google.protobuf.k.j, com.google.protobuf.k
        protected void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, getOffsetIntoBytes() + i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.k.j
        protected int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // com.google.protobuf.k.j, com.google.protobuf.k
        byte internalByteAt(int i10) {
            return this.bytes[this.bytesOffset + i10];
        }

        @Override // com.google.protobuf.k.j, com.google.protobuf.k
        public int size() {
            return this.bytesLength;
        }

        Object writeReplace() {
            return k.wrap(toByteArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public interface f {
        byte[] copyFrom(byte[] bArr, int i10, int i11);
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    static final class h {
        private final byte[] buffer;
        private final CodedOutputStream output;

        /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        public k build() {
            this.output.checkNoSpaceLeft();
            return new j(this.buffer);
        }

        public CodedOutputStream getCodedOutput() {
            return this.output;
        }

        private h(int i10) {
            byte[] bArr = new byte[i10];
            this.buffer = bArr;
            this.output = CodedOutputStream.newInstance(bArr);
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    static abstract class i extends k {
        private static final long serialVersionUID = 1;

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract boolean equalsRange(k kVar, int i10, int i11);

        @Override // com.google.protobuf.k
        protected final int getTreeDepth() {
            return 0;
        }

        @Override // com.google.protobuf.k
        protected final boolean isBalanced() {
            return true;
        }

        @Override // com.google.protobuf.k, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator2();
        }

        @Override // com.google.protobuf.k
        void writeToReverse(com.google.protobuf.j jVar) {
            writeTo(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    public static class j extends i {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        j(byte[] bArr) {
            bArr.getClass();
            this.bytes = bArr;
        }

        @Override // com.google.protobuf.k
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.k
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // com.google.protobuf.k
        public byte byteAt(int i10) {
            return this.bytes[i10];
        }

        @Override // com.google.protobuf.k
        public final void copyTo(ByteBuffer byteBuffer) {
            byteBuffer.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.k
        protected void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.k
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof k) || size() != ((k) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (obj instanceof j) {
                j jVar = (j) obj;
                int peekCachedHashCode = peekCachedHashCode();
                int peekCachedHashCode2 = jVar.peekCachedHashCode();
                if (peekCachedHashCode != 0 && peekCachedHashCode2 != 0 && peekCachedHashCode != peekCachedHashCode2) {
                    return false;
                }
                return equalsRange(jVar, 0, size());
            }
            return obj.equals(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.protobuf.k.i
        public final boolean equalsRange(k kVar, int i10, int i11) {
            if (i11 <= kVar.size()) {
                int i12 = i10 + i11;
                if (i12 <= kVar.size()) {
                    if (kVar instanceof j) {
                        j jVar = (j) kVar;
                        byte[] bArr = this.bytes;
                        byte[] bArr2 = jVar.bytes;
                        int offsetIntoBytes = getOffsetIntoBytes() + i11;
                        int offsetIntoBytes2 = getOffsetIntoBytes();
                        int offsetIntoBytes3 = jVar.getOffsetIntoBytes() + i10;
                        while (offsetIntoBytes2 < offsetIntoBytes) {
                            if (bArr[offsetIntoBytes2] != bArr2[offsetIntoBytes3]) {
                                return false;
                            }
                            offsetIntoBytes2++;
                            offsetIntoBytes3++;
                        }
                        return true;
                    }
                    return kVar.substring(i10, i12).equals(substring(0, i11));
                }
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + kVar.size());
            }
            throw new IllegalArgumentException("Length too large: " + i11 + size());
        }

        protected int getOffsetIntoBytes() {
            return 0;
        }

        @Override // com.google.protobuf.k
        byte internalByteAt(int i10) {
            return this.bytes[i10];
        }

        @Override // com.google.protobuf.k
        public final boolean isValidUtf8() {
            int offsetIntoBytes = getOffsetIntoBytes();
            return y1.isValidUtf8(this.bytes, offsetIntoBytes, size() + offsetIntoBytes);
        }

        @Override // com.google.protobuf.k
        public final com.google.protobuf.l newCodedInput() {
            return com.google.protobuf.l.newInstance(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        @Override // com.google.protobuf.k
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.k
        protected final int partialHash(int i10, int i11, int i12) {
            return c0.partialHash(i10, this.bytes, getOffsetIntoBytes() + i11, i12);
        }

        @Override // com.google.protobuf.k
        protected final int partialIsValidUtf8(int i10, int i11, int i12) {
            int offsetIntoBytes = getOffsetIntoBytes() + i11;
            return y1.partialIsValidUtf8(i10, this.bytes, offsetIntoBytes, i12 + offsetIntoBytes);
        }

        @Override // com.google.protobuf.k
        public int size() {
            return this.bytes.length;
        }

        @Override // com.google.protobuf.k
        public final k substring(int i10, int i11) {
            int checkRange = k.checkRange(i10, i11, size());
            if (checkRange == 0) {
                return k.EMPTY;
            }
            return new e(this.bytes, getOffsetIntoBytes() + i10, checkRange);
        }

        @Override // com.google.protobuf.k
        protected final String toStringInternal(Charset charset) {
            return new String(this.bytes, getOffsetIntoBytes(), size(), charset);
        }

        @Override // com.google.protobuf.k
        public final void writeTo(OutputStream outputStream) {
            outputStream.write(toByteArray());
        }

        @Override // com.google.protobuf.k
        final void writeToInternal(OutputStream outputStream, int i10, int i11) {
            outputStream.write(this.bytes, getOffsetIntoBytes() + i10, i11);
        }

        @Override // com.google.protobuf.k
        final void writeTo(com.google.protobuf.j jVar) {
            jVar.writeLazy(this.bytes, getOffsetIntoBytes(), size());
        }
    }

    /* compiled from: ByteString.java */
    /* loaded from: classes2.dex */
    private static final class l implements f {
        private l() {
        }

        /* synthetic */ l(a aVar) {
            this();
        }

        @Override // com.google.protobuf.k.f
        public byte[] copyFrom(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f dVar;
        if (com.google.protobuf.d.isOnAndroidDevice()) {
            dVar = new l(null);
        } else {
            dVar = new d(null);
        }
        byteArrayCopier = dVar;
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new b();
    }

    private static k balancedConcat(Iterator<k> it2, int i10) {
        if (i10 >= 1) {
            if (i10 == 1) {
                return it2.next();
            }
            int i11 = i10 >>> 1;
            return balancedConcat(it2, i11).concat(balancedConcat(it2, i10 - i11));
        }
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkIndex(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int checkRange(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) < 0) {
            if (i10 >= 0) {
                if (i11 < i10) {
                    throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
                }
                throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
            }
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        return i13;
    }

    public static k copyFrom(byte[] bArr, int i10, int i11) {
        checkRange(i10, i10 + i11, bArr.length);
        return new j(byteArrayCopier.copyFrom(bArr, i10, i11));
    }

    public static k copyFromUtf8(String str) {
        return new j(str.getBytes(c0.UTF_8));
    }

    public static final k empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String str, int i10) {
        int hexDigit = hexDigit(str.charAt(i10));
        if (hexDigit != -1) {
            return hexDigit;
        }
        throw new NumberFormatException("Invalid hexString " + str + " must only contain [0-9a-fA-F] but contained " + str.charAt(i10) + " at index " + i10);
    }

    public static k fromHex(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) (extractHexDigit(str, i11 + 1) | (extractHexDigit(str, i11) << 4));
            }
            return new j(bArr);
        }
        throw new NumberFormatException("Invalid hexString " + str + " of length " + str.length() + " must be even.");
    }

    private static int hexDigit(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        char c11 = 'A';
        if (c10 < 'A' || c10 > 'F') {
            c11 = 'a';
            if (c10 < 'a' || c10 > 'f') {
                return -1;
            }
        }
        return (c10 - c11) + 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h newCodedBuilder(int i10) {
        return new h(i10, null);
    }

    public static C0382k newOutput(int i10) {
        return new C0382k(i10);
    }

    private static k readChunk(InputStream inputStream, int i10) {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int read = inputStream.read(bArr, i11, i10 - i11);
            if (read == -1) {
                break;
            }
            i11 += read;
        }
        if (i11 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i11);
    }

    public static k readFrom(InputStream inputStream) {
        return readFrom(inputStream, 256, 8192);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte b10) {
        return b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return q1.escapeBytes(this);
        }
        return q1.escapeBytes(substring(0, 47)) + "...";
    }

    public static Comparator<k> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k wrap(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return wrap(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        }
        return new b1(byteBuffer);
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i10);

    public final k concat(k kVar) {
        if (Integer.MAX_VALUE - size() >= kVar.size()) {
            return k1.concatenate(this, kVar);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + kVar.size());
    }

    public abstract void copyTo(ByteBuffer byteBuffer);

    public void copyTo(byte[] bArr, int i10) {
        copyTo(bArr, 0, i10, size());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void copyToInternal(byte[] bArr, int i10, int i11, int i12);

    public final boolean endsWith(k kVar) {
        if (size() >= kVar.size() && substring(size() - kVar.size()).equals(kVar)) {
            return true;
        }
        return false;
    }

    public abstract boolean equals(Object obj);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int getTreeDepth();

    public final int hashCode() {
        int i10 = this.hash;
        if (i10 == 0) {
            int size = size();
            i10 = partialHash(size, 0, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.hash = i10;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte internalByteAt(int i10);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public abstract boolean isValidUtf8();

    public abstract com.google.protobuf.l newCodedInput();

    public abstract InputStream newInput();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int partialHash(int i10, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int partialIsValidUtf8(int i10, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: protected */
    public final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(k kVar) {
        if (size() < kVar.size() || !substring(0, kVar.size()).equals(kVar)) {
            return false;
        }
        return true;
    }

    public final k substring(int i10) {
        return substring(i10, size());
    }

    public abstract k substring(int i10, int i11);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return c0.EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString(String str) {
        try {
            return toString(Charset.forName(str));
        } catch (UnsupportedCharsetException e10) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e10);
            throw unsupportedEncodingException;
        }
    }

    protected abstract String toStringInternal(Charset charset);

    public final String toStringUtf8() {
        return toString(c0.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void writeTo(com.google.protobuf.j jVar);

    public abstract void writeTo(OutputStream outputStream);

    final void writeTo(OutputStream outputStream, int i10, int i11) {
        checkRange(i10, i10 + i11, size());
        if (i11 > 0) {
            writeToInternal(outputStream, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void writeToInternal(OutputStream outputStream, int i10, int i11);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void writeToReverse(com.google.protobuf.j jVar);

    public static C0382k newOutput() {
        return new C0382k(128);
    }

    public static k readFrom(InputStream inputStream, int i10) {
        return readFrom(inputStream, i10, i10);
    }

    @Deprecated
    public final void copyTo(byte[] bArr, int i10, int i11, int i12) {
        checkRange(i10, i10 + i12, size());
        checkRange(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            copyToInternal(bArr, i10, i11, i12);
        }
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new a();
    }

    public static k copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static k readFrom(InputStream inputStream, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            k readChunk = readChunk(inputStream, i10);
            if (readChunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(readChunk);
            i10 = Math.min(i10 * 2, i11);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.k$k  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0382k extends OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
        private byte[] buffer;
        private int bufferPos;
        private final ArrayList<k> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        C0382k(int i10) {
            if (i10 >= 0) {
                this.initialCapacity = i10;
                this.flushedBuffers = new ArrayList<>();
                this.buffer = new byte[i10];
                return;
            }
            throw new IllegalArgumentException("Buffer size < 0");
        }

        private void flushFullBuffer(int i10) {
            this.flushedBuffers.add(new j(this.buffer));
            int length = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = length;
            this.buffer = new byte[Math.max(this.initialCapacity, Math.max(i10, length >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int i10 = this.bufferPos;
            byte[] bArr = this.buffer;
            if (i10 < bArr.length) {
                if (i10 > 0) {
                    this.flushedBuffers.add(new j(Arrays.copyOf(bArr, i10)));
                }
            } else {
                this.flushedBuffers.add(new j(this.buffer));
                this.buffer = EMPTY_BYTE_ARRAY;
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }

        public synchronized void reset() {
            this.flushedBuffers.clear();
            this.flushedBuffersTotalBytes = 0;
            this.bufferPos = 0;
        }

        public synchronized int size() {
            return this.flushedBuffersTotalBytes + this.bufferPos;
        }

        public synchronized k toByteString() {
            flushLastBuffer();
            return k.copyFrom(this.flushedBuffers);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            if (this.bufferPos == this.buffer.length) {
                flushFullBuffer(1);
            }
            byte[] bArr = this.buffer;
            int i11 = this.bufferPos;
            this.bufferPos = i11 + 1;
            bArr[i11] = (byte) i10;
        }

        public void writeTo(OutputStream outputStream) {
            int i10;
            k[] kVarArr;
            byte[] bArr;
            int i11;
            synchronized (this) {
                kVarArr = (k[]) this.flushedBuffers.toArray(new k[0]);
                bArr = this.buffer;
                i11 = this.bufferPos;
            }
            for (k kVar : kVarArr) {
                kVar.writeTo(outputStream);
            }
            outputStream.write(Arrays.copyOf(bArr, i11));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = this.buffer;
            int length = bArr2.length;
            int i12 = this.bufferPos;
            if (i11 <= length - i12) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.bufferPos += i11;
            } else {
                int length2 = bArr2.length - i12;
                System.arraycopy(bArr, i10, bArr2, i12, length2);
                int i13 = i11 - length2;
                flushFullBuffer(i13);
                System.arraycopy(bArr, i10 + length2, this.buffer, 0, i13);
                this.bufferPos = i13;
            }
        }
    }

    public static k copyFrom(ByteBuffer byteBuffer, int i10) {
        checkRange(0, i10, byteBuffer.remaining());
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        return new j(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k wrap(byte[] bArr) {
        return new j(bArr);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k wrap(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay());
    }

    public static k copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static k copyFrom(String str, String str2) {
        return new j(str.getBytes(str2));
    }

    public static k copyFrom(String str, Charset charset) {
        return new j(str.getBytes(charset));
    }

    public static k copyFrom(Iterable<k> iterable) {
        int size;
        if (!(iterable instanceof Collection)) {
            Iterator<k> it2 = iterable.iterator();
            size = 0;
            while (it2.hasNext()) {
                it2.next();
                size++;
            }
        } else {
            size = ((Collection) iterable).size();
        }
        if (size == 0) {
            return EMPTY;
        }
        return balancedConcat(iterable.iterator(), size);
    }
}
