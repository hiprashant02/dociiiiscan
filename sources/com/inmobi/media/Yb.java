package com.inmobi.media;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
/* loaded from: classes4.dex */
public final class Yb implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final FileInputStream f22173a;

    /* renamed from: b  reason: collision with root package name */
    public final Charset f22174b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f22175c;

    /* renamed from: d  reason: collision with root package name */
    public int f22176d;

    /* renamed from: e  reason: collision with root package name */
    public int f22177e;

    public Yb(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (charset.equals(Wc.f22060a)) {
            this.f22173a = fileInputStream;
            this.f22174b = charset;
            this.f22175c = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
            return;
        }
        throw new IllegalArgumentException("Unsupported encoding");
    }

    public final String a() {
        int i10;
        synchronized (this.f22173a) {
            byte[] bArr = this.f22175c;
            if (bArr != null) {
                if (this.f22176d >= this.f22177e) {
                    int read = this.f22173a.read(bArr, 0, bArr.length);
                    if (read != -1) {
                        this.f22176d = 0;
                        this.f22177e = read;
                    } else {
                        throw new EOFException();
                    }
                }
                for (int i11 = this.f22176d; i11 != this.f22177e; i11++) {
                    byte[] bArr2 = this.f22175c;
                    if (bArr2[i11] == 10) {
                        int i12 = this.f22176d;
                        if (i11 != i12) {
                            i10 = i11 - 1;
                            if (bArr2[i10] == 13) {
                                String str = new String(bArr2, i12, i10 - i12, this.f22174b.name());
                                this.f22176d = i11 + 1;
                                return str;
                            }
                        }
                        i10 = i11;
                        String str2 = new String(bArr2, i12, i10 - i12, this.f22174b.name());
                        this.f22176d = i11 + 1;
                        return str2;
                    }
                }
                Xb xb2 = new Xb(this, (this.f22177e - this.f22176d) + 80);
                while (true) {
                    byte[] bArr3 = this.f22175c;
                    int i13 = this.f22176d;
                    xb2.write(bArr3, i13, this.f22177e - i13);
                    this.f22177e = -1;
                    FileInputStream fileInputStream = this.f22173a;
                    byte[] bArr4 = this.f22175c;
                    int read2 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (read2 != -1) {
                        this.f22176d = 0;
                        this.f22177e = read2;
                        for (int i14 = 0; i14 != this.f22177e; i14++) {
                            byte[] bArr5 = this.f22175c;
                            if (bArr5[i14] == 10) {
                                int i15 = this.f22176d;
                                if (i14 != i15) {
                                    xb2.write(bArr5, i15, i14 - i15);
                                }
                                this.f22176d = i14 + 1;
                                return xb2.toString();
                            }
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            } else {
                throw new IOException("LineReader is closed");
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f22173a) {
            if (this.f22175c != null) {
                this.f22175c = null;
                this.f22173a.close();
            }
        }
    }
}
