package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
/* compiled from: ElfFileChannel.java */
/* loaded from: classes2.dex */
public class g implements f {

    /* renamed from: a  reason: collision with root package name */
    private File f15978a;

    /* renamed from: b  reason: collision with root package name */
    private FileInputStream f15979b;

    /* renamed from: c  reason: collision with root package name */
    private FileChannel f15980c;

    public g(File file) {
        this.f15978a = file;
        b();
    }

    public void b() {
        FileInputStream fileInputStream = new FileInputStream(this.f15978a);
        this.f15979b = fileInputStream;
        this.f15980c = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15979b.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f15980c.isOpen();
    }

    @Override // com.facebook.soloader.f
    public int m(ByteBuffer byteBuffer, long j10) {
        return this.f15980c.read(byteBuffer, j10);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f15980c.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f15980c.write(byteBuffer);
    }
}
