package com.google.firebase.encoders.proto;

import java.io.OutputStream;
/* compiled from: LengthCountingOutputStream.java */
/* loaded from: classes2.dex */
final class b extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private long f18605a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.f18605a;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f18605a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f18605a += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0) {
            this.f18605a += i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
