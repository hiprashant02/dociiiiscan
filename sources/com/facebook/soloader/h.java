package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* compiled from: ElfZipFileChannel.java */
/* loaded from: classes2.dex */
public class h implements f {

    /* renamed from: a  reason: collision with root package name */
    private InputStream f15981a;

    /* renamed from: b  reason: collision with root package name */
    private final ZipEntry f15982b;

    /* renamed from: c  reason: collision with root package name */
    private final ZipFile f15983c;

    /* renamed from: d  reason: collision with root package name */
    private final long f15984d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f15985e = true;

    /* renamed from: f  reason: collision with root package name */
    private long f15986f = 0;

    public h(ZipFile zipFile, ZipEntry zipEntry) {
        this.f15983c = zipFile;
        this.f15982b = zipEntry;
        this.f15984d = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f15981a = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    public f b(long j10) {
        InputStream inputStream = this.f15981a;
        if (inputStream != null) {
            long j11 = this.f15986f;
            if (j10 == j11) {
                return this;
            }
            long j12 = this.f15984d;
            if (j10 > j12) {
                j10 = j12;
            }
            if (j10 >= j11) {
                inputStream.skip(j10 - j11);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.f15983c.getInputStream(this.f15982b);
                this.f15981a = inputStream2;
                if (inputStream2 != null) {
                    inputStream2.skip(j10);
                } else {
                    throw new IOException(this.f15982b.getName() + "'s InputStream is null");
                }
            }
            this.f15986f = j10;
            return this;
        }
        throw new IOException(this.f15982b.getName() + "'s InputStream is null");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.f15981a;
        if (inputStream != null) {
            inputStream.close();
            this.f15985e = false;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f15985e;
    }

    @Override // com.facebook.soloader.f
    public int m(ByteBuffer byteBuffer, long j10) {
        if (this.f15981a != null) {
            int remaining = byteBuffer.remaining();
            long j11 = this.f15984d - j10;
            if (j11 <= 0) {
                return -1;
            }
            int i10 = (int) j11;
            if (remaining > i10) {
                remaining = i10;
            }
            b(j10);
            if (byteBuffer.hasArray()) {
                this.f15981a.read(byteBuffer.array(), 0, remaining);
                byteBuffer.position(byteBuffer.position() + remaining);
            } else {
                byte[] bArr = new byte[remaining];
                this.f15981a.read(bArr, 0, remaining);
                byteBuffer.put(bArr, 0, remaining);
            }
            this.f15986f += remaining;
            return remaining;
        }
        throw new IOException("InputStream is null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return m(byteBuffer, this.f15986f);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
