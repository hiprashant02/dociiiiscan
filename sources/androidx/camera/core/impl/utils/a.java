package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ByteOrderedDataOutputStream.java */
/* loaded from: classes.dex */
class a extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    final OutputStream f3069a;

    /* renamed from: b  reason: collision with root package name */
    private ByteOrder f3070b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f3069a = outputStream;
        this.f3070b = byteOrder;
    }

    public void b(ByteOrder byteOrder) {
        this.f3070b = byteOrder;
    }

    public void c(int i10) {
        this.f3069a.write(i10);
    }

    public void d(int i10) {
        ByteOrder byteOrder = this.f3070b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f3069a.write((i10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((i10 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f3069a.write((i10 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((i10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        }
    }

    public void f(short s10) {
        ByteOrder byteOrder = this.f3070b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f3069a.write((s10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((s10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f3069a.write((s10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
            this.f3069a.write((s10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        }
    }

    public void k(long j10) {
        d((int) j10);
    }

    public void n(int i10) {
        f((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        this.f3069a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.f3069a.write(bArr, i10, i11);
    }
}
