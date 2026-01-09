package com.google.protobuf;

import com.google.protobuf.k;
import com.inmobi.commons.core.configs.AdConfig;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RopeByteString.java */
/* loaded from: classes2.dex */
public final class k1 extends k {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, JSONParser.MODE_STRICTEST, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final k left;
    private final int leftLength;
    private final k right;
    private final int totalLength;
    private final int treeDepth;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RopeByteString.java */
    /* loaded from: classes2.dex */
    public class a extends k.c {
        k.g current = nextPiece();
        final c pieces;

        a() {
            this.pieces = new c(k1.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.k$g] */
        private k.g nextPiece() {
            if (this.pieces.hasNext()) {
                return this.pieces.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.current != null) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.k.c, com.google.protobuf.k.g
        public byte nextByte() {
            k.g gVar = this.current;
            if (gVar != null) {
                byte nextByte = gVar.nextByte();
                if (!this.current.hasNext()) {
                    this.current = nextPiece();
                }
                return nextByte;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RopeByteString.java */
    /* loaded from: classes2.dex */
    public static final class c implements Iterator<k.i> {
        private final ArrayDeque<k1> breadCrumbs;
        private k.i next;

        /* synthetic */ c(k kVar, a aVar) {
            this(kVar);
        }

        private k.i getLeafByLeft(k kVar) {
            while (kVar instanceof k1) {
                k1 k1Var = (k1) kVar;
                this.breadCrumbs.push(k1Var);
                kVar = k1Var.left;
            }
            return (k.i) kVar;
        }

        private k.i getNextNonEmptyLeaf() {
            k.i leafByLeft;
            do {
                ArrayDeque<k1> arrayDeque = this.breadCrumbs;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    leafByLeft = getLeafByLeft(this.breadCrumbs.pop().right);
                } else {
                    return null;
                }
            } while (leafByLeft.isEmpty());
            return leafByLeft;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.next != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(k kVar) {
            if (kVar instanceof k1) {
                k1 k1Var = (k1) kVar;
                ArrayDeque<k1> arrayDeque = new ArrayDeque<>(k1Var.getTreeDepth());
                this.breadCrumbs = arrayDeque;
                arrayDeque.push(k1Var);
                this.next = getLeafByLeft(k1Var.left);
                return;
            }
            this.breadCrumbs = null;
            this.next = (k.i) kVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public k.i next() {
            k.i iVar = this.next;
            if (iVar != null) {
                this.next = getNextNonEmptyLeaf();
                return iVar;
            }
            throw new NoSuchElementException();
        }
    }

    /* synthetic */ k1(k kVar, k kVar2, a aVar) {
        this(kVar, kVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k concatenate(k kVar, k kVar2) {
        if (kVar2.size() == 0) {
            return kVar;
        }
        if (kVar.size() == 0) {
            return kVar2;
        }
        int size = kVar.size() + kVar2.size();
        if (size < 128) {
            return concatenateBytes(kVar, kVar2);
        }
        if (kVar instanceof k1) {
            k1 k1Var = (k1) kVar;
            if (k1Var.right.size() + kVar2.size() < 128) {
                return new k1(k1Var.left, concatenateBytes(k1Var.right, kVar2));
            } else if (k1Var.left.getTreeDepth() > k1Var.right.getTreeDepth() && k1Var.getTreeDepth() > kVar2.getTreeDepth()) {
                return new k1(k1Var.left, new k1(k1Var.right, kVar2));
            }
        }
        if (size < minLength(Math.max(kVar.getTreeDepth(), kVar2.getTreeDepth()) + 1)) {
            return new b(null).balance(kVar, kVar2);
        }
        return new k1(kVar, kVar2);
    }

    private static k concatenateBytes(k kVar, k kVar2) {
        int size = kVar.size();
        int size2 = kVar2.size();
        byte[] bArr = new byte[size + size2];
        kVar.copyTo(bArr, 0, 0, size);
        kVar2.copyTo(bArr, 0, size, size2);
        return k.wrap(bArr);
    }

    private boolean equalsFragments(k kVar) {
        boolean equalsRange;
        c cVar = new c(this, null);
        k.i next = cVar.next();
        c cVar2 = new c(kVar, null);
        k.i next2 = cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = next.size() - i10;
            int size2 = next2.size() - i11;
            int min = Math.min(size, size2);
            if (i10 == 0) {
                equalsRange = next.equalsRange(next2, i11, min);
            } else {
                equalsRange = next2.equalsRange(next, i10, min);
            }
            if (!equalsRange) {
                return false;
            }
            i12 += min;
            int i13 = this.totalLength;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == size) {
                i10 = 0;
                next = cVar.next();
            } else {
                i10 += min;
                next = next;
            }
            if (min == size2) {
                next2 = cVar2.next();
                i11 = 0;
            } else {
                i11 += min;
            }
        }
    }

    static int minLength(int i10) {
        int[] iArr = minLengthByDepth;
        if (i10 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    static k1 newInstanceForTest(k kVar, k kVar2) {
        return new k1(kVar, kVar2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.k
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.k
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.k
    public byte byteAt(int i10) {
        k.checkIndex(i10, this.totalLength);
        return internalByteAt(i10);
    }

    @Override // com.google.protobuf.k
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            this.left.copyToInternal(bArr, i10, i11, i12);
        } else if (i10 >= i14) {
            this.right.copyToInternal(bArr, i10 - i14, i11, i12);
        } else {
            int i15 = i14 - i10;
            this.left.copyToInternal(bArr, i10, i11, i15);
            this.right.copyToInternal(bArr, 0, i11 + i15, i12 - i15);
        }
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
        if (this.totalLength != kVar.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int peekCachedHashCode = peekCachedHashCode();
        int peekCachedHashCode2 = kVar.peekCachedHashCode();
        if (peekCachedHashCode != 0 && peekCachedHashCode2 != 0 && peekCachedHashCode != peekCachedHashCode2) {
            return false;
        }
        return equalsFragments(kVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public int getTreeDepth() {
        return this.treeDepth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k
    public byte internalByteAt(int i10) {
        int i11 = this.leftLength;
        if (i10 < i11) {
            return this.left.internalByteAt(i10);
        }
        return this.right.internalByteAt(i10 - i11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public boolean isBalanced() {
        if (this.totalLength >= minLength(this.treeDepth)) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.k
    public boolean isValidUtf8() {
        int partialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        k kVar = this.right;
        if (kVar.partialIsValidUtf8(partialIsValidUtf8, 0, kVar.size()) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.k
    public l newCodedInput() {
        return l.newInstance((Iterable<ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.k
    public InputStream newInput() {
        return new d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public int partialHash(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialHash(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialHash(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialHash(this.left.partialHash(i10, i11, i15), 0, i12 - i15);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialIsValidUtf8(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialIsValidUtf8(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.protobuf.k
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.k
    public k substring(int i10, int i11) {
        int checkRange = k.checkRange(i10, i11, this.totalLength);
        if (checkRange == 0) {
            return k.EMPTY;
        }
        if (checkRange == this.totalLength) {
            return this;
        }
        int i12 = this.leftLength;
        if (i11 <= i12) {
            return this.left.substring(i10, i11);
        }
        if (i10 >= i12) {
            return this.right.substring(i10 - i12, i11 - i12);
        }
        return new k1(this.left.substring(i10), this.right.substring(0, i11 - this.leftLength));
    }

    @Override // com.google.protobuf.k
    protected String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    Object writeReplace() {
        return k.wrap(toByteArray());
    }

    @Override // com.google.protobuf.k
    public void writeTo(OutputStream outputStream) {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k
    public void writeToInternal(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            this.left.writeToInternal(outputStream, i10, i11);
        } else if (i10 >= i13) {
            this.right.writeToInternal(outputStream, i10 - i13, i11);
        } else {
            int i14 = i13 - i10;
            this.left.writeToInternal(outputStream, i10, i14);
            this.right.writeToInternal(outputStream, 0, i11 - i14);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k
    public void writeToReverse(j jVar) {
        this.right.writeToReverse(jVar);
        this.left.writeToReverse(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RopeByteString.java */
    /* loaded from: classes2.dex */
    public static class b {
        private final ArrayDeque<k> prefixesStack;

        private b() {
            this.prefixesStack = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public k balance(k kVar, k kVar2) {
            doBalance(kVar);
            doBalance(kVar2);
            k pop = this.prefixesStack.pop();
            while (!this.prefixesStack.isEmpty()) {
                pop = new k1(this.prefixesStack.pop(), pop, null);
            }
            return pop;
        }

        private void doBalance(k kVar) {
            if (kVar.isBalanced()) {
                insert(kVar);
            } else if (kVar instanceof k1) {
                k1 k1Var = (k1) kVar;
                doBalance(k1Var.left);
                doBalance(k1Var.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + kVar.getClass());
            }
        }

        private int getDepthBinForLength(int i10) {
            int binarySearch = Arrays.binarySearch(k1.minLengthByDepth, i10);
            if (binarySearch < 0) {
                return (-(binarySearch + 1)) - 1;
            }
            return binarySearch;
        }

        private void insert(k kVar) {
            int depthBinForLength = getDepthBinForLength(kVar.size());
            int minLength = k1.minLength(depthBinForLength + 1);
            if (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < minLength) {
                int minLength2 = k1.minLength(depthBinForLength);
                k pop = this.prefixesStack.pop();
                while (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < minLength2) {
                    pop = new k1(this.prefixesStack.pop(), pop, null);
                }
                k1 k1Var = new k1(pop, kVar, null);
                while (!this.prefixesStack.isEmpty()) {
                    if (this.prefixesStack.peek().size() >= k1.minLength(getDepthBinForLength(k1Var.size()) + 1)) {
                        break;
                    }
                    k1Var = new k1(this.prefixesStack.pop(), k1Var, null);
                }
                this.prefixesStack.push(k1Var);
                return;
            }
            this.prefixesStack.push(kVar);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private k1(k kVar, k kVar2) {
        this.left = kVar;
        this.right = kVar2;
        int size = kVar.size();
        this.leftLength = size;
        this.totalLength = size + kVar2.size();
        this.treeDepth = Math.max(kVar.getTreeDepth(), kVar2.getTreeDepth()) + 1;
    }

    @Override // com.google.protobuf.k, java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.k
    public void writeTo(j jVar) {
        this.left.writeTo(jVar);
        this.right.writeTo(jVar);
    }

    /* compiled from: RopeByteString.java */
    /* loaded from: classes2.dex */
    private class d extends InputStream {
        private k.i currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private c pieceIterator;

        public d() {
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece != null) {
                int i10 = this.currentPieceIndex;
                int i11 = this.currentPieceSize;
                if (i10 == i11) {
                    this.currentPieceOffsetInRope += i11;
                    this.currentPieceIndex = 0;
                    if (this.pieceIterator.hasNext()) {
                        k.i next = this.pieceIterator.next();
                        this.currentPiece = next;
                        this.currentPieceSize = next.size();
                        return;
                    }
                    this.currentPiece = null;
                    this.currentPieceSize = 0;
                }
            }
        }

        private int availableInternal() {
            return k1.this.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
        }

        private void initialize() {
            c cVar = new c(k1.this, null);
            this.pieceIterator = cVar;
            k.i next = cVar.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        private int readSkipInternal(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (i12 > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.currentPiece == null) {
                    break;
                }
                int min = Math.min(this.currentPieceSize - this.currentPieceIndex, i12);
                if (bArr != null) {
                    this.currentPiece.copyTo(bArr, this.currentPieceIndex, i10, min);
                    i10 += min;
                }
                this.currentPieceIndex += min;
                i12 -= min;
            }
            return i11 - i12;
        }

        @Override // java.io.InputStream
        public int available() {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 >= 0 && i11 >= 0 && i11 <= bArr.length - i10) {
                int readSkipInternal = readSkipInternal(bArr, i10, i11);
                if (readSkipInternal == 0) {
                    if (i11 > 0 || availableInternal() == 0) {
                        return -1;
                    }
                    return readSkipInternal;
                }
                return readSkipInternal;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            initialize();
            readSkipInternal(null, 0, this.mark);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 >= 0) {
                if (j10 > 2147483647L) {
                    j10 = 2147483647L;
                }
                return readSkipInternal(null, 0, (int) j10);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public int read() {
            advanceIfCurrentPieceFullyRead();
            k.i iVar = this.currentPiece;
            if (iVar == null) {
                return -1;
            }
            int i10 = this.currentPieceIndex;
            this.currentPieceIndex = i10 + 1;
            return iVar.byteAt(i10) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
    }
}
