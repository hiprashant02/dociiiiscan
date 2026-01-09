package com.facebook.spectrum;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
/* compiled from: EncodedImageSink.java */
/* loaded from: classes2.dex */
public class a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f16046a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f16047b;

    private a(OutputStream outputStream, boolean z10) {
        this.f16046a = (OutputStream) i9.a.b(outputStream);
        this.f16047b = z10;
    }

    public static a b(File file) {
        return new a(new FileOutputStream(file), true);
    }

    public static a c(OutputStream outputStream) {
        return new a(outputStream, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f16047b) {
            this.f16046a.close();
        }
    }

    public OutputStream d() {
        return this.f16046a;
    }

    public String toString() {
        return "ImageSink{mOutputStream=" + this.f16046a + '}';
    }
}
