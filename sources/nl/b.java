package nl;
/* compiled from: ByteArrayOutputStream.java */
/* loaded from: classes5.dex */
public class b extends a {
    public b() {
        this(1024);
    }

    @Override // nl.a
    public synchronized byte[] c() {
        return d();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > bArr.length || i11 < 0 || (i12 = i10 + i11) > bArr.length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return;
        }
        synchronized (this) {
            k(bArr, i10, i11);
        }
    }

    public b(int i10) {
        if (i10 >= 0) {
            synchronized (this) {
                b(i10);
            }
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i10);
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i10) {
        f(i10);
    }
}
