package com.facebook.spectrum;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
/* compiled from: EncodedImageSource.java */
/* loaded from: classes2.dex */
public class b implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f16048a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f16049b;

    private b(InputStream inputStream, boolean z10) {
        this.f16048a = (InputStream) i9.a.b(inputStream);
        this.f16049b = z10;
    }

    public static b b(File file) {
        return new b(new FileInputStream(file), true);
    }

    public InputStream c() {
        return this.f16048a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f16049b) {
            this.f16048a.close();
        }
    }

    public String toString() {
        return "ImageSource{mInputStream=" + this.f16048a + '}';
    }
}
