package com.apm.insight.k;

import java.io.DataOutputStream;
import java.io.OutputStream;
/* compiled from: DataWithoutCloseStream.java */
/* loaded from: classes.dex */
public final class f extends DataOutputStream {
    public f(OutputStream outputStream) {
        super(outputStream);
    }

    public final void a() {
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
