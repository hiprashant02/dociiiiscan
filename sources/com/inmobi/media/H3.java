package com.inmobi.media;

import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
/* loaded from: classes4.dex */
public final class H3 extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ I3 f21534a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H3(I3 i32, FileOutputStream fileOutputStream) {
        super(fileOutputStream);
        this.f21534a = i32;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException unused) {
            this.f21534a.f21564c = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException unused) {
            this.f21534a.f21564c = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i10) {
        try {
            ((FilterOutputStream) this).out.write(i10);
        } catch (IOException unused) {
            this.f21534a.f21564c = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        try {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        } catch (IOException unused) {
            this.f21534a.f21564c = true;
        }
    }
}
