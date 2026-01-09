package n9;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;
/* compiled from: ByteArrayBuilder.java */
/* loaded from: classes2.dex */
public final class b extends OutputStream {

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f49182f = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    private final a f49183a;

    /* renamed from: b  reason: collision with root package name */
    private final LinkedList<byte[]> f49184b;

    /* renamed from: c  reason: collision with root package name */
    private int f49185c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f49186d;

    /* renamed from: e  reason: collision with root package name */
    private int f49187e;

    public b() {
        this(null);
    }

    private void b() {
        int length = this.f49185c + this.f49186d.length;
        this.f49185c = length;
        int max = Math.max(length >> 1, 1000);
        if (max > 262144) {
            max = 262144;
        }
        this.f49184b.add(this.f49186d);
        this.f49186d = new byte[max];
        this.f49187e = 0;
    }

    public void c(int i10) {
        if (this.f49187e >= this.f49186d.length) {
            b();
        }
        byte[] bArr = this.f49186d;
        int i11 = this.f49187e;
        this.f49187e = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public void d(int i10) {
        int i11 = this.f49187e;
        int i12 = i11 + 2;
        byte[] bArr = this.f49186d;
        if (i12 < bArr.length) {
            int i13 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 16);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (i10 >> 8);
            this.f49187e = i14 + 1;
            bArr[i14] = (byte) i10;
            return;
        }
        c(i10 >> 16);
        c(i10 >> 8);
        c(i10);
    }

    public void f(int i10) {
        int i11 = this.f49187e;
        int i12 = i11 + 1;
        byte[] bArr = this.f49186d;
        if (i12 < bArr.length) {
            int i13 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 8);
            this.f49187e = i13 + 1;
            bArr[i13] = (byte) i10;
            return;
        }
        c(i10 >> 8);
        c(i10);
    }

    public byte[] k(int i10) {
        this.f49187e = i10;
        return r();
    }

    public byte[] n() {
        b();
        return this.f49186d;
    }

    public byte[] q() {
        reset();
        return this.f49186d;
    }

    public byte[] r() {
        int i10 = this.f49185c + this.f49187e;
        if (i10 == 0) {
            return f49182f;
        }
        byte[] bArr = new byte[i10];
        Iterator<byte[]> it2 = this.f49184b.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            byte[] next = it2.next();
            int length = next.length;
            System.arraycopy(next, 0, bArr, i11, length);
            i11 += length;
        }
        System.arraycopy(this.f49186d, 0, bArr, i11, this.f49187e);
        int i12 = i11 + this.f49187e;
        if (i12 == i10) {
            if (!this.f49184b.isEmpty()) {
                reset();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i10 + ", copied " + i12 + " bytes");
    }

    public void reset() {
        this.f49185c = 0;
        this.f49187e = 0;
        if (!this.f49184b.isEmpty()) {
            this.f49184b.clear();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public b(a aVar) {
        this(aVar, 500);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        while (true) {
            int min = Math.min(this.f49186d.length - this.f49187e, i11);
            if (min > 0) {
                System.arraycopy(bArr, i10, this.f49186d, this.f49187e, min);
                i10 += min;
                this.f49187e += min;
                i11 -= min;
            }
            if (i11 <= 0) {
                return;
            }
            b();
        }
    }

    public b(a aVar, int i10) {
        this.f49184b = new LinkedList<>();
        this.f49183a = aVar;
        this.f49186d = aVar == null ? new byte[i10] : aVar.a(2);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        c(i10);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
