package com.google.api.client.util;

import java.io.OutputStream;
/* loaded from: classes3.dex */
final class ByteCountingOutputStream extends OutputStream {
    long count;

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.count += i11;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.count++;
    }
}
