package com.apm.insight.k;

import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
/* compiled from: ZipWithZipOutputStream.java */
/* loaded from: classes.dex */
public final class k extends GZIPOutputStream {
    public k(OutputStream outputStream) {
        super(outputStream);
    }

    public final void a() {
        super.close();
    }

    public final void b() {
        super.finish();
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.util.zip.GZIPOutputStream, java.util.zip.DeflaterOutputStream
    public final void finish() {
    }
}
