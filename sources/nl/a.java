package nl;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
/* compiled from: AbstractByteArrayOutputStream.java */
/* loaded from: classes5.dex */
public abstract class a extends OutputStream {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f49279g = new byte[0];

    /* renamed from: b  reason: collision with root package name */
    private int f49281b;

    /* renamed from: c  reason: collision with root package name */
    private int f49282c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f49283d;

    /* renamed from: e  reason: collision with root package name */
    protected int f49284e;

    /* renamed from: a  reason: collision with root package name */
    private final List<byte[]> f49280a = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private boolean f49285f = true;

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(int i10) {
        if (this.f49281b < this.f49280a.size() - 1) {
            this.f49282c += this.f49283d.length;
            int i11 = this.f49281b + 1;
            this.f49281b = i11;
            this.f49283d = this.f49280a.get(i11);
            return;
        }
        byte[] bArr = this.f49283d;
        if (bArr == null) {
            this.f49282c = 0;
        } else {
            i10 = Math.max(bArr.length << 1, i10 - this.f49282c);
            this.f49282c += this.f49283d.length;
        }
        this.f49281b++;
        byte[] bArr2 = new byte[i10];
        this.f49283d = bArr2;
        this.f49280a.add(bArr2);
    }

    public abstract byte[] c();

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] d() {
        int i10 = this.f49284e;
        if (i10 == 0) {
            return f49279g;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (byte[] bArr2 : this.f49280a) {
            int min = Math.min(bArr2.length, i10);
            System.arraycopy(bArr2, 0, bArr, i11, min);
            i11 += min;
            i10 -= min;
            if (i10 == 0) {
                break;
            }
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(int i10) {
        int i11 = this.f49284e;
        int i12 = i11 - this.f49282c;
        if (i12 == this.f49283d.length) {
            b(i11 + 1);
            i12 = 0;
        }
        this.f49283d[i12] = (byte) i10;
        this.f49284e++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(byte[] bArr, int i10, int i11) {
        int i12 = this.f49284e;
        int i13 = i12 + i11;
        int i14 = i12 - this.f49282c;
        int i15 = i11;
        while (i15 > 0) {
            int min = Math.min(i15, this.f49283d.length - i14);
            System.arraycopy(bArr, (i10 + i11) - i15, this.f49283d, i14, min);
            i15 -= min;
            if (i15 > 0) {
                b(i13);
                i14 = 0;
            }
        }
        this.f49284e = i13;
    }

    @Deprecated
    public String toString() {
        return new String(c(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
